package servicecenter.algorithms;

import servicecenter.model.Service;

public class Sort {

    // Bubble Sort - by Cost (Member 1)
    public static void bubbleSort(Service[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].getCost() > arr[j + 1].getCost()) {
                    Service temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("  ✅ Bubble Sort - Sorted by Cost");
    }

    // Selection Sort - by Date (Member 2)
    public static void selectionSort(Service[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j].getServiceDate().before(arr[min].getServiceDate())) {
                    min = j;
                }
            }
            Service temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        System.out.println("  ✅ Selection Sort - Sorted by Date");
    }

    // Insertion Sort - by Type (Member 3)
    public static void insertionSort(Service[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Service key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getServiceType().compareTo(key.getServiceType()) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        System.out.println("  ✅ Insertion Sort - Sorted by Type");
    }

    // Merge Sort - by ID (Member 4)
    public static void mergeSort(Service[] arr) {
        mergeSortRec(arr, 0, arr.length - 1);
        System.out.println("  ✅ Merge Sort - Sorted by ID");
    }

    static void mergeSortRec(Service[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSortRec(arr, l, m);
            mergeSortRec(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    static void merge(Service[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        Service[] L = new Service[n1];
        Service[] R = new Service[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].getServiceId().compareTo(R[j].getServiceId()) <= 0) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // Quick Sort - by Vehicle Number (Member 5)
    public static void quickSort(Service[] arr) {
        quickSortRec(arr, 0, arr.length - 1);
        System.out.println("  ✅ Quick Sort - Sorted by Vehicle Number");
    }

    static void quickSortRec(Service[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortRec(arr, low, pi - 1);
            quickSortRec(arr, pi + 1, high);
        }
    }

    static int partition(Service[] arr, int low, int high) {
        Service pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].getVehicleNumber().compareTo(pivot.getVehicleNumber()) <= 0) {
                i++;
                Service temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Service temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static void showComplexity() {
        System.out.println("\n  ┌─────────────────────────────────────────────────────┐");
        System.out.println("  │  COMPLEXITY ANALYSIS (Task 4)                      │");
        System.out.println("  ├─────────────────────────────────────────────────────┤");
        System.out.println("  │  Bubble Sort    : O(n²)    Space: O(1)            │");
        System.out.println("  │  Selection Sort : O(n²)    Space: O(1)            │");
        System.out.println("  │  Insertion Sort : O(n²)    Space: O(1)            │");
        System.out.println("  │  Merge Sort     : O(n log n) Space: O(n)          │");
        System.out.println("  │  Quick Sort     : O(n log n) Space: O(log n)      │");
        System.out.println("  │  Linear Search  : O(n)      Space: O(1)           │");
        System.out.println("  │  BST Operations : O(log n)  Space: O(n)           │");
        System.out.println("  │  AVL Operations : O(log n)  Space: O(n)           │");
        System.out.println("  │  Hash Table     : O(1)      Space: O(n)           │");
        System.out.println("  └─────────────────────────────────────────────────────┘");
    }
}