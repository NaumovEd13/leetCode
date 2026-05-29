package leetCodeTasks;

import java.util.HashMap;
import java.util.Map;

public class FindSumIndexes {
    public static void main(String[] args) {
        System.out.println(getIndexes(new int[]{1,5,2,7,3,10}, 12));
    }

    private static Map.Entry<Integer, Integer> getIndexes(int[] nums, int wishedNum) {
        Map<Integer, Integer> integerMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int currentNum = nums[i];
            int dif = wishedNum - currentNum;
            if (integerMap.containsKey(dif)) {
                return Map.entry(i, integerMap.get(dif));
            }
            integerMap.put(nums[i], i);
        }

        return null;
    }

}
