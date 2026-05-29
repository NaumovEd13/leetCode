package leetCodeTasks;

import java.util.Arrays;
import java.util.Comparator;

public class BiggerSumOfNumbersOfArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, -1, -2, 23, -4, 213, -100, 50, 54};
        System.out.println(getBiggerSumOfConsequentNumbersInArray(arr, 4));
        System.out.println(getBiggerSumOfNumbersInArray(arr, 4));
    }

    public static int getBiggerSumOfConsequentNumbersInArray(int[] arr, int num) {
        int slidingWindowSum = 0;
        int maxSumValue = 0;
        for (int i = 0; i < num; i++) {
            slidingWindowSum += arr[i];
            maxSumValue = slidingWindowSum;
        }
        for (int i = num; i < arr.length; i++) {
            slidingWindowSum += arr[i];
            slidingWindowSum -= arr[i - num];
            maxSumValue = Math.max(maxSumValue, slidingWindowSum);
        }

        return maxSumValue;
    }

    public static int getBiggerSumOfNumbersInArray(int[] arr, int num) {
        Arrays.sort(arr);
        int sum = 0;
        for (int i = arr.length - 1; i > arr.length-num-1; i--) {
            sum += arr[i];
        }
        return sum;
    }
}
