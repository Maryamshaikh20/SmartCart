
package com.smartcart;

public class ProductManager {

    private HashTable products = new HashTable(211);

    public ProductManager() {
        loadSampleProducts();
    }

    // Load 80 sample products
    private void loadSampleProducts() {

        // ELECTRONICS
        addSample("P101", "Laptop", "Electronics", 85000, 15, "💻");
        addSample("P102", "Smartphone", "Electronics", 65000, 20, "📱");
        addSample("P103", "Tablet", "Electronics", 35000, 12, "📲");
        addSample("P104", "Smart Watch", "Electronics", 12000, 18, "⌚");
        addSample("P105", "Digital Camera", "Electronics", 55000, 8, "📷");
        addSample("P106", "Bluetooth Speaker", "Electronics", 7500, 25, "🔊");
        addSample("P107", "LED Monitor", "Electronics", 28000, 10, "🖥️");
        addSample("P108", "Power Bank", "Electronics", 4500, 30, "🔋");
        addSample("P109", "Gaming Console", "Electronics", 95000, 7, "🎮");
        addSample("P110", "Printer", "Electronics", 32000, 9, "🖨️");

        // FASHION
        addSample("P111", "Men T-Shirt", "Fashion", 1800, 40, "👕");
        addSample("P112", "Jeans", "Fashion", 3500, 25, "👖");
        addSample("P113", "Hoodie", "Fashion", 4200, 20, "🧥");
        addSample("P114", "Men Shoes", "Fashion", 5500, 22, "👟");
        addSample("P115", "Ladies Handbag", "Fashion", 4800, 15, "👜");
        addSample("P116", "Sunglasses", "Fashion", 2200, 30, "🕶️");
        addSample("P117", "Wrist Watch", "Fashion", 6500, 14, "⌚");
        addSample("P118", "Cap", "Fashion", 900, 35, "🧢");
        addSample("P119", "Jacket", "Fashion", 7500, 12, "🧥");
        addSample("P120", "Wallet", "Fashion", 1500, 28, "👛");

        // GROCERY
        addSample("P121", "Rice 5kg", "Grocery", 1800, 50, "🍚");
        addSample("P122", "Cooking Oil", "Grocery", 750, 45, "🫗");
        addSample("P123", "Sugar 1kg", "Grocery", 160, 60, "🧂");
        addSample("P124", "Tea Pack", "Grocery", 550, 35, "🍵");
        addSample("P125", "Milk Pack", "Grocery", 280, 40, "🥛");
        addSample("P126", "Biscuits", "Grocery", 150, 70, "🍪");
        addSample("P127", "Breakfast Cereal", "Grocery", 650, 20, "🥣");
        addSample("P128", "Chocolate", "Grocery", 250, 55, "🍫");
        addSample("P129", "Juice Pack", "Grocery", 180, 45, "🧃");
        addSample("P130", "Mineral Water", "Grocery", 100, 80, "💧");

        // HOME & KITCHEN
        addSample("P131", "Electric Kettle", "Home & Kitchen", 3500, 15, "🫖");
        addSample("P132", "Blender", "Home & Kitchen", 6500, 12, "🥤");
        addSample("P133", "Microwave Oven", "Home & Kitchen", 28000, 6, "🍲");
        addSample("P134", "Toaster", "Home & Kitchen", 4200, 14, "🍞");
        addSample("P135", "Dinner Set", "Home & Kitchen", 5500, 18, "🍽️");
        addSample("P136", "Water Bottle", "Home & Kitchen", 650, 40, "🧴");
        addSample("P137", "Table Lamp", "Home & Kitchen", 2200, 20, "💡");
        addSample("P138", "Bedsheet", "Home & Kitchen", 3200, 16, "🛏️");
        addSample("P139", "Wall Clock", "Home & Kitchen", 1800, 22, "🕰️");
        addSample("P140", "Vacuum Cleaner", "Home & Kitchen", 18000, 7, "🧹");

        // BEAUTY & PERSONAL CARE
        addSample("P141", "Face Wash", "Beauty", 650, 35, "🧼");
        addSample("P142", "Moisturizer", "Beauty", 1200, 25, "🧴");
        addSample("P143", "Perfume", "Beauty", 2800, 18, "🌸");
        addSample("P144", "Shampoo", "Beauty", 550, 40, "🧴");
        addSample("P145", "Sunscreen", "Beauty", 1500, 20, "☀️");
        addSample("P146", "Lipstick", "Beauty", 950, 30, "💄");
        addSample("P147", "Hair Dryer", "Beauty", 3200, 12, "💨");
        addSample("P148", "Comb Set", "Beauty", 350, 45, "💇");
        addSample("P149", "Body Lotion", "Beauty", 850, 28, "🧴");
        addSample("P150", "Makeup Kit", "Beauty", 4500, 10, "💅");

        // SPORTS & FITNESS
        addSample("P151", "Football", "Sports", 1800, 20, "⚽");
        addSample("P152", "Cricket Bat", "Sports", 4500, 12, "🏏");
        addSample("P153", "Badminton Racket", "Sports", 2500, 15, "🏸");
        addSample("P154", "Gym Dumbbells", "Sports", 3500, 18, "🏋️");
        addSample("P155", "Yoga Mat", "Sports", 1800, 25, "🧘");
        addSample("P156", "Skipping Rope", "Sports", 550, 35, "🪢");
        addSample("P157", "Sports Shoes", "Sports", 4800, 14, "👟");
        addSample("P158", "Basketball", "Sports", 2200, 16, "🏀");
        addSample("P159", "Gym Bag", "Sports", 2800, 20, "🎒");
        addSample("P160", "Water Flask", "Sports", 950, 30, "🚰");

        // STATIONERY
        addSample("P161", "Notebook", "Stationery", 180, 100, "📓");
        addSample("P162", "Ball Pen Pack", "Stationery", 250, 80, "🖊️");
        addSample("P163", "Pencil Box", "Stationery", 450, 40, "✏️");
        addSample("P164", "School Bag", "Stationery", 2800, 18, "🎒");
        addSample("P165", "Calculator", "Stationery", 1500, 20, "🧮");
        addSample("P166", "Color Pencils", "Stationery", 650, 30, "🖍️");
        addSample("P167", "Drawing Book", "Stationery", 350, 35, "📔");
        addSample("P168", "Office File Set", "Stationery", 550, 25, "📁");
        addSample("P169", "Marker Set", "Stationery", 400, 32, "🖍️");
        addSample("P170", "Sticky Notes", "Stationery", 220, 45, "🗒️");

        // BAGS & ACCESSORIES
        addSample("P171", "Travel Backpack", "Bags & Accessories", 3800, 15, "🎒");
        addSample("P172", "Laptop Bag", "Bags & Accessories", 3200, 18, "💼");
        addSample("P173", "Travel Suitcase", "Bags & Accessories", 8500, 8, "🧳");
        addSample("P174", "Card Holder", "Bags & Accessories", 750, 30, "💳");
        addSample("P175", "Keychain", "Bags & Accessories", 250, 50, "🔑");
        addSample("P176", "Travel Pouch", "Bags & Accessories", 950, 25, "👝");
        addSample("P177", "Umbrella", "Bags & Accessories", 1200, 20, "☂️");
        addSample("P178", "Leather Belt", "Bags & Accessories", 1400, 22, "👔");
        addSample("P179", "Shoulder Bag", "Bags & Accessories", 2600, 14, "👜");
        addSample("P180", "Sling Bag", "Bags & Accessories", 2100, 17, "👜");
    }

    // Helper method to insert sample products
    private void addSample(String id, String name, String category,
                           double price, int stock, String emoji) {

        products.insert(new Product(
            id, name, category, price, stock, emoji
        ));
    }

    // Add product
    public boolean addProduct(Product product) {

        if (product == null) {
            return false;
        }

        String id = product.getId();

        if (id == null || id.trim().isEmpty()) {
            return false;
        }

        if (searchProduct(id) != null) {
            return false;
        }

        products.insert(product);
        return true;
    }

    // Search product by ID
    public Product searchProduct(String id) {

        if (id == null || id.trim().isEmpty()) {
            return null;
        }

        return products.search(id.trim());
    }

    // Get all products
    public Product[] getAllProducts() {
        return products.getAllProducts();
    }

    // Delete product
    public boolean deleteProduct(String id) {

        if (id == null || id.trim().isEmpty()) {
            return false;
        }

        return products.delete(id.trim());
    }

    // Get total product count
    public int getTotalProducts() {
        return products.getSize();
    }
}
