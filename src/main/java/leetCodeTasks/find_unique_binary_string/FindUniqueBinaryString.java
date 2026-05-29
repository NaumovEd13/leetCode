package leetCodeTasks.find_unique_binary_string;

import java.util.Arrays;
import java.util.HashSet;

public class FindUniqueBinaryString {
    public static void main(String[] args) {
        System.out.println(getUniquesBinaryStringFromArray(new String[]{"01","10"}));
    }

    private static String getUniquesBinaryStringFromArray(String[] arr) {
        HashSet<String> set = new HashSet<>(Arrays.asList(arr));
        String uniqueString = getFoundedString(arr);
        while (set.contains(uniqueString)) {
            uniqueString = getFoundedString(arr);
        }

        return uniqueString;
    }

    private static String getFoundedString(String[] arr) {
        String firstString = arr[0];
        StringBuilder uniqueString = new StringBuilder(firstString);
        int strLength = firstString.length();
        for (String str : arr) {
            if (uniqueString.toString().equals(str)) {
                int index = (int) (Math.random() * strLength);
                char charAtIndex = str.charAt(index);
                char newChar = charAtIndex == '0' ? '1' : '0';
                uniqueString.setCharAt(index, newChar);
            }
        }

        return uniqueString.toString();
    }
}
