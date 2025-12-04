package app;

import java.util.Arrays;

public class ArrayUtils {

    @Author(
            firstName = "Igor",
            lastName = "Poryvai",
            email = "mr.poryvai@gmail.com"
    )
    @MethodInfo(
            name = "bubleSort",
            returnType = "void",
            description = "Sorts an array of integers in-place using bubble sort"
    )
    public static void bubleSort(int[] array){
        if (array == null || array.length < 2) {
            return;
        }
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                }
            }
        }
    }

    @Author(
            firstName = "Igor",
            lastName = "Poryvai"
    )
    @MethodInfo(
            name = " binarySearch",
            returnType = "int",
            description = "Searches for a key among the sorted elements" +
                    " of the array using binary search."
    )
    public static int binarySearch(int[] array, int key){
        int left = 0;
        int right = array.length - 1;
        while (left <= right) {
            int mid = left + (left + right) / 2;
            if (array[mid] == key){
                return mid;
            }
            if (array[mid] < key){
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
