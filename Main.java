package com.smartcart;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Main extends Application {

    // Core data structures and managers
    private final ProductManager productManager = new ProductManager();
    private final CategoryManager categoryManager = new CategoryManager();
    private final CustomerManager customerManager = new CustomerManager();
    private final UserAccountManager accountManager = new UserAccountManager();
    private final AdminManager adminManager = new AdminManager(accountManager);
    private final UserManager userManager = new UserManager(accountManager, customerManager);

    private final ShoppingCart shoppingCart = new ShoppingCart();
    private final Wishlist wishlist = new Wishlist();
    private final PurchaseHistory purchaseHistory = new PurchaseHistory();
    private final ProductGraph productGraph = new ProductGraph();
    private final RecommendationEngine recommendationEngine =
            new RecommendationEngine(productGraph, purchaseHistory);
    private final InventoryManager inventoryManager = new InventoryManager(productManager);
    private final OrderManager orderManager = new OrderManager();
    private final OrderHistory orderHistory = new OrderHistory();
    private final OrderValidator orderValidator = new OrderValidator();
    private final PaymentManager paymentManager = new PaymentManager();
    private final DiscountManager discountManager = new DiscountManager();
    private final NotificationManager notificationManager = new NotificationManager();
    private final ProductImageManager imageManager = new ProductImageManager();

    private final Map<String, List<Order>> ordersByUsername = new HashMap<>();

    // Soft Lavender 3.0 — consistent palette with readable contrast
    private static final String NAVY = "#F6F2FA";       // Main lavender background
    private static final String NAVY_LIGHT = "#FFFFFF";  // Soft lavender surface
    private static final String TEAL = "#6f2dbd";       // Purple accent
    private static final String WHITE = "#FFFFFF";
    private static final String TEXT = "#34283F";        // Deep plum text
    private static final String DARK = "#44324F";        // Plum navigation / sidebar
    private static final String MUTED = "#6f6380";
    private static final String CARD = "#FFFFFF";
    private static final String BORDER = "#E8DDED";

    private Stage stage;
    private Button cartLink;
    private String pendingSearch = "";
    private BorderPane root;
    private VBox contentArea;

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        root = new BorderPane();
        root.setStyle("-fx-background-color: " + NAVY + ";");
        rebuildRecommendationGraph();
        showLoginScreen();
        Scene scene = new Scene(root, 1240, 790);
        scene.getStylesheets().add(Main.class.getResource("/css/style.css").toExternalForm());
        stage.setTitle("SmartCart | Smart Shopping Cart & Recommendation System");
        stage.setMinWidth(1050);
        stage.setMinHeight(680);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.setFullScreenExitHint("");
        scene.addEventFilter(javafx.scene.input.KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == javafx.scene.input.KeyCode.F11) stage.setFullScreen(!stage.isFullScreen());
        });
        stage.show();
    }

    // ---------------- LOGIN / REGISTRATION ----------------

    private void showLoginScreen() {
        showHome();
    }

    private void showSignIn() {
        TextField username = new TextField(); username.setPromptText("Username"); styleField(username);
        PasswordField password = new PasswordField(); password.setPromptText("Password"); styleField(password);
        Button login = wide(primaryButton("Sign in to Account  →"));
        login.setDefaultButton(true);
        login.setOnAction(e -> {
            SessionManager.logout();
            String user = username.getText().trim();
            if (adminManager.loginAdmin(user, password.getText()) != null) showAdminPanel();
            else if (userManager.loginUser(user, password.getText()) != null) showHome();
            else showAlert(Alert.AlertType.ERROR, "Invalid username or password.");
        });
        Button register = wide(secondaryButton("Create Account"));
        register.setOnAction(e -> showRegistrationDialog());
        Label heading = new Label("Sign in to SmartCart");
        heading.getStyleClass().add("card-title");
        VBox panel = new VBox(12, heading, subtitle("Continue your smart shopping journey"),
                username, password, login, register, subtitle("Your details stay on this computer for this session."));
        panel.getStyleClass().add("sign-card");
        panel.setMaxSize(360, Region.USE_PREF_SIZE);
        StackPane page = new StackPane(panel);
        page.getStyleClass().add("hero");
        root.setLeft(null);
        root.setTop(topNav("Sign In"));
        root.setCenter(page);
    }

    private void showHome() {
        Label title = new Label("Shop beautifully.");
        title.getStyleClass().add("hero-title");
        Label second = new Label("Live smarter.");
        second.getStyleClass().addAll("hero-title", "accent");
        Button start = primaryButton("Start Shopping  →");
        start.setOnAction(e -> go(this::showUserProducts));
        VBox copy = new VBox(8, subtitle("WELCOME TO SMARTCART"), title, second,
                subtitle("Discover, compare and shop all your favourite categories\nin one simple, delightful place."), start);
        copy.setAlignment(Pos.CENTER_LEFT);
        copy.setMinWidth(Region.USE_PREF_SIZE);
        ImageView art = ProductImageManager.createImageView("hero-wide.png", 900, 260);
        StackPane artBox = new StackPane(art);
        artBox.setAlignment(Pos.CENTER_RIGHT);
        artBox.setMinWidth(0);
        artBox.setPrefWidth(0);
        art.fitWidthProperty().bind(javafx.beans.binding.Bindings.min(900, artBox.widthProperty()));
        HBox.setHgrow(artBox, Priority.ALWAYS);
        HBox hero = new HBox(copy, artBox);
        hero.setAlignment(Pos.CENTER);
        hero.setPadding(new Insets(0, 0, 0, 60));
        hero.setMinHeight(270);
        hero.getStyleClass().add("hero");

        HBox categories = new HBox(12);
        for (String category : categoryManager.getAllCategories()) {
            String image = switch (category) {
                case "Electronics" -> "laptop";
                case "Fashion" -> "jacket";
                case "Grocery" -> "juice-pack";
                case "Home & Kitchen" -> "electric-kettle";
                case "Beauty" -> "perfume";
                case "Sports" -> "basketball";
                case "Stationery" -> "color-pencils";
                default -> "ladies-handbag";
            };
            Label name = new Label(category);
            name.getStyleClass().add("product-name");
            VBox tile = new VBox(6, ProductImageManager.createProductImage("products/" + image + ".png", "", 100, 72), name);
            tile.setAlignment(Pos.CENTER);
            tile.getStyleClass().add("product-card");
            HBox.setHgrow(tile, Priority.ALWAYS);
            tile.setOnMouseClicked(e -> go(() -> showCategoryProducts(category)));
            categories.getChildren().add(tile);
        }

        Label section = new Label("Popular Products");
        section.getStyleClass().add("card-title");
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        Button all = primaryButton("View All  →");
        all.setOnAction(e -> go(this::showUserProducts));
        HBox heading = new HBox(section, gap, all);

        HBox popular = new HBox(12);
        popular.setAlignment(Pos.CENTER);
        for (String wanted : new String[]{"Laptop", "Bluetooth Speaker", "Travel Backpack",
                "Smart Watch", "Sports Shoes", "Water Bottle"}) {
            for (Product p : productManager.getAllProducts()) {
                if (p == null || !p.getName().equals(wanted)) continue;
                Button heart = new Button("♡");
                heart.getStyleClass().add("heart");
                heart.setOnAction(e -> {
                    signInVisitor();
                    if (wishlist.addProduct(p)) showToast(notificationManager.wishlistUpdated(p.getName()));
                    else showToast(p.getName() + " is already in your wishlist");
                });
                StackPane picture = new StackPane(
                        ProductImageManager.createProductImage(p.getImageFileName(), "", 174, 134), heart);
                StackPane.setAlignment(heart, Pos.TOP_RIGHT);
                Label name = new Label(p.getName()); name.getStyleClass().add("product-name");
                Label price = new Label(money(p.getPrice())); price.getStyleClass().add("product-price");
                Button add = wide(primaryButton("Add to Cart"));
                add.setOnAction(e -> {
                    signInVisitor();
                    if (shoppingCart.getQuantity(p.getId()) < p.getStock()) {
                        shoppingCart.addProduct(p);
                        showToast(notificationManager.productAdded(p.getName()));
                    }
                });
                VBox card = new VBox(6, picture, name, price, rating(p), add);
                openOnClick(card, p);
                card.getStyleClass().add("product-card");
                popular.getChildren().add(card);
                break;
            }
        }

        Label forYou = new Label("Just For You");
        forYou.getStyleClass().add("card-title");
        FlowPane everything = new FlowPane(12, 12);
        everything.setAlignment(Pos.CENTER);
        for (Product p : productManager.getAllProducts()) {
            if (p == null) continue;
            Label name = new Label(p.getName()); name.getStyleClass().add("product-name");
            Label price = new Label(money(p.getPrice())); price.getStyleClass().add("product-price");
            VBox card = new VBox(6, ProductImageManager.createProductImage(p.getImageFileName(), p.getEmoji(), 174, 150),
                    name, price, rating(p));
            card.setPrefWidth(200); card.setMaxWidth(200);
            card.getStyleClass().add("product-card");
            openOnClick(card, p);
            everything.getChildren().add(card);
        }
        VBox page = new VBox(16, hero, categories, heading, popular, forYou, everything, footer());
        page.setPadding(new Insets(8, 24, 20, 24));
        page.getStyleClass().add("landing");
        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        root.setLeft(null);
        root.setTop(topNav("Home"));
        root.setCenter(scroll);
    }

    // Sample ratings for the demo (not real reviews). Fixed per product.
    private Label rating(Product p) {
        int seed = Math.abs(p.getId().hashCode());
        Label label = new Label(String.format(Locale.US, "★ %.1f (%d)", 4.2 + (seed % 8) / 10.0, 35 + seed % 90));
        label.getStyleClass().add("rating");
        return label;
    }

    // Open the detail page when a card or picture is clicked, but not when one of its buttons is
    private void openOnClick(javafx.scene.Node node, Product p) {
        node.setCursor(javafx.scene.Cursor.HAND);
        node.setOnMouseClicked(e -> {
            for (javafx.scene.Node n = (javafx.scene.Node) e.getTarget(); n != null && n != node; n = n.getParent())
                if (n instanceof javafx.scene.control.ButtonBase) return;
            go("", () -> showProductDetails(p));
        });
    }

    private int addToCart(Product p, int wanted) {
        int added = 0;
        while (added < wanted && shoppingCart.getQuantity(p.getId()) < p.getStock()) {
            shoppingCart.addProduct(p);
            added++;
        }
        showToast(added == 0 ? "No more stock available" : added + " x " + p.getName() + " added to cart");
        return added;
    }

    private void showProductDetails(Product p) {
        contentArea.getChildren().clear();
        Button back = secondaryButton("← Back to shop");
        back.setOnAction(e -> go(this::showUserProducts));
        StackPane picture = ProductImageManager.createProductImage(p.getImageFileName(), p.getEmoji(), 420, 420);

        Label name = new Label(p.getName()); name.getStyleClass().add("hero-title"); name.setStyle("-fx-font-size: 32px;");
        Label price = new Label(money(p.getPrice())); price.getStyleClass().add("summary-total"); price.setStyle("-fx-font-size: 30px;");
        Label stock = new Label(p.getStock() > 0 ? "In stock: " + p.getStock() : "Out of stock");
        stock.getStyleClass().add(p.getStock() > 5 ? "badge-ok" : "badge-low");

        Spinner<Integer> quantity = new Spinner<>(1, Math.max(1, p.getStock()), 1);
        quantity.setPrefWidth(90);
        HBox amount = new HBox(12, new Label("Quantity"), quantity);
        amount.setAlignment(Pos.CENTER_LEFT);

        Button buy = primaryButton("Buy Now");
        buy.setOnAction(e -> { addToCart(p, quantity.getValue()); go("My Cart", this::showUserCart); });
        Button add = primaryButton("Add to Cart");
        add.setOnAction(e -> addToCart(p, quantity.getValue()));
        Button save = secondaryButton("♡ Wishlist");
        save.setOnAction(e -> showToast(wishlist.addProduct(p)
                ? notificationManager.wishlistUpdated(p.getName()) : "Already in your wishlist"));
        buy.setDisable(p.getStock() <= 0);
        add.setDisable(p.getStock() <= 0);

        Label about = new Label(p.getName() + " from our " + p.getCategory() + " collection.\nProduct code: " + p.getId()
                + "\nPayment options: Cash, Card or Bank Transfer.");
        about.setWrapText(true);
        VBox info = new VBox(14, name, rating(p), price, stock, amount, new HBox(10, buy, add, save),
                new Separator(), new Label("Product details"), about);
        info.getStyleClass().add("sign-card");
        HBox.setHgrow(info, Priority.ALWAYS);

        FlowPane related = new FlowPane(14, 14);
        for (Product other : productManager.getAllProducts()) {
            if (other != null && other.getCategory().equals(p.getCategory()) && !other.getId().equals(p.getId())
                    && related.getChildren().size() < 5) related.getChildren().add(productCard(other, false));
        }
        Label more = new Label("Related Products"); more.getStyleClass().add("card-title");
        contentArea.getChildren().addAll(back, new HBox(22, picture, info), more, related);
        if (contentArea.getScene() != null && root.getCenter() instanceof ScrollPane scroll) scroll.setVvalue(0);
    }

    private void updateCartBadge() {
        if (cartLink == null) return;
        int items = 0;
        for (Product p : shoppingCart.getProducts()) if (p != null) items += shoppingCart.getQuantity(p.getId());
        cartLink.setText(items == 0 ? "My Cart" : "My Cart (" + items + ")");
    }

    private void signInVisitor() {
        if (SessionManager.isUser()) return;
        if (userManager.loginUser("visitor", "visitor123") == null) {
            userManager.registerUser("CUS-DEMO", "Visitor", "visitor@smartcart.demo",
                    "03000000000", "visitor", "visitor123");
            userManager.loginUser("visitor", "visitor123");
        }
    }

    // Empty page under the top bar, used by every customer screen
    private void openShell(String active) {
        contentArea = new VBox(18);
        contentArea.setPadding(new Insets(28));
        ScrollPane scroll = new ScrollPane(contentArea);
        scroll.setFitToWidth(true);
        root.setLeft(null);
        root.setTop(topNav(active));
        root.setCenter(scroll);
    }

    private void go(Runnable page) {
        go("Shop Products", page);
    }

    private void go(String active, Runnable page) {
        signInVisitor();
        openShell(active);
        page.run();
    }

    private Button wide(Button button) {
        button.setMaxWidth(Double.MAX_VALUE);
        return button;
    }

    private Button navLink(String text, String key, String active, Runnable action) {
        Button button = new Button(text);
        button.getStyleClass().add("top-link");
        if (key.equals(active)) button.getStyleClass().add("top-active");
        button.setMinWidth(Region.USE_PREF_SIZE);
        button.setOnAction(e -> action.run());
        return button;
    }

    private StackPane brandMark() {
        Label letter = new Label("S");
        letter.getStyleClass().add("mark-letter");
        StackPane mark = new StackPane(letter);
        mark.getStyleClass().add("mark");
        mark.setMinSize(38, 38);
        mark.setMaxSize(38, 38);
        return mark;
    }

    private HBox footer() {
        Label left = new Label("© 2026 SmartCart  •  Shop Smart. Live Better.");
        Label right = new Label("Data Structures Project  •  Ratings shown are sample data");
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        HBox bar = new HBox(left, gap, right);
        bar.getStyleClass().add("footer");
        return bar;
    }

    private HBox topNav(String active) {
        Label brand = new Label("SmartCart");
        brand.setGraphic(brandMark());
        brand.setGraphicTextGap(10);
        brand.getStyleClass().add("brand");
        brand.setMinWidth(Region.USE_PREF_SIZE);
        TextField search = new TextField();
        search.setPromptText("Search products...");
        styleField(search);
        search.setOnAction(e -> {
            String query = search.getText();
            go(() -> { pendingSearch = query; showUserProducts(); });
        });
        MenuButton account = new MenuButton("Account");
        account.getStyleClass().add("account");
        account.setMinWidth(Region.USE_PREF_SIZE);
        if (SessionManager.isUser()) {
            MenuItem profile = new MenuItem("My Profile");
            profile.setOnAction(e -> go("", this::showUserProfile));
            MenuItem saved = new MenuItem("Wishlist");
            saved.setOnAction(e -> go("", this::showUserWishlist));
            MenuItem out = new MenuItem("Logout");
            out.setOnAction(e -> {
                SessionManager.logout();
                shoppingCart.clearCart();
                wishlist.clearWishlist();
                showHome();
            });
            account.getItems().addAll(profile, saved, out);
        }
        MenuItem signIn = new MenuItem("Sign In / Register");
        signIn.setOnAction(e -> showSignIn());
        account.getItems().add(signIn);

        cartLink = navLink("My Cart", "My Cart", active, () -> go("My Cart", this::showUserCart));
        updateCartBadge();
        Region left = new Region(), right = new Region();
        HBox.setHgrow(left, Priority.ALWAYS);
        HBox.setHgrow(right, Priority.ALWAYS);
        HBox nav = new HBox(4, brand, left,
                navLink("Home", "Home", active, this::showHome),
                navLink("Shop Products", "Shop Products", active, () -> go(this::showUserProducts)),
                navLink("Recommendations", "Recommendations", active,
                        () -> go("Recommendations", this::showUserRecommendations)),
                cartLink,
                navLink("Orders", "Orders", active, () -> go("Orders", this::showUserOrders)),
                navLink("Contact Us", "Contact Us", active, () -> { openShell("Contact Us"); showContactPage(); }),
                right, search, account);
        nav.setAlignment(Pos.CENTER_LEFT);
        nav.setPadding(new Insets(12, 24, 12, 24));
        nav.getStyleClass().add("top-bar");
        return nav;
    }

    private void showRegistrationDialog() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Create User Account");
        dialog.setHeaderText("Enter your details to register");
        ButtonType create = new ButtonType("Register", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(create, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setPadding(new Insets(18));
        TextField name = new TextField();
        TextField email = new TextField();
        TextField phone = new TextField();
        TextField username = new TextField();
        PasswordField password = new PasswordField();
        name.setPromptText("Full name");
        email.setPromptText("Email address");
        phone.setPromptText("Phone number");
        username.setPromptText("Username (3-20 characters)");
        password.setPromptText("Password (minimum 6 characters)");
        grid.addRow(0, new Label("Name"), name);
        grid.addRow(1, new Label("Email"), email);
        grid.addRow(2, new Label("Phone"), phone);
        grid.addRow(3, new Label("Username"), username);
        grid.addRow(4, new Label("Password"), password);
        dialog.getDialogPane().setContent(grid);

        Button registerButton = (Button) dialog.getDialogPane().lookupButton(create);
        registerButton.addEventFilter(ActionEvent.ACTION, event -> {
            int nextCustomerNumber = customerManager.getCustomerCount() + 1;
            String customerId;
            do {
                customerId = "CUS-" + String.format(Locale.ROOT, "%04d", nextCustomerNumber++);
            } while (customerManager.searchCustomer(customerId) != null);

            String registrationError = userManager.getRegistrationError(
                    customerId, name.getText(), email.getText(), phone.getText(),
                    username.getText(), password.getText());

            if (registrationError != null) {
                event.consume();
                showAlert(Alert.AlertType.ERROR, registrationError);
                return;
            }

            boolean registered = userManager.registerUser(customerId, name.getText(),
                    email.getText(), phone.getText(), username.getText(), password.getText());

            if (!registered) {
                event.consume();
                showAlert(Alert.AlertType.ERROR,
                        "Account could not be created. Please check the details and try again.");
            }
        });

        if (dialog.showAndWait().orElse(ButtonType.CANCEL) == create) {
            showAlert(Alert.AlertType.INFORMATION, "Account created. You can now log in.");
        }
    }

    // ---------------- PANEL SHELLS ----------------

    private void showAdminPanel() {
        if (!SessionManager.isAdmin()) {
            showLoginScreen();
            return;
        }
        buildPanel("ADMIN PANEL", new String[]{"Dashboard", "Products", "Categories",
                "Customers", "Inventory", "Orders", "Reports", "Contact Us"}, true);
        showAdminDashboard();
    }

    private void showUserPanel() {
        if (!SessionManager.isUser()) {
            showLoginScreen();
            return;
        }
        showHome();
    }

    private void buildPanel(String panelTitle, String[] pages, boolean admin) {
        root.setTop(null);
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(22, 14, 22, 14));
        sidebar.setPrefWidth(245);
        sidebar.setMinWidth(245);
        sidebar.getStyleClass().add("sidebar");

        Label logo = new Label("SmartCart");
        logo.setFont(Font.font("Arial", 21));
        logo.setStyle("-fx-text-fill: " + WHITE + "; -fx-font-weight: bold;");
        Label role = new Label(panelTitle);
        role.setStyle("-fx-text-fill: " + TEAL + "; -fx-font-size: 11px; -fx-font-weight: bold;");
        sidebar.getChildren().addAll(logo, role, new Separator());

        for (String page : pages) {
            String glyph = switch (page) {
                case "Dashboard" -> "▦";
                case "Products", "Shop Products" -> "◈";
                case "Categories" -> "▤";
                case "Customers" -> "♙";
                case "Inventory" -> "▣";
                case "Orders", "My Orders" -> "▱";
                case "Reports" -> "▥";
                case "Shopping Cart" -> "🛒";
                case "Wishlist" -> "♡";
                case "Recommendations" -> "✦";
                case "My Profile" -> "♙";
                case "Contact Us" -> "✉";
                default -> "•";
            };
            Button button = new Button(glyph + "    " + page);
            button.setMaxWidth(Double.MAX_VALUE);
            button.setAlignment(Pos.CENTER_LEFT);
            button.getStyleClass().add("nav-button");
            if (page.equals("Dashboard")) button.getStyleClass().add("nav-active");
            button.setOnAction(e -> {
                sidebar.getChildren().forEach(n -> n.getStyleClass().remove("nav-active"));
                button.getStyleClass().add("nav-active");
                if (admin) {
                    switch (page) {
                        case "Dashboard" -> showAdminDashboard();
                        case "Products" -> showAdminProducts();
                        case "Categories" -> showAdminCategories();
                        case "Customers" -> showAdminCustomers();
                        case "Inventory" -> showAdminInventory();
                        case "Orders" -> showAdminOrders();
                        case "Reports" -> showAdminReports();
                        case "Contact Us" -> showContactPage();
                    }
                } else {
                    switch (page) {
                        case "Dashboard" -> showUserDashboard();
                        case "Shop Products" -> showUserProducts();
                        case "Categories" -> showUserCategories();
                        case "Shopping Cart" -> showUserCart();
                        case "Wishlist" -> showUserWishlist();
                        case "Recommendations" -> showUserRecommendations();
                        case "My Orders" -> showUserOrders();
                        case "My Profile" -> showUserProfile();
                        case "Contact Us" -> showContactPage();
                    }
                }
            });
            sidebar.getChildren().add(button);
        }

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        Button logout = secondaryButton("Logout");
        logout.setMaxWidth(Double.MAX_VALUE);
        logout.setOnAction(e -> {
            SessionManager.logout();
            shoppingCart.clearCart();
            wishlist.clearWishlist();
            showLoginScreen();
        });
        sidebar.getChildren().addAll(spacer, new Separator(), logout);

        contentArea = new VBox(18);
        contentArea.setPadding(new Insets(28));
        contentArea.setStyle("-fx-background-color: " + NAVY + ";");
        ScrollPane scroll = new ScrollPane(contentArea);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: " + NAVY + "; -fx-background-color: " + NAVY + ";");
        root.setLeft(sidebar);
        root.setCenter(scroll);
    }

    // ---------------- ADMIN PAGES ----------------

    private void showAdminDashboard() {
        clearContent("Admin Dashboard", "Store overview and management summary");
        HBox stats = new HBox(14);
        stats.getChildren().addAll(
                statCard("TOTAL PRODUCTS", String.valueOf(productManager.getTotalProducts())),
                statCard("CUSTOMERS", String.valueOf(customerManager.getCustomerCount())),
                statCard("PENDING ORDERS", String.valueOf(orderManager.getPendingCount())),
                statCard("TOTAL SALES", money(orderHistory.getTotalSpent())));
        contentArea.getChildren().add(stats);
        contentArea.getChildren().add(infoCard("Admin access", "You are signed in as " + SessionManager.getCurrentUsername()
                + ". Use the left navigation to manage products, categories, customers, stock and orders."));
    }

    private void showAdminProducts() {
        clearContent("Manage Products", "Add, edit, search and delete products");
        HBox toolbar = new HBox(10);
        TextField search = new TextField();
        search.setPromptText("Search product name, ID or category");
        styleField(search);
        Button add = primaryButton("+ Add Product");
        toolbar.getChildren().addAll(search, add);
        FlowPane cards = new FlowPane();
        cards.setHgap(14);
        cards.setVgap(14);
        Runnable refresh = () -> {
            cards.getChildren().clear();
            String q = search.getText() == null ? "" : search.getText().trim().toLowerCase(Locale.ROOT);
            for (Product p : productManager.getAllProducts()) {
                if (p != null && (p.getName().toLowerCase(Locale.ROOT).contains(q)
                        || p.getId().toLowerCase(Locale.ROOT).contains(q)
                        || p.getCategory().toLowerCase(Locale.ROOT).contains(q))) {
                    cards.getChildren().add(productCard(p, true));
                }
            }
        };
        search.textProperty().addListener((o, old, value) -> refresh.run());
        add.setOnAction(e -> showProductDialog(null, refresh));
        refresh.run();
        contentArea.getChildren().addAll(toolbar, cards);
    }

    private void showProductDialog(Product existing, Runnable refresh) {
        Dialog<ButtonType> dialog = new Dialog<>();
        boolean editing = existing != null;
        dialog.setTitle(editing ? "Edit Product" : "Add Product");
        dialog.setHeaderText(editing ? "Update product details" : "Enter new product details");
        ButtonType save = new ButtonType(editing ? "Update" : "Save", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(save, ButtonType.CANCEL);
        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10); grid.setPadding(new Insets(16));
        TextField id = new TextField(editing ? existing.getId() : nextProductId());
        id.setEditable(false);
        TextField name = new TextField(editing ? existing.getName() : "");
        ComboBox<String> category = new ComboBox<>();
        category.getItems().addAll(categoryManager.getAllCategories());
        if (editing) category.setValue(existing.getCategory());
        TextField price = new TextField(editing ? String.valueOf(existing.getPrice()) : "");
        TextField stock = new TextField(editing ? String.valueOf(existing.getStock()) : "");
        TextField emoji = new TextField(editing ? existing.getEmoji() : "📦");
        TextField image = new TextField(editing ? existing.getImageFileName() : "default.png");
        grid.addRow(0, new Label("Product ID"), id);
        grid.addRow(1, new Label("Name"), name);
        grid.addRow(2, new Label("Category"), category);
        grid.addRow(3, new Label("Price"), price);
        grid.addRow(4, new Label("Stock"), stock);
        grid.addRow(5, new Label("Emoji"), emoji);
        grid.addRow(6, new Label("Image filename"), image);
        dialog.getDialogPane().setContent(grid);
        Button saveButton = (Button) dialog.getDialogPane().lookupButton(save);
        saveButton.addEventFilter(ActionEvent.ACTION, event -> {
            try {
                if (name.getText().isBlank() || category.getValue() == null) throw new IllegalArgumentException("Enter product name and category.");
                double p = Double.parseDouble(price.getText().trim());
                int s = Integer.parseInt(stock.getText().trim());
                if (!Double.isFinite(p) || p <= 0 || s < 0) throw new IllegalArgumentException("Price must be positive and stock cannot be negative.");
                if (editing) {
                    existing.setName(name.getText().trim());
                    existing.setCategory(category.getValue());
                    existing.setPrice(p);
                    existing.setStock(s);
                    existing.setEmoji(emoji.getText().isBlank() ? "📦" : emoji.getText().trim());
                    existing.setImageFileName(image.getText().trim());
                } else {
                    Product product = new Product(id.getText(), name.getText().trim(), category.getValue(), p, s,
                            emoji.getText().isBlank() ? "📦" : emoji.getText().trim(),
                            image.getText().isBlank() ? "default.png" : image.getText().trim());
                    if (!productManager.addProduct(product)) throw new IllegalArgumentException("Could not add product. Check the product ID.");
                }
            } catch (Exception ex) {
                event.consume();
                showAlert(Alert.AlertType.ERROR, ex.getMessage() == null ? "Invalid product details." : ex.getMessage());
            }
        });
        if (dialog.showAndWait().orElse(ButtonType.CANCEL) == save && refresh != null) refresh.run();
    }

    private String nextProductId() {
        int max = 100;
        for (Product p : productManager.getAllProducts()) {
            if (p != null && p.getId().matches("P\\d+")) {
                try { max = Math.max(max, Integer.parseInt(p.getId().substring(1))); }
                catch (NumberFormatException ignored) { }
            }
        }
        return "P" + (max + 1);
    }

    private void showAdminCategories() {
        clearContent("Manage Categories", "Add categories or remove categories that have no products");
        HBox form = new HBox(10);
        TextField name = new TextField(); name.setPromptText("New category name"); styleField(name);
        Button add = primaryButton("Add Category");
        add.setOnAction(e -> {
            if (categoryManager.addCategory(name.getText())) { name.clear(); showAdminCategories(); }
            else showAlert(Alert.AlertType.WARNING, "Category is empty or already exists.");
        });
        form.getChildren().addAll(name, add);
        contentArea.getChildren().add(form);
        for (String category : categoryManager.getAllCategories()) {
            HBox row = new HBox(12); row.setAlignment(Pos.CENTER_LEFT); row.setPadding(new Insets(12)); row.setStyle(cardStyle());
            Label label = new Label(category + "  •  " + countProductsInCategory(category) + " products");
            label.setStyle("-fx-text-fill: " + TEXT + ";");
            Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
            Button delete = dangerButton("Delete");
            delete.setOnAction(e -> {
                if (countProductsInCategory(category) > 0) showAlert(Alert.AlertType.WARNING, "Move or delete this category's products first.");
                else { categoryManager.removeCategory(category); showAdminCategories(); }
            });
            row.getChildren().addAll(label, spacer, delete); contentArea.getChildren().add(row);
        }
    }

    private void showAdminCustomers() {
        clearContent("Customer Management", "Registered user accounts and customer details");
        if (customerManager.getCustomerCount() == 0) {
            contentArea.getChildren().add(infoCard("No customers yet", "User registrations will appear here."));
            return;
        }
        for (Customer customer : customerManager.getAllCustomers()) {
            if (customer == null) continue;
            contentArea.getChildren().add(infoCard(customer.getName(),
                    "ID: " + customer.getCustomerId() + "\nEmail: " + customer.getEmail() + "\nPhone: " + customer.getPhone()));
        }
    }

    private void showAdminInventory() {
        clearContent("Inventory Management", "Update stock quantities and monitor availability");
        for (Product p : productManager.getAllProducts()) {
            if (p == null) continue;
            HBox row = new HBox(12); row.setAlignment(Pos.CENTER_LEFT); row.setPadding(new Insets(12)); row.setStyle(cardStyle());
            Label product = new Label(p.getName() + "  |  " + p.getId() + "  |  Stock: " + p.getStock());
            product.setStyle("-fx-text-fill: " + TEXT + ";");
            Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
            TextField stock = new TextField(String.valueOf(p.getStock())); stock.setPrefWidth(85); styleField(stock);
            Button update = primaryButton("Update");
            update.setOnAction(e -> {
                try { int value = Integer.parseInt(stock.getText().trim()); if (value < 0) throw new NumberFormatException(); p.setStock(value); showAdminInventory(); }
                catch (NumberFormatException ex) { showAlert(Alert.AlertType.ERROR, "Enter a whole number zero or greater."); }
            });
            row.getChildren().addAll(thumb(p), product, spacer, stock, update); contentArea.getChildren().add(row);
        }
    }

    private void showAdminOrders() {
        clearContent("Order Management", "Process the next order in the queue");
        Label pending = subtitle("Pending orders: " + orderManager.getPendingCount());
        Button process = primaryButton("Process Next Order");
        process.setOnAction(e -> {
            Order order = orderManager.processNextOrder();
            if (order == null) showAlert(Alert.AlertType.INFORMATION, "There are no pending orders.");
            else showAlert(Alert.AlertType.INFORMATION, "Order " + order.getOrderId() + " marked Completed.");
            showAdminOrders();
        });
        contentArea.getChildren().addAll(pending, process, subtitle("All placed orders"));
        for (Order order : orderHistory.getAllOrders()) {
            if (order != null) contentArea.getChildren().add(infoCard(order.getOrderId(),
                    "Status: " + order.getStatus() + "\nAmount: " + money(order.getTotalAmount())));
        }
    }

    private void showAdminReports() {
        clearContent("Reports", "Current project statistics");
        String report = "SMARTCART ADMIN REPORT\n\n"
                + "Products: " + productManager.getTotalProducts() + "\n"
                + "Categories: " + categoryManager.getCategoryCount() + "\n"
                + "Customers: " + customerManager.getCustomerCount() + "\n"
                + "Pending Orders: " + orderManager.getPendingCount() + "\n"
                + "Recorded Orders: " + orderHistory.getOrderCount() + "\n"
                + "Total Sales: " + money(orderHistory.getTotalSpent()) + "\n"
                + "Total Stock Units: " + inventoryManager.getTotalStock();
        TextArea area = reportArea(report); contentArea.getChildren().add(area);
    }

    // ---------------- USER PAGES ----------------

    private void showUserDashboard() {
        clearContent("Welcome to SmartCart", "Browse products, manage your cart and track your orders");
        Customer customer = SessionManager.getCurrentCustomer();
        if (customer != null) contentArea.getChildren().add(subtitle("Hello, " + customer.getName() + "!"));
        HBox welcome = new HBox(18);
        welcome.setAlignment(Pos.CENTER_LEFT);
        welcome.setPadding(new Insets(20));
        welcome.setStyle("-fx-background-color: linear-gradient(to right, #4b2e73, #8b5fbf); -fx-background-radius: 18; -fx-border-color: #C8B9DD; -fx-border-radius: 18;");
        VBox welcomeText = new VBox(8);
        Label welcomeTitle = new Label("Find something you'll love.");
        welcomeTitle.setStyle("-fx-text-fill: #F8FAFC; -fx-font-size: 23px; -fx-font-weight: bold;");
        Label welcomeSub = new Label("Explore 8 categories, discover new favourites and shop smarter.");
        welcomeSub.setWrapText(true);
        welcomeSub.setStyle("-fx-text-fill: #EBDDFB; -fx-font-size: 13px;");
        Button explore = primaryButton("Explore products  →");
        explore.setOnAction(e -> showUserProducts());
        welcomeText.getChildren().addAll(welcomeTitle, welcomeSub, explore);
        Region fill = new Region(); HBox.setHgrow(fill, Priority.ALWAYS);
        ImageView cartMark = ProductImageManager.createImageView("hero-cart.png", 240, 170);
        welcome.getChildren().addAll(welcomeText, fill, cartMark);
        contentArea.getChildren().add(welcome);
        HBox stats = new HBox(14);
        stats.getChildren().addAll(statCard("CART ITEMS", String.valueOf(shoppingCart.getItemCount())),
                statCard("CART TOTAL", money(shoppingCart.getTotal())),
                statCard("WISHLIST", String.valueOf(wishlist.getSize())),
                statCard("MY ORDERS", String.valueOf(getCurrentUserOrders().size())));
        contentArea.getChildren().add(stats);
        contentArea.getChildren().add(subtitle("Featured products"));
        FlowPane featured = new FlowPane(); featured.setHgap(14); featured.setVgap(14);
        Product[] products = productManager.getAllProducts();
        for (String wanted : new String[]{"laptop.png", "headphones.png", "shoes.png", "handbag.png",
                "perfume.png", "tea.png", "backpack.png", "camera.png"}) {
            for (Product p : products) {
                if (p != null && p.getImageFileName().equals(wanted)) {
                    featured.getChildren().add(productCard(p, false));
                    break;
                }
            }
        }
        contentArea.getChildren().add(featured);
    }

    private void showUserProducts() {
        clearContent("Shop Products", "Search and browse products from all store categories");
        HBox filters = new HBox(10);
        TextField search = new TextField(); search.setPromptText("Search name, ID or category"); styleField(search);
        ComboBox<String> category = new ComboBox<>(); category.getItems().add("All Categories"); category.getItems().addAll(categoryManager.getAllCategories()); category.setValue("All Categories");
        ComboBox<String> sort = new ComboBox<>(); sort.getItems().addAll("Default", "Price: Low to High", "Price: High to Low", "Name A-Z"); sort.setValue("Default");
        filters.getChildren().addAll(search, category, sort);
        FlowPane cards = new FlowPane(); cards.setHgap(14); cards.setVgap(14);
        Runnable refresh = () -> {
            cards.getChildren().clear();
            List<Product> matches = new ArrayList<>();
            String q = search.getText() == null ? "" : search.getText().trim().toLowerCase(Locale.ROOT);
            for (Product p : productManager.getAllProducts()) {
                if (p == null) continue;
                boolean categoryMatch = category.getValue() == null || category.getValue().equals("All Categories") || p.getCategory().equalsIgnoreCase(category.getValue());
                boolean searchMatch = p.getName().toLowerCase(Locale.ROOT).contains(q) || p.getId().toLowerCase(Locale.ROOT).contains(q) || p.getCategory().toLowerCase(Locale.ROOT).contains(q);
                if (categoryMatch && searchMatch) matches.add(p);
            }
            Product[] result = matches.toArray(new Product[0]);
            UserProductSortManager sorter = new UserProductSortManager();
            if ("Price: Low to High".equals(sort.getValue())) result = sorter.sortByPriceAscending(result);
            else if ("Price: High to Low".equals(sort.getValue())) result = sorter.sortByPriceDescending(result);
            else if ("Name A-Z".equals(sort.getValue())) result = sorter.sortByName(result);
            for (Product p : result) cards.getChildren().add(productCard(p, false));
        };
        search.textProperty().addListener((o, old, value) -> refresh.run());
        search.setText(pendingSearch);
        pendingSearch = "";
        category.setOnAction(e -> refresh.run()); sort.setOnAction(e -> refresh.run());
        refresh.run();
        contentArea.getChildren().addAll(filters, cards);
    }

    private void showUserCategories() {
        clearContent("Shop by Category", "Choose a category to browse its products");
        FlowPane tiles = new FlowPane(16, 16);
        for (String category : categoryManager.getAllCategories()) {
            String image = "default.png";
            for (Product p : productManager.getAllProducts())
                if (p != null && p.getCategory().equalsIgnoreCase(category)) { image = p.getImageFileName(); break; }
            VBox tile = new VBox(8, ProductImageManager.createProductImage(image, "📦", 210, 160));
            Label name = new Label(category); name.getStyleClass().add("product-name");
            tile.getChildren().addAll(name, subtitle(countProductsInCategory(category) + " products"));
            tile.getStyleClass().add("product-card");
            tile.setOnMouseClicked(e -> showCategoryProducts(category));
            tiles.getChildren().add(tile);
        }
        contentArea.getChildren().add(tiles);
    }

    private void showCategoryProducts(String category) {
        clearContent(category, "Products in " + category);
        FlowPane cards = new FlowPane(); cards.setHgap(14); cards.setVgap(14);
        for (Product p : productManager.getAllProducts()) if (p != null && p.getCategory().equalsIgnoreCase(category)) cards.getChildren().add(productCard(p, false));
        contentArea.getChildren().add(cards);
    }

    private void showUserCart() {
        clearContent("Shopping Cart", "Review your items and complete checkout");
        Product[] products = shoppingCart.getProducts();
        updateCartBadge();
        if (products.length == 0) { contentArea.getChildren().add(infoCard("Your cart is empty", "Visit Shop Products to add items.")); return; }
        VBox items = new VBox(12);
        HBox.setHgrow(items, Priority.ALWAYS);
        for (Product p : products) {
            if (p == null) continue;
            int quantity = shoppingCart.getQuantity(p.getId());
            HBox row = new HBox(12); row.setAlignment(Pos.CENTER_LEFT); row.setPadding(new Insets(12)); row.setStyle(cardStyle());
            Label details = new Label(p.getName() + "  |  " + money(p.getPrice()) + "  |  Quantity: " + quantity);
            details.setStyle("-fx-text-fill: " + TEXT + ";");
            Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
            Button minus = secondaryButton("-"); Button plus = secondaryButton("+"); Button remove = dangerButton("Remove");
            minus.setOnAction(e -> { shoppingCart.decreaseQuantity(p.getId()); showUserCart(); });
            plus.setOnAction(e -> { if (shoppingCart.getQuantity(p.getId()) < p.getStock()) shoppingCart.addProduct(p); else showAlert(Alert.AlertType.WARNING, "No more stock available."); showUserCart(); });
            remove.setOnAction(e -> { shoppingCart.removeProduct(p.getId()); showUserCart(); });
            row.getChildren().addAll(thumb(p), details, spacer, minus, plus, remove); items.getChildren().add(row);
        }
        Label heading = new Label("Order Summary");
        heading.getStyleClass().add("card-title");
        Label total = new Label("Total: " + money(shoppingCart.getTotal()));
        total.getStyleClass().add("summary-total");
        Button checkout = wide(primaryButton("Proceed to Checkout")); checkout.setOnAction(e -> showCheckoutDialog());
        Button more = wide(secondaryButton("Continue Shopping")); more.setOnAction(e -> go(this::showUserProducts));
        Button clear = wide(dangerButton("Clear Cart")); clear.setOnAction(e -> { shoppingCart.clearCart(); showUserCart(); });
        VBox summary = new VBox(12, heading, total, checkout, more, clear);
        summary.getStyleClass().add("sign-card");
        summary.setMinWidth(300);
        summary.setMaxHeight(Region.USE_PREF_SIZE);
        contentArea.getChildren().add(new HBox(18, items, summary));
    }

    private void showCheckoutDialog() {
        if (!orderValidator.canPlaceOrder(shoppingCart)) {
            showAlert(Alert.AlertType.WARNING, "Your cart is empty or contains unavailable products."); return;
        }
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Checkout"); dialog.setHeaderText("Select payment method");
        ButtonType pay = new ButtonType("Pay & Place Order", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(pay, ButtonType.CANCEL);
        VBox box = new VBox(12); box.setPadding(new Insets(18));
        Label amount = new Label("Total amount: " + money(shoppingCart.getTotal()));
        ToggleGroup group = new ToggleGroup();
        RadioButton cash = new RadioButton("Cash"); cash.setToggleGroup(group); cash.setSelected(true);
        RadioButton card = new RadioButton("Card"); card.setToggleGroup(group);
        RadioButton bank = new RadioButton("Bank Transfer"); bank.setToggleGroup(group);
        box.getChildren().addAll(amount, cash, card, bank); dialog.getDialogPane().setContent(box);
        if (dialog.showAndWait().orElse(ButtonType.CANCEL) != pay) return;
        String method = cash.isSelected() ? "cash" : card.isSelected() ? "card" : "bank transfer";
        double total = shoppingCart.getTotal();
        if (!paymentManager.processPayment(total, method)) { showAlert(Alert.AlertType.ERROR, "Payment could not be processed."); return; }
        Product[] ordered = shoppingCart.getProducts();
        int[] quantities = new int[ordered.length];
        for (int i = 0; i < ordered.length; i++) quantities[i] = shoppingCart.getQuantity(ordered[i].getId());
        Order order = orderManager.createOrder(shoppingCart);
        if (order == null) { paymentManager.resetPayment(); showAlert(Alert.AlertType.ERROR, "Could not create order."); return; }
        for (int i = 0; i < ordered.length; i++) {
            if (!inventoryManager.reduceStock(ordered[i].getId(), quantities[i])) {
                showAlert(Alert.AlertType.ERROR, "Stock update failed for " + ordered[i].getName() + ". Contact the administrator.");
                return;
            }
            purchaseHistory.recordPurchase(ordered[i], quantities[i]);
            recommendationEngine.updatePurchaseHistory(ordered[i], quantities[i]);
        }
        orderHistory.addOrder(order);
        ordersByUsername.computeIfAbsent(SessionManager.getCurrentUsername(), k -> new ArrayList<>()).add(order);
        shoppingCart.clearCart(); paymentManager.resetPayment();
        showAlert(Alert.AlertType.INFORMATION, "Order placed successfully!\nOrder ID: " + order.getOrderId() + "\nPayment: " + method + "\nTotal: " + money(total));
        openShell("Orders");
        showUserOrders();
    }

    private void showUserWishlist() {
        clearContent("My Wishlist", "Products saved for later");
        Product[] products = wishlist.getAllProducts();
        if (products.length == 0) { contentArea.getChildren().add(infoCard("Wishlist is empty", "Use Add to Wishlist on a product.")); return; }
        FlowPane cards = new FlowPane(); cards.setHgap(14); cards.setVgap(14);
        for (Product p : products) if (p != null) cards.getChildren().add(productCard(p, false, true));
        contentArea.getChildren().add(cards);
    }

    private void showUserRecommendations() {
        clearContent("Smart Recommendations", "Recommendations use the Product Graph and purchase history");
        Product[] recommendations = recommendationEngine.getPersonalizedRecommendations();
        if (recommendations.length == 0) {
            contentArea.getChildren().add(infoCard("Recommendations will appear here", "Browse products and place orders to build purchase history."));
        } else {
            FlowPane cards = new FlowPane(); cards.setHgap(14); cards.setVgap(14);
            for (Product p : recommendations) cards.getChildren().add(productCard(p, false));
            contentArea.getChildren().add(cards);
        }
    }

    private void showUserOrders() {
        clearContent("My Orders", "Your order history and current statuses");
        List<Order> orders = getCurrentUserOrders();
        if (orders.isEmpty()) { contentArea.getChildren().add(infoCard("No orders yet", "Your placed orders will appear here.")); return; }
        for (Order order : orders) contentArea.getChildren().add(infoCard(order.getOrderId(),
                "Status: " + order.getStatus() + "\nItems: " + order.getItemCount() + "\nTotal: " + money(order.getTotalAmount())
                        + "\nDate: " + order.getOrderDate()));
    }

    private List<Order> getCurrentUserOrders() {
        return ordersByUsername.getOrDefault(SessionManager.getCurrentUsername(), new ArrayList<>());
    }

    private void showUserProfile() {
        clearContent("My Profile", "Your registered account information");
        Customer customer = SessionManager.getCurrentCustomer();
        if (customer == null) { contentArea.getChildren().add(infoCard("Profile unavailable", "No customer profile is linked to this account.")); return; }
        contentArea.getChildren().add(infoCard(customer.getName(), "Customer ID: " + customer.getCustomerId()
                + "\nEmail: " + customer.getEmail() + "\nPhone: " + customer.getPhone()
                + "\nUsername: " + SessionManager.getCurrentUsername()));
    }

    // ---------------- SHARED CONTENT / CARDS ----------------

    private VBox productCard(Product product, boolean admin) { return productCard(product, admin, false); }

    private VBox productCard(Product product, boolean admin, boolean fromWishlist) {
        VBox card = new VBox(8);
        card.setPrefWidth(238); card.setMinWidth(238); card.setMaxWidth(238);
        card.getStyleClass().add("product-card");
        StackPane image = ProductImageManager.createProductImage(product.getImageFileName(), product.getEmoji(), 214, 180);
        Label name = new Label(product.getName()); name.getStyleClass().add("product-name");
        Label meta = subtitle(product.getCategory() + "  |  " + product.getId());
        Label price = new Label(money(product.getPrice())); price.getStyleClass().add("product-price");
        Label stock = new Label(product.getStock() <= 0 ? "Out of stock"
                : product.getStock() <= 5 ? "Only " + product.getStock() + " left" : "In stock: " + product.getStock());
        stock.getStyleClass().add(product.getStock() <= 5 ? "badge-low" : "badge-ok");
        if (!admin) openOnClick(card, product);
        card.getChildren().addAll(image, name, meta, price, rating(product), stock);
        if (admin) {
            HBox actions = new HBox(7); Button edit = secondaryButton("Edit"); Button delete = dangerButton("Delete");
            edit.setOnAction(e -> showProductDialog(product, () -> showAdminProducts()));
            delete.setOnAction(e -> {
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete " + product.getName() + "?", ButtonType.YES, ButtonType.NO);
                if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) { productManager.deleteProduct(product.getId()); rebuildRecommendationGraph(); showAdminProducts(); }
            });
            actions.getChildren().addAll(edit, delete); card.getChildren().add(actions);
        } else {
            Button addCart = primaryButton("Add to Cart"); addCart.setMaxWidth(Double.MAX_VALUE);
            addCart.setDisable(product.getStock() <= 0);
            addCart.setOnAction(e -> {
                int current = shoppingCart.getQuantity(product.getId());
                if (current >= product.getStock()) showAlert(Alert.AlertType.WARNING, "No more stock available.");
                else { shoppingCart.addProduct(product); showToast(notificationManager.productAdded(product.getName())); }
            });
            Button wish = secondaryButton(fromWishlist ? "Remove from Wishlist" : "Add to Wishlist"); wish.setMaxWidth(Double.MAX_VALUE);
            wish.setOnAction(e -> {
                if (fromWishlist) { wishlist.removeProduct(product.getId()); showUserWishlist(); }
                else if (wishlist.addProduct(product)) showToast(notificationManager.wishlistUpdated(product.getName()));
                else showAlert(Alert.AlertType.INFORMATION, "Product is already in your wishlist.");
            });
            card.getChildren().addAll(addCart, wish);
        }
        return card;
    }

    private StackPane thumb(Product p) {
        StackPane picture = ProductImageManager.createProductImage(p.getImageFileName(), p.getEmoji(), 64, 64);
        if (SessionManager.isUser()) openOnClick(picture, p);
        return picture;
    }

    private void showToast(String message) {
        updateCartBadge();
        Label toast = new Label(message);
        toast.getStyleClass().add("toast");
        javafx.stage.Popup popup = new javafx.stage.Popup();
        popup.getContent().add(toast);
        toast.getStylesheets().add(Main.class.getResource("/css/style.css").toExternalForm());
        popup.show(stage, stage.getX() + stage.getWidth() - 360, stage.getY() + stage.getHeight() - 90);
        javafx.animation.PauseTransition wait = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(2));
        wait.setOnFinished(e -> popup.hide());
        wait.play();
    }

    private void showContactPage() {
        boolean loggedIn = SessionManager.isAdmin() || SessionManager.isUser();

        VBox page = new VBox(18);
        page.setPadding(new Insets(26));
        page.setMaxWidth(1120);
        page.setStyle("-fx-background-color: " + NAVY + ";");

        HBox heading = new HBox(12);
        heading.setAlignment(Pos.CENTER_LEFT);
        VBox brand = new VBox(4,
                new Label("SMARTCART"),
                subtitle("SMART SHOPPING CART & RECOMMENDATION SYSTEM"));
        ((Label) brand.getChildren().get(0)).setStyle(
                "-fx-text-fill: " + TEAL + "; -fx-font-size: 22px; -fx-font-weight: bold;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label badge = new Label("ACADEMIC PROJECT");
        badge.setStyle("-fx-text-fill: " + TEAL + "; -fx-background-color: #F4EFF8;"
                + "-fx-background-radius: 18; -fx-padding: 9 16; -fx-font-size: 10px; -fx-font-weight: bold;");
        heading.getChildren().addAll(brand, spacer, badge);

        Separator line1 = new Separator();
        HBox facts = new HBox(14,
                infoCard("UNIVERSITY", "HITMS"),
                infoCard("SUBJECT", "Data Structures"),
                infoCard("PROJECT SUPERVISORS", "Sir Syed Mohid Hassan\nMiss Rashida Sohail"));
        for (javafx.scene.Node node : facts.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        Label developed = new Label("Developed By");
        developed.setStyle("-fx-text-fill: " + TEXT + "; -fx-font-size: 17px; -fx-font-weight: bold;");
        HBox members = new HBox(14,
                infoCard("MARYAM SHAIKH", "Roll No: 25BSCS140"),
                infoCard("AISHA KK", "Roll No: 25BSCS119"));
        for (javafx.scene.Node node : members.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        Label footer = subtitle("© 2026 SmartCart Project. All Rights Reserved.     Designed & Developed as an Academic Project");
        VBox.setMargin(footer, new Insets(8, 0, 0, 0));
        page.getChildren().addAll(heading, line1, facts, new Separator(), developed, members, new Separator(), footer);

        if (loggedIn) {
            clearContent("Contact Us", "Project and group information");
            contentArea.getChildren().add(page);
        } else {
            root.setLeft(null);
            root.setTop(topNav("Contact Us"));
            StackPane center = new StackPane(page);
            center.setStyle("-fx-background-color: " + NAVY + ";");
            ScrollPane scroll = new ScrollPane(center);
            scroll.setFitToWidth(true);
            scroll.setStyle("-fx-background: " + NAVY + ";");
            root.setCenter(scroll);
        }
    }

    private void clearContent(String heading, String description) {
        contentArea.getChildren().clear();
        contentArea.getChildren().addAll(title(heading), subtitle(description));
    }

    private VBox statCard(String heading, String value) {
        VBox box = new VBox(8); box.setPadding(new Insets(17)); box.setMinWidth(170); box.setPrefWidth(220); box.setStyle(cardStyle());
        Label h = subtitle(heading); Label v = new Label(value); v.setStyle("-fx-text-fill: " + TEAL + "; -fx-font-size: 23px; -fx-font-weight: bold;");
        box.getChildren().addAll(h, v); return box;
    }

    private VBox infoCard(String heading, String body) {
        VBox box = new VBox(8); box.setPadding(new Insets(16)); box.setStyle(cardStyle());
        Label h = new Label(heading); h.setStyle("-fx-text-fill: " + TEXT + "; -fx-font-weight: bold; -fx-font-size: 15px;");
        Label b = new Label(body); b.setWrapText(true); b.setStyle("-fx-text-fill: " + MUTED + ";");
        box.getChildren().addAll(h, b); return box;
    }

    private Label title(String text) {
        Label label = new Label(text); label.setFont(Font.font("Arial", 29));
        label.setStyle("-fx-text-fill: " + TEXT + "; -fx-font-weight: bold;"); return label;
    }

    private Label subtitle(String text) {
        Label label = new Label(text); label.setWrapText(true); label.setStyle("-fx-text-fill: " + MUTED + "; -fx-font-size: 13px;"); return label;
    }

    private Button primaryButton(String text) {
        Button b = new Button(text); b.setStyle("-fx-background-color: linear-gradient(to right, #7b35c4, #55208f); -fx-text-fill: #FFFFFF; -fx-font-weight: bold; -fx-background-radius: 11; -fx-padding: 11 18; -fx-cursor: hand;"); return b;
    }

    private Button secondaryButton(String text) {
        Button b = new Button(text); b.setStyle("-fx-background-color: #F2ECF7; -fx-text-fill: " + TEXT + "; -fx-border-color: #E5D9ED; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 10 15; -fx-cursor: hand;"); return b;
    }

    private Button dangerButton(String text) {
        Button b = new Button(text); b.setStyle("-fx-background-color: #A85F72; -fx-text-fill: white; -fx-background-radius: 7; -fx-padding: 9 14;"); return b;
    }

    private void styleField(TextField field) {
        field.setStyle("-fx-background-color: #FBF9FD; -fx-text-fill: " + TEXT + "; -fx-prompt-text-fill: #9A8EA4; -fx-background-radius: 11; -fx-border-color: #E5D9ED; -fx-border-radius: 11; -fx-border-width: 1.2; -fx-padding: 11 14;");
    }

    private String sidebarButtonStyle() {
        return "-fx-background-color: #51465F; -fx-text-fill: #FFFFFF; -fx-background-radius: 9; -fx-padding: 11 12; -fx-font-size: 13px; -fx-cursor: hand;";
    }

    private String cardStyle() {
        return "-fx-background-color: " + CARD + "; -fx-background-radius: 15; -fx-border-color: " + BORDER + "; -fx-border-radius: 15; -fx-effect: dropshadow(gaussian, rgba(48,43,58,0.08), 14, 0.12, 0, 4);";
    }

    private TextArea reportArea(String text) {
        TextArea area = new TextArea(text); area.setEditable(false); area.setWrapText(true); area.setPrefRowCount(20);
        area.setStyle("-fx-control-inner-background: #FFFFFF; -fx-text-fill: " + TEXT + "; -fx-highlight-fill: " + TEAL + ";"); return area;
    }

    private int countProductsInCategory(String category) {
        int count = 0;
        for (Product p : productManager.getAllProducts()) if (p != null && p.getCategory().equalsIgnoreCase(category)) count++;
        return count;
    }

    private String money(double amount) {
        return "Rs. " + String.format(Locale.US, "%,.2f", amount);
    }

    private void rebuildRecommendationGraph() {
        productGraph.buildGraph(productManager.getAllProducts());
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type); alert.setHeaderText(null); alert.setContentText(message); alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
