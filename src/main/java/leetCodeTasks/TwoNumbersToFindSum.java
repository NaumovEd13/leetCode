package leetCodeTasks;

import java.util.Arrays;
import java.util.HashSet;

public class TwoNumbersToFindSum {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 32, 3, 5, 6, 40, 13, 3, 38, 5, 6};
        int[] calculatedNumbers = getNumbersToSumUsingTwoPointersMethod(arr, 72);
        System.out.println(calculatedNumbers);
        int[] calculatedByMapNumbers = getNumbersToSumUsingSet(arr, 72);
        System.out.println(calculatedByMapNumbers);

    }

    private static int[] getNumbersToSumUsingTwoPointersMethod(int[] numbers, int wishedSum) {
        int[] copiedNumbers = numbers.clone();
        Arrays.sort(copiedNumbers);

        int leftPointer = 0;
        int rightPointer = copiedNumbers.length - 1;

        while (leftPointer != rightPointer) {
            int calculatedSum = copiedNumbers[leftPointer] + copiedNumbers[rightPointer];

            if (calculatedSum == wishedSum) {
                return new int[]{copiedNumbers[leftPointer], copiedNumbers[rightPointer]};
            } else if (calculatedSum > wishedSum) {
                rightPointer--;
            } else if (calculatedSum < wishedSum) {
                leftPointer++;
            }
        }

        return null;
    }

    private static int[] getNumbersToSumUsingSet(int[] numbers, int wishedSum) {
        HashSet<Integer> set = new HashSet<>();
        for (int i : numbers) {
            set.add(i);
        }

        for (int i : numbers) {
            int difference = wishedSum - numbers[i];
            if (set.contains(wishedSum - numbers[i])) {
                return new int[]{numbers[i], difference};
            }
        }
        return null;
    }
}
