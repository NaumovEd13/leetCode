package leetCodeTasks;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        System.out.println(getSizeOfDeduplicatedArray(new int[]{1, 1, 2}));
        System.out.println(getSizeOfDeduplicatedArray(new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}));
    }

    private static int getSizeOfDeduplicatedArray(int[] nums) {
        Set<Integer> integers = new HashSet<>();
        int pseudoNum = 777;
        for (int i = 0; i < nums.length; i++) {
            int currentNum = nums[i];
            if (integers.contains(currentNum)) {
                nums[i] = pseudoNum;
                continue;
            }
            integers.add(currentNum);
        }
        Arrays.sort(nums);

        return integers.size();
    }
}
