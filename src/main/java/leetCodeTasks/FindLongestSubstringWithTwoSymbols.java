package leetCodeTasks;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class FindLongestSubstringWithTwoSymbols {
    public static void main(String[] args) {
        String foundString = findLongestSubstringWithTwoSymbols("sdfeeceasvdedededeoosdof", 2);
        System.out.println(foundString);
    }

    private static String findLongestSubstringWithTwoSymbols(String string, int symbolsCount) {
        char[] chars = string.toCharArray();
        HashMap<Integer, String> mapOfFirstSymbolAndString = new HashMap<>();
        for (int i = 0; i < chars.length - 1; i++) {
            StringBuilder sb = new StringBuilder();
            char currentChar = chars[i];
            HashSet<Character> charsHashSet = new HashSet<>();
            charsHashSet.add(currentChar);
            sb.append(currentChar);
            for (int j = i + 1; j < chars.length; j++) {
                char secondCycleSymbol = chars[j];
                if (charsHashSet.size() < symbolsCount || charsHashSet.contains(secondCycleSymbol)) {
                    charsHashSet.add(secondCycleSymbol);
                    sb.append(secondCycleSymbol);
                } else {
                    mapOfFirstSymbolAndString.put(i, sb.toString());
                    break;
                }
            }
        }

        String longest = "";
        for (Map.Entry<Integer, String> entries : mapOfFirstSymbolAndString.entrySet()) {
            String currentString = entries.getValue();
            if (currentString.length() > longest.length()) {
                longest = currentString;
            }
        }

        return longest;
    }
}