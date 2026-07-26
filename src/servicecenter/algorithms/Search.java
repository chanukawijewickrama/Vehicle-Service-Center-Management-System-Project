package servicecenter.algorithms;

import servicecenter.model.Vehicle;

public class Search {

    // Linear Search for Vehicle by vehicle number
    public static int linearSearch(Vehicle[] array, String vehicleNumber) {
        if (array == null) {
            return -1;
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] != null && array[i].getVehicleNumber().equals(vehicleNumber)) {
                return i;  // Found at index i
            }
        }
        return -1;  // Not found
    }

    // Linear Search for String in array
    public static int linearSearch(String[] array, String target) {
        if (array == null) {
            return -1;
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] != null && array[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    // Generic Linear Search
    public static <T> int linearSearch(T[] array, T target) {
        if (array == null) {
            return -1;
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] != null && array[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    // Search with execution time measurement
    public static SearchResult linearSearchWithTime(Vehicle[] array, String vehicleNumber) {
        long startTime = System.nanoTime();
        int index = linearSearch(array, vehicleNumber);
        long endTime = System.nanoTime();

        return new SearchResult(index, endTime - startTime);
    }

    // Helper class for search results with time
    public static class SearchResult {
        private int index;
        private long executionTime;

        public SearchResult(int index, long executionTime) {
            this.index = index;
            this.executionTime = executionTime;
        }

        public int getIndex() { return index; }
        public long getExecutionTime() { return executionTime; }
        public boolean found() { return index != -1; }

        @Override
        public String toString() {
            if (found()) {
                return "Found at index " + index + " (Time: " + executionTime + " ns)";
            } else {
                return "Not found (Time: " + executionTime + " ns)";
            }
        }
    }
}