package leetCodeTasks;

import java.util.ArrayList;
import java.util.List;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = getIndicesToSumUsingTwoPointers(new Integer[]{3,3}, 6);
        System.out.println(arr);

        Integer[] sortedArr = sortArray(new Integer[]{3, 3});
        System.out.println(sortedArr);
    }

    private static int[] getIndicesToSum(int[] arr, int wishedSum) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == wishedSum) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    private static int[] getIndicesToSumUsingTwoPointers(Integer[] arr, int wishedSum) {
        Integer[] sortedArr = sortArray(arr);
        int leftPointer = 0;
        int rightPointer = sortedArr.length - 1;

        while (true) {
            int sum = arr[leftPointer] + arr[rightPointer];
            if (sum == wishedSum) {
                return new int[]{leftPointer, rightPointer};
            } else if (sum > wishedSum) {
                rightPointer--;
            } else {
                leftPointer++;
            }
        }
    }

    private static Integer[] sortArray(Integer[] arr) {
        if (arr.length == 0 || arr.length == 1) {
            return arr;
        }
        int pivotPosition = 0;
        int pivot = arr[pivotPosition];
        Integer[] numbersLessThenPivot = getNumbersLessThenPivot(arr, pivot, pivotPosition);
        Integer[] numbersMoreThenPivot = getNumbersMoreThenPivot(arr, pivot, pivotPosition);

        return concatArrays(pivot, sortArray(numbersLessThenPivot), sortArray(numbersMoreThenPivot));
    }

    private static Integer[] getNumbersLessThenPivot(Integer[] arr, int pivot, int pivotPosition) {
        List<Integer> listLessThenPivot = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (i == pivotPosition) {
                continue;
            }
            if (arr[i] <= pivot) {
                listLessThenPivot.add(arr[i]);
            }
        }
        return listLessThenPivot.toArray(Integer[]::new);
    }

    private static Integer[] getNumbersMoreThenPivot(Integer[] arr, int pivot, int pivotPosition) {
        List<Integer> listMoreThenPivot = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > pivot) {
                listMoreThenPivot.add(arr[i]);
            }
        }
        return listMoreThenPivot.toArray(Integer[]::new);
    }

    private static Integer[] concatArrays(int pivot, Integer[] arrLessThenPivot, Integer[] arrMoreThenPivot) {
        List<Integer> integers = new ArrayList<>();
        for (Integer val : arrLessThenPivot) {
            integers.add(val);
        }
        integers.add(pivot);
        for (Integer val : arrMoreThenPivot) {
            integers.add(val);
        }

        return integers.toArray(Integer[]::new);
    }
}
