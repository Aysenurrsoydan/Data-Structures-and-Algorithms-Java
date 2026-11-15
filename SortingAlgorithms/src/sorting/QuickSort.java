package sorting;

public class QuickSort {

    public static void quickSort(int[] arr, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(arr, low, high);

            quickSort(arr, low, pivotIndex - 1);

            quickSort(arr, pivotIndex + 1, high);
        }
    }


    private static int partition(int[] arr, int low, int high) {

        int pivot = arr[low];

        int s = low;

        for (int i = low + 1; i <= high; i++) {

            if (arr[i] < pivot) {

                s++;

                int temp = arr[s];
                arr[s] = arr[i];
                arr[i] = temp;
            }
        }

        int temp = arr[low];
        arr[low] = arr[s];
        arr[s] = temp;

        return s;
    }
}