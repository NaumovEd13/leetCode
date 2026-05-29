package leetCodeTasks;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {
    public static void main(String[] args) {
        Integer[] arr = getTopKFrequentElements(new int[]{1, 1, 1, 2, 2, 3}, 2);
        System.out.println(arr);
    }

    private static Integer[] getTopKFrequentElements(int[] arr, int count) {
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int curNum = arr[i];
            if (hashMap.containsKey(curNum)) {
                Integer num = hashMap.get(curNum);
                hashMap.put(curNum, num + 1);
            } else {
                hashMap.put(curNum, 1);
            }
        }

        List<Integer> nums = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : hashMap.entrySet()) {
            if (entry.getValue() >= count) {
                nums.add(entry.getKey());
            }
        }

        return nums.toArray(Integer[]::new);
    }
}
