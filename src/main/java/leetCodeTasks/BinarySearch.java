package leetCodeTasks;

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        System.out.println(findIndexOfFoundedNumberByBinarySearch(new int[]{4, 1, 3, 7, 2, 8, 10, 6}, 7));
    }

    private static int findIndexOfFoundedNumberByBinarySearch(int[] arr, int expectedNum) {
        arr = getSortedArray(arr);

        int leftPointer = 0;
        int rightPoint = arr.length - 1;
        int middle;

        while (leftPointer <= rightPoint) {
            middle = leftPointer + (rightPoint - leftPointer) / 2;
            if (arr[middle] == expectedNum) {
                return middle;
            } else if (arr[middle] > expectedNum) {
                rightPoint = middle - 1;
            } else {
                leftPointer = middle + 1;
            }
        }

        return -1;
    }

    private static int[] getSortedArray(int[] arr) {
        if (arr.length < 2) {
            return arr;
        }
        int pivot = arr[arr.length / 2];
        return getConcatedArray(getSortedArray(getValuesLessThenPivot(arr, pivot))
                , pivot
                , getSortedArray(getValuesBiggerThenPivot(arr, pivot)));
    }

    private static int[] getValuesLessThenPivot(int[] arr, int pivot) {
        return Arrays.stream(arr)
                .filter(val -> val < pivot)
                .toArray();
    }

    private static int[] getValuesBiggerThenPivot(int[] arr, int pivot) {
        return Arrays.stream(arr)
                .filter(val -> val > pivot)
                .toArray();
    }

    private static int[] getConcatedArray(int[] less, int pivot, int[] bigger) {
        int[] result = new int[less.length + 1 + bigger.length];
        System.arraycopy(less, 0, result, 0, less.length);
        result[less.length] = pivot;
        System.arraycopy(bigger, 0, result, less.length + 1, bigger.length);

        return result;
    }
}
