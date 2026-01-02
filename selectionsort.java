class SelectionSort {

    // Function to perform selection sort
    static void selectionSort(int[] arr) {
        int n = arr.length;

        // Traverse the array
        for (int i = 0; i < n - 1; i++) {
            int mini = i; // Assume current index holds the minimum value

            // Find the index of the smallest element in the remaining array
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[mini]) {
                    mini = j; // Update mini if smaller element is found
                }
            }

            // Swap the found minimum element with the first element of unsorted part
            int temp = arr[mini];
            arr[mini] = arr[i];
            arr[i] = temp;
        }

        // Print the sorted array
        System.out.println("After selection sort:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Initialize array
        int[] arr = {13, 46, 24, 52, 20, 9};

        // Print array before sorting
        System.out.println("Before selection sort:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Call selection sort
        selectionSort(arr);
    }
}
