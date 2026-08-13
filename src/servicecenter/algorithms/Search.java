package servicecenter.algorithms;

import servicecenter.model.Vehicle;
import servicecenter.model.Service;

public class Search {

    public static int linearSearch(Vehicle[] arr, String number) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].number.equals(number)) return i;
        }
        return -1;
    }

    public static int linearSearch(Service[] arr, String number) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getVehicleNumber().equals(number)) return i;
        }
        return -1;
    }
}
// This is test comment for java