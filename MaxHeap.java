
package com.smartcart;

public class MaxHeap {

    private static class HeapNode {

        Product product;
        int popularity;

        HeapNode(Product product, int popularity) {
            this.product = product;
            this.popularity = popularity;
        }
    }

    private HeapNode[] heap;
    private int size;
    private static final int CAPACITY = 100;

    public MaxHeap() {

        heap = new HeapNode[CAPACITY];
        size = 0;
    }

    // Add product with popularity score
    public void addProduct(Product product, int popularity) {

        if (product == null || popularity < 0) {
            return;
        }

        if (size >= CAPACITY) {
            System.out.println("Popular products heap is full.");
            return;
        }

        HeapNode newNode = new HeapNode(product, popularity);

        heap[size] = newNode;

        int current = size;
        size++;

        // Move node upward
        while (current > 0) {

            int parent = (current - 1) / 2;

            if (heap[current].popularity >
                heap[parent].popularity) {

                swap(current, parent);

                current = parent;

            } else {
                break;
            }
        }
    }

    // Get most popular product
    public Product getMostPopular() {

        if (size == 0) {
            return null;
        }

        return heap[0].product;
    }

    // Remove most popular product
    public Product removeMostPopular() {

        if (size == 0) {
            return null;
        }

        Product mostPopular = heap[0].product;

        heap[0] = heap[size - 1];

        heap[size - 1] = null;

        size--;

        heapifyDown(0);

        return mostPopular;
    }

    // Restore Max Heap property
    private void heapifyDown(int index) {

        while (true) {

            int largest = index;

            int left = (2 * index) + 1;
            int right = (2 * index) + 2;

            if (left < size &&
                heap[left].popularity >
                heap[largest].popularity) {

                largest = left;
            }

            if (right < size &&
                heap[right].popularity >
                heap[largest].popularity) {

                largest = right;
            }

            if (largest != index) {

                swap(index, largest);

                index = largest;

            } else {
                break;
            }
        }
    }

    // Swap two heap nodes
    private void swap(int first, int second) {

        HeapNode temp = heap[first];

        heap[first] = heap[second];

        heap[second] = temp;
    }

    // Search product popularity
    public int getPopularity(String productId) {

        for (int i = 0; i < size; i++) {

            if (heap[i].product.getId()
                .equalsIgnoreCase(productId)) {

                return heap[i].popularity;
            }
        }

        return -1;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Display products in popularity order
    public Product[] getPopularProducts() {

        Product[] result = new Product[size];

        MaxHeap temp = new MaxHeap();

        for (int i = 0; i < size; i++) {

            temp.addProduct(
                heap[i].product,
                heap[i].popularity
            );
        }

        int index = 0;

        while (!temp.isEmpty()) {

            result[index] = temp.removeMostPopular();

            index++;
        }

        return result;
    }
}
