import static java.util.Arrays.sort;

public static void main(String[] args) {

    int arraySize = 1000000; // Adjust as needed
    int[] randomArray = RandomArrayGenerator.generateRandomArray(arraySize);
    // Print the first 10 elements for demonstration
    System.out.println("First 10 elements:");
    System.out.println(Arrays.toString(Arrays.copyOfRange(randomArray, 0, 10)));


    // Start measuring execution time
    long startTime = System.nanoTime();


    BubbleSort.bubbleSort(randomArray);
//    SelectionSort.selectionSort(randomArray);
//    MergeSort.mergeSort(randomArray);
//    HeapSort.heapSort(randomArray);
//    sort(randomArray);

    // Stop measuring execution time
    long endTime = System.nanoTime();

    // Calculate the execution time in milliseconds
    long executionTime = (endTime - startTime) / 1000000;

    System.out.println(arraySize + " takes: " + executionTime + "ms");
}