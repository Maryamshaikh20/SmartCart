
package com.smartcart;

public class CategoryManager {

    private String[] categories;
    private int size;

    public CategoryManager() {

        categories = new String[10];
        size = 0;

        loadDefaultCategories();
    }

    // Load default categories
    private void loadDefaultCategories() {

        addCategory("Electronics");
        addCategory("Fashion");
        addCategory("Grocery");
        addCategory("Home & Kitchen");
        addCategory("Beauty");
        addCategory("Sports");
        addCategory("Stationery");
        addCategory("Bags & Accessories");
    }

    // Expand array when full
    private void expandCapacity() {

        String[] newCategories =
                new String[categories.length * 2];

        for (int i = 0; i < size; i++) {
            newCategories[i] = categories[i];
        }

        categories = newCategories;
    }

    // Add a new category
    public boolean addCategory(String category) {

        if (category == null || category.isBlank()) {
            return false;
        }

        category = category.trim();

        if (containsCategory(category)) {
            return false;
        }

        if (size >= categories.length) {
            expandCapacity();
        }

        categories[size] = category;
        size++;

        return true;
    }

    // Check whether category exists
    public boolean containsCategory(String category) {

        if (category == null || category.isBlank()) {
            return false;
        }

        for (int i = 0; i < size; i++) {

            if (categories[i].equalsIgnoreCase(category.trim())) {
                return true;
            }
        }

        return false;
    }

    // Remove a category
    public boolean removeCategory(String category) {

        if (category == null || category.isBlank()) {
            return false;
        }

        for (int i = 0; i < size; i++) {

            if (categories[i].equalsIgnoreCase(category.trim())) {

                for (int j = i; j < size - 1; j++) {
                    categories[j] = categories[j + 1];
                }

                categories[size - 1] = null;
                size--;

                return true;
            }
        }

        return false;
    }

    // Get all categories
    public String[] getAllCategories() {

        String[] result = new String[size];

        for (int i = 0; i < size; i++) {
            result[i] = categories[i];
        }

        return result;
    }

    // Get category count
    public int getCategoryCount() {
        return size;
    }

    // Check whether no categories exist
    public boolean isEmpty() {
        return size == 0;
    }

    // Get category by index
    public String getCategory(int index) {

        if (index < 0 || index >= size) {
            return null;
        }

        return categories[index];
    }

    // Clear all categories
    public void clearCategories() {

        for (int i = 0; i < size; i++) {
            categories[i] = null;
        }

        size = 0;
    }
}
