package servicecenter.algorithms;

import servicecenter.model.Vehicle;

public class Sort {

    // ===== Member 1 - Bubble Sort =====
    public static void bubbleSort(Vehicle[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] != null && arr[j + 1] != null) {
                    if (arr[j].getVehicleNumber().compareTo(arr[j + 1].getVehicleNumber()) > 0) {
                        swap(arr, j, j + 1);
                        swapped = true;
                    }
                }
            }
            // If no swapping occurred, array is sorted
            if (!swapped) {
                break;
            }
        }
    }

    // ===== Member 2 - Selection Sort =====
    public static void selectionSort(Vehicle[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] != null && arr[minIdx] != null) {
                    if (arr[j].getVehicleNumber().compareTo(arr[minIdx].getVehicleNumber()) < 0) {
                        minIdx = j;
                    }
                }
            }
            if (minIdx != i) {
                swap(arr, i, minIdx);
            }
        }
    }

    // ===== Member 3 - Insertion Sort =====
    public static void insertionSort(Vehicle[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Vehicle key = arr[i];
            if (key == null) continue;

            int j = i - 1;
            while (j >= 0 && arr[j] != null &&
                    arr[j].getVehicleNumber().compareTo(key.getVehicleNumber()) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // ===== Member 4 - Merge Sort =====
    public static void mergeSort(Vehicle[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        mergeSortRecursive(arr, 0, arr.length - 1);
    }

    private static void mergeSortRecursive(Vehicle[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortRecursive(arr, left, mid);
            mergeSortRecursive(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Vehicle[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Vehicle[] leftArr = new Vehicle[n1];
        Vehicle[] rightArr = new Vehicle[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] == null) {
                i++;
                continue;
            }
            if (rightArr[j] == null) {
                j++;
                continue;
            }
            if (leftArr[i].getVehicleNumber().compareTo(rightArr[j].getVehicleNumber()) <= 0) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // ===== Member 5 - Quick Sort =====
    public static void quickSort(Vehicle[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        quickSortRecursive(arr, 0, arr.length - 1);
    }

    private static void quickSortRecursive(Vehicle[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortRecursive(arr, low, pi - 1);
            quickSortRecursive(arr, pi + 1, high);
        }
    }

    private static int partition(Vehicle[] arr, int low, int high) {
        Vehicle pivot = arr[high];
        if (pivot == null) {
            return low;
        }

        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] != null &&
                    arr[j].getVehicleNumber().compareTo(pivot.getVehicleNumber()) <= 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // ===== Helper Method =====
    private static void swap(Vehicle[] arr, int i, int j) {
        Vehicle temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ===== Performance Testing Methods =====
    public static long getExecutionTime(Runnable sortMethod) {
        long startTime = System.nanoTime();
        sortMethod.run();
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    // Compare all sorting algorithms
    public static void compareSortingAlgorithms(Vehicle[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty. Cannot compare.");
            return;
        }

        System.out.println("=== Sorting Algorithm Comparison ===");
        System.out.println("Array size: " + arr.length);

        // Create copies for each sort
        Vehicle[] arr1 = arr.clone();
        Vehicle[] arr2 = arr.clone();
        Vehicle[] arr3 = arr.clone();
        Vehicle[] arr4 = arr.clone();
        Vehicle[] arr5 = arr.clone();

        // Bubble Sort
        long start = System.nanoTime();
        bubbleSort(arr1);
        long bubbleTime = System.nanoTime() - start;

        // Selection Sort
        start = System.nanoTime();
        selectionSort(arr2);
        long selectionTime = System.nanoTime() - start;

        // Insertion Sort
        start = System.nanoTime();
        insertionSort(arr3);
        long insertionTime = System.nanoTime() - start;

        // Merge Sort
        start = System.nanoTime();
        mergeSort(arr4);
        long mergeTime = System.nanoTime() - start;

        // Quick Sort
        start = System.nanoTime();
        quickSort(arr5);
        long quickTime = System.nanoTime() - start;

        System.out.println("\n=== Results ===");
        System.out.printf("Bubble Sort    : %12d ns\n", bubbleTime);
        System.out.printf("Selection Sort : %12d ns\n", selectionTime);
        System.out.printf("Insertion Sort : %12d ns\n", insertionTime);
        System.out.printf("Merge Sort     : %12d ns\n", mergeTime);
        System.out.printf("Quick Sort     : %12d ns\n", quickTime);

        // Find fastest
        long[] times = {bubbleTime, selectionTime, insertionTime, mergeTime, quickTime};
        String[] names = {"Bubble Sort", "Selection Sort", "Insertion Sort", "Merge Sort", "Quick Sort"};
        long minTime = Long.MAX_VALUE;
        int minIndex = 0;

        for (int i = 0; i < times.length; i++) {
            if (times[i] < minTime) {
                minTime = times[i];
                minIndex = i;
            }
        }
        System.out.println("\nFastest Algorithm: " + names[minIndex] + " (" + minTime + " ns)");
    }
}