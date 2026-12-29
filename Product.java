
package com.smartcart;

public class Product {

    private String id;
    private String name;
    private String category;
    private double price;
    private int stock;
    private String emoji;
    private String imageFileName;

    // Constructor with automatic image filename
    public Product(String id, String name, String category,
                   double price, int stock, String emoji) {

        this(id, name, category, price, stock, emoji,
             getDefaultImage(name));
    }

    // Constructor with custom image filename
    public Product(String id, String name, String category,
                   double price, int stock, String emoji,
                   String imageFileName) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be empty.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }

        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Invalid product price.");
        }

        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }

        this.id = id.trim();
        this.name = name.trim();
        this.category = category.trim();
        this.price = price;
        this.stock = stock;
        this.emoji = (emoji == null || emoji.isBlank()) ? "📦" : emoji.trim();

        this.imageFileName =
                (imageFileName == null || imageFileName.isBlank())
                ? getDefaultImage(name)
                : imageFileName.trim();
    }

    // Automatically identify image based on product name
    private static String getDefaultImage(String name) {
        // Every catalogue product has its own picture in images/products
        if (name != null) {
            String own = "products/" + name.trim().toLowerCase().replaceAll("[^a-z0-9]+", "-") + ".png";
            if (Product.class.getResource("/images/" + own) != null) return own;
        }

        if (name == null) return "default.png";

        String product = name.toLowerCase();

        // Electronics
        if (product.contains("laptop")) return "laptop.png";
        if (product.contains("headphone")) return "headphones.png";
        if (product.contains("keyboard")) return "keyboard.png";
        if (product.contains("mouse")) return "mouse.png";
        if (product.contains("smartphone") || product.contains("phone"))
            return "smartphone.png";
        if (product.contains("watch")) return "smartwatch.png";
        if (product.contains("camera")) return "camera.png";
        if (product.contains("speaker")) return "speaker.png";
        if (product.contains("tablet")) return "tablet.png";
        if (product.contains("monitor")) return "monitor.png";
        if (product.contains("printer")) return "printer.png";
        if (product.contains("power bank")) return "powerbank.png";
        if (product.contains("console")) return "gaming-console.png";

        // Fashion
        if (product.contains("shirt")) return "shirt.png";
        if (product.contains("jeans")) return "jeans.png";
        if (product.contains("hoodie")) return "hoodie.png";
        if (product.contains("shoe")) return "shoes.png";
        if (product.contains("shoulder bag")) return "shoulder-bag.png";
        if (product.contains("handbag")) return "handbag.png";
        if (product.contains("sunglasses")) return "sunglasses.png";
        if (product.contains("jacket")) return "jacket.png";
        if (product.contains("card holder")) return "card-holder.png";
        if (product.contains("wallet")) return "wallet.png";
        if (product.contains("cap")) return "cap.png";

        // Grocery
        if (product.contains("rice")) return "rice.png";
        if (product.contains("oil")) return "cooking-oil.png";
        if (product.contains("sugar")) return "sugar.png";
        if (product.contains("tea")) return "tea.png";
        if (product.contains("milk")) return "milk.png";
        if (product.contains("biscuit")) return "biscuits.png";
        if (product.contains("cereal")) return "cereal.png";
        if (product.contains("chocolate")) return "chocolate.png";
        if (product.contains("juice")) return "juice.png";
        if (product.contains("water flask")) return "water-flask.png";
        if (product.contains("mineral water")) return "mineral-water.png";
        if (product.contains("water")) return "water.png";

        // Home and Kitchen
        if (product.contains("kettle")) return "kettle.png";
        if (product.contains("blender")) return "blender.png";
        if (product.contains("microwave")) return "microwave.png";
        if (product.contains("toaster")) return "toaster.png";
        if (product.contains("dinner set")) return "dinner-set.png";
        if (product.contains("lamp")) return "lamp.png";
        if (product.contains("bedsheet")) return "bedsheet.png";
        if (product.contains("clock")) return "clock.png";
        if (product.contains("vacuum")) return "vacuum.png";

        // Beauty
        if (product.contains("face wash")) return "facewash.png";
        if (product.contains("moisturizer")) return "moisturizer.png";
        if (product.contains("perfume")) return "perfume.png";
        if (product.contains("shampoo")) return "shampoo.png";
        if (product.contains("sunscreen")) return "sunscreen.png";
        if (product.contains("lipstick")) return "lipstick.png";
        if (product.contains("comb")) return "comb-set.png";
        if (product.contains("dryer")) return "hairdryer.png";
        if (product.contains("makeup")) return "makeup.png";
        if (product.contains("lotion")) return "lotion.png";

        // Sports
        if (product.contains("football")) return "football.png";
        if (product.contains("cricket")) return "cricket-bat.png";
        if (product.contains("badminton")) return "badminton.png";
        if (product.contains("dumbbell")) return "dumbbells.png";
        if (product.contains("yoga")) return "yoga-mat.png";
        if (product.contains("skipping")) return "skipping-rope.png";
        if (product.contains("basketball")) return "basketball.png";
        if (product.contains("gym bag")) return "gym-bag.png";

        // Stationery
        if (product.contains("office file")) return "office-file-set.png";
        if (product.contains("color pencil")) return "colors.png";
        if (product.contains("pencil")) return "pencil.png";
        if (product.contains("notebook")) return "notebook.png";
        if (product.contains("pen")) return "pen.png";
        if (product.contains("pencil") || product.contains("pencil box")) return "pencil.png";
        if (product.contains("calculator")) return "calculator.png";
        if (product.contains("color")) return "colors.png";
        if (product.contains("drawing book")) return "drawing-book.png";
        if (product.contains("marker")) return "markers.png";
        if (product.contains("sticky")) return "sticky-notes.png";

        // Bags and Accessories
        if (product.contains("school bag")) return "school-bag.png";
        if (product.contains("backpack")) return "backpack.png";
        if (product.contains("laptop bag")) return "laptop-bag.png";
        if (product.contains("suitcase")) return "suitcase.png";
        if (product.contains("keychain")) return "keychain.png";
        if (product.contains("pouch")) return "pouch.png";
        if (product.contains("umbrella")) return "umbrella.png";
        if (product.contains("sling bag")) return "sling-bag.png";
        if (product.contains("belt")) return "belt.png";

        return "default.png";
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getImageFileName() {
        return imageFileName;
    }

    // Setters
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    public void setImageFileName(String imageFileName) {
        if (imageFileName != null && !imageFileName.isBlank()) {
            this.imageFileName = imageFileName.trim();
        }
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name.trim();
        }
    }

    public void setCategory(String category) {
        if (category != null && !category.isBlank()) {
            this.category = category.trim();
        }
    }

    public void setPrice(double price) {
        if (Double.isFinite(price) && price >= 0) {
            this.price = price;
        }
    }

    public void setEmoji(String emoji) {
        if (emoji != null && !emoji.isBlank()) {
            this.emoji = emoji.trim();
        }
    }
}
