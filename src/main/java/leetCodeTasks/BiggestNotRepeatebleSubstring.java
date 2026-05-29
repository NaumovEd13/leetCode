package leetCodeTasks;

import java.util.HashMap;

public class BiggestNotRepeatebleSubstring {
    public static void main(String[] args) {
        System.out.println(getBiggestNotRepeatableSubstringLength("sddrertsfgdd"));
    }

    private static int getBiggestNotRepeatableSubstringLength(String str) {
        char[] chars = str.toCharArray();
        HashMap<Character, Integer> charsIntegerMap = new HashMap<>();

        int leftPointer = 0;
        int maxLength = 0;

        for (int rightPointer = 0; rightPointer < chars.length; rightPointer++) {
            char currentChar = chars[rightPointer];
            if (charsIntegerMap.containsKey(currentChar)) {
                leftPointer = Math.max(leftPointer, charsIntegerMap.get(currentChar) + 1);
            }
            charsIntegerMap.put(currentChar, rightPointer);
            maxLength = Math.max(maxLength, rightPointer - leftPointer + 1);
        }

        return maxLength;
    }
}
