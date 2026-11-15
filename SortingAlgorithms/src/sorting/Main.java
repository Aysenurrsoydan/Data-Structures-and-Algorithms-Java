package sorting;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {23, 78, 45, 8, 32, 56};

        // SELECTION SORT
        SelectionSort.selectionSort(numbers);

        System.out.println("Selection Sort:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }

        System.out.println();


        // INSERTION SORT
        int[] numbers2 = {23, 78, 45, 8, 32, 56};

        InsertionSort.insertionSort(numbers2);

        System.out.println("Insertion Sort:");
        for (int number : numbers2) {
            System.out.print(number + " ");
        }
        
        
        // BUBBLE SORT
        int[] numbers3 = {23, 78, 45, 8, 32, 56};

        BubbleSort.bubbleSort(numbers3);

        System.out.println("Bubble Sort:");
        for (int number : numbers3) {
            System.out.print(number + " ");
        }
        
        // RECURSIVE INSERTION SORT
        int[] numbers4 = {23, 78, 45, 8, 32, 56};

        RecursiveInsertionSort.insertionSort(numbers4, numbers4.length);

        System.out.println("Recursive Insertion Sort:");

        for (int number : numbers4) {
            System.out.print(number + " ");
        }

        System.out.println();
        
        
     // MERGE SORT
        int[] numbers5 = {23, 78, 45, 8, 32, 56};

        MergeSort.mergeSort(numbers5);

        System.out.println("Merge Sort:");

        for (int number : numbers5) {
            System.out.print(number + " ");
        }

        System.out.println();
        
        
        
     // QUICK SORT
        int[] numbers6 = {23, 78, 45, 8, 32, 56};

        QuickSort.quickSort(numbers6, 0, numbers6.length - 1);

        System.out.println("Quick Sort:");

        for (int number : numbers6) {
            System.out.print(number + " ");
        }

        System.out.println();
        
        
        
        
        
        
    }
}