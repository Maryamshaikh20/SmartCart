
package com.smartcart;

public class ProductGraph {

    private Product[] vertices;
    private boolean[][] edges;
    private int vertexCount;

    private static final int MAX_PRODUCTS = 100;

    // Constructor
    public ProductGraph() {

        vertices = new Product[MAX_PRODUCTS];
        edges = new boolean[MAX_PRODUCTS][MAX_PRODUCTS];
        vertexCount = 0;
    }

    // Add product as a graph vertex
    public void addProduct(Product product) {

        if (product == null
                || product.getId() == null
                || product.getId().trim().isEmpty()) {
            return;
        }

        if (findIndex(product.getId()) != -1) {
            return;
        }

        if (vertexCount >= MAX_PRODUCTS) {
            System.out.println("Graph is full.");
            return;
        }

        vertices[vertexCount] = product;
        vertexCount++;
    }

    // Connect two products
    public void addEdge(String firstId, String secondId) {

        int first = findIndex(firstId);
        int second = findIndex(secondId);

        if (first == -1 || second == -1 || first == second) {
            return;
        }

        edges[first][second] = true;
        edges[second][first] = true;
    }

    // Build graph using product categories
    public void buildGraph(Product[] products) {

        vertices = new Product[MAX_PRODUCTS];
        edges = new boolean[MAX_PRODUCTS][MAX_PRODUCTS];
        vertexCount = 0;

        if (products == null) {
            return;
        }

        for (Product product : products) {
            addProduct(product);
        }

        for (int i = 0; i < vertexCount; i++) {

            for (int j = i + 1; j < vertexCount; j++) {

                String category1 = vertices[i].getCategory();
                String category2 = vertices[j].getCategory();

                if (category1 != null
                        && category2 != null
                        && category1.equalsIgnoreCase(category2)) {

                    addEdge(
                            vertices[i].getId(),
                            vertices[j].getId()
                    );
                }
            }
        }
    }

    // Find product index
    private int findIndex(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return -1;
        }

        for (int i = 0; i < vertexCount; i++) {

            if (vertices[i].getId().equalsIgnoreCase(productId.trim())) {
                return i;
            }
        }

        return -1;
    }

    // Get recommendations for a selected product
    public Product[] getRecommendations(String productId) {

        int selectedIndex = findIndex(productId);

        if (selectedIndex == -1) {
            return new Product[0];
        }

        int count = 0;

        for (int i = 0; i < vertexCount; i++) {

            if (edges[selectedIndex][i]) {
                count++;
            }
        }

        Product[] recommendations = new Product[count];

        int index = 0;

        for (int i = 0; i < vertexCount; i++) {

            if (edges[selectedIndex][i]) {
                recommendations[index] = vertices[i];
                index++;
            }
        }

        return recommendations;
    }

    // Check whether two products are connected
    public boolean areConnected(String firstId, String secondId) {

        int first = findIndex(firstId);
        int second = findIndex(secondId);

        if (first == -1 || second == -1) {
            return false;
        }

        return edges[first][second];
    }

    // Get total graph vertices
    public int getVertexCount() {
        return vertexCount;
    }

    // Check whether graph is empty
    public boolean isEmpty() {
        return vertexCount == 0;
    }
}
