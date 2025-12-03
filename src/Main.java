public class Main {
    public static void main(String[] args) {
        MinHeap minHeap = new MinHeap(10);

        System.out.println("Inserindo elementos: 5, 3, 8, 1, 9, 2");
        minHeap.insert(5);
        minHeap.insert(3);
        minHeap.insert(8);
        minHeap.insert(1);
        minHeap.insert(9);
        minHeap.insert(2);

        minHeap.printHeap();
        System.out.println("Mínimo: " + minHeap.getMin());

        System.out.println("\nExtraindo elementos mínimos:");
        while (!minHeap.isEmpty()) {
            int min = minHeap.extractMin();
            System.out.println("Extraído: " + min);
            if (!minHeap.isEmpty()) {
                minHeap.printHeap();
            }
        }
    }
}