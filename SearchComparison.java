public class SearchComparison {

    // Linear Search
    public static int linearSearch(int[] arr, int key) {
        int comparisonCounter = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisonCounter++;

            if (arr[i] == key) {
                System.out.println("Linear comparisons: " + comparisonCounter);
                return i;
            }
        }

        System.out.println("Linear comparisons: " + comparisonCounter);
        return -1;
    }

    // Binary Search
    public static int binarySearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;
        int comparisonCounter = 0;

        while (low <= high) {
            comparisonCounter++;

            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                System.out.println("Binary comparisons: " + comparisonCounter);
                return mid;
            }

            if (key < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println("Binary comparisons: " + comparisonCounter);
        return -1;
    }

    public static void main(String[] args) {
        int[] unsortedData = {22, 8, 12, 1, 9, 30, 4, 15};
        int[] sortedData = {1, 4, 8, 9, 12, 15, 22, 30};

        System.out.println("--- Lab 1 ---");

        System.out.println("Linear Search:");
        System.out.println("Find 9: Index " + linearSearch(unsortedData, 9));
        System.out.println("Find 3: Index " + linearSearch(unsortedData, 3));

        System.out.println("\nBinary Search:");
        System.out.println("Find 9: Index " + binarySearch(sortedData, 9));
        System.out.println("Find 3: Index " + binarySearch(sortedData, 3));
        System.out.println("Find 30: Index " + binarySearch(sortedData, 30));
    }
}
