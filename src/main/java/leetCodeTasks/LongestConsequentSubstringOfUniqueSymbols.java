package leetCodeTasks;

import java.util.HashSet;

public class LongestConsequentSubstringOfUniqueSymbols {
    public static void main(String[] args) {
        System.out.println(getLongestConsequentSubstringOfUniqueSymbols(""));
    }

    private static int getLongestConsequentSubstringOfUniqueSymbols(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        String[] stringArr = s.split("");

        HashSet<String> setOfStrings = new HashSet<>();
        int longestConsequentSubstring = 0;
        for (int i = 0; i < stringArr.length; i++) {
            String currentStr = "";
            int j = i;
            while (j != stringArr.length) {
                currentStr = stringArr[j];
                if (setOfStrings.contains(currentStr)) {
                    break;
                }
                setOfStrings.add(stringArr[j]);
                j++;
            }
            longestConsequentSubstring = Math.max(setOfStrings.size(), longestConsequentSubstring);
            setOfStrings.clear();
        }

        return longestConsequentSubstring;
    }
}
