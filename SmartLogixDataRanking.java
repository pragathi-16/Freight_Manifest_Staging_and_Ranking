import java.util.*;

public class SmartLogixDataRanking {

    public static void sortManifest(int[] manifest) {
        int n = manifest.length;

        // Construct Max-Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(manifest, n, i);
        }

        // Extract items from heap structure step-by-step
        for (int i = n - 1; i > 0; i--) {
            int temp = manifest[0];
            manifest[0] = manifest[i];
            manifest[i] = temp;

            System.out.println("  -> Pulled Max Priority Key [" + temp + "] to Staging Offset Position: " + i);
            heapify(manifest, i, 0);
        }
    }

    private static void heapify(int[] arr, int size, int rootIdx) {
        int largest = rootIdx;
        int leftChild = 2 * rootIdx + 1;
        int rightChild = 2 * rootIdx + 2;

        if (leftChild < size && arr[leftChild] > arr[largest]) {
            largest = leftChild;
        }
        if (rightChild < size && arr[rightChild] > arr[largest]) {
            largest = rightChild;
        }

        if (largest != rootIdx) {
            int swap = arr[rootIdx];
            arr[rootIdx] = arr[largest];
            arr[largest] = swap;

            heapify(arr, size, largest);
        }
    }

    public static void main(String[] args) {
        int[] shipmentPriorities = {14400, 39600, 21600, 50400, 32400, 18000, 46800};
        
        System.out.println("FREIGHT MANIFEST RANKING ENGINE (SmartLogix Post-Dock Sorting)");
        System.out.println("Unsorted Package Urgency IDs:\n" + Arrays.toString(shipmentPriorities));
        System.out.println("\nExecuting Heap Structural Re-arrangements:");

        sortManifest(shipmentPriorities);

        System.out.println("\nFINAL RANKED PACKAGE REGISTRY (Ascending Sequence):");
        System.out.println(Arrays.toString(shipmentPriorities));
        
        System.out.println("\nTime Complexity: O(n log n) Guaranteed | Auxiliary Space: O(1) In-Place");
        System.out.println("Zero auxiliary allocation footprint guarantees smooth performance on handheld warehouse scanners.");
    }
}
