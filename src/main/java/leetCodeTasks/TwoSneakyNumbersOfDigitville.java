package leetCodeTasks;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class TwoSneakyNumbersOfDigitville {
    public static void main(String[] args) {
        int[] arr = getTwoSneakyNumbersOfDigitville(new int[]{7, 1, 5, 4, 3, 4, 6, 0, 9, 5, 8, 2});
        System.out.println(arr);
    }

    private static int[] getTwoSneakyNumbersOfDigitville(int[] arr) {
        HashSet<Integer> integers = new HashSet<>();
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int current = arr[i];
            if (integers.contains(current)) {
                list.add(current);
            } else {
                integers.add(current);
            }
        }

        return list.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }


}
