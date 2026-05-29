package leetCodeTasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Anagrams {
    public static void main(String[] args) {
        String[] arr = {"truqjvrb", "trbuvjqr", "ubqtrrjv", "vsuokmjq", "sujmoqkv", "juoksqvm", "vqkojmus", "qkmsvjou", "qmvjosku", "ujmkovqs", "qvjumkso", "kb", "kb", "vmuu", "muvu", "mvuu", "mvuu", "umuv", "muvu", "uuvm", "umuv", "vumu", "uumv", "ldpyqa", "aylqpd", "ypaqdl", "plydqa", "xhm", "yrsqlm", "mqsyrl", "yrqlsm", "wwqmyph", "qymhwwp", "wpwhqym", "wmqyphw", "wyqmpwh", "ypwhmwq", "wyqwphm", "afypmtiwh"};
        String[] arr2 = {"a", "b", "c", "d", "e"};
        System.out.println(selectWithoutAnagramsArray(arr));
        System.out.println(selectWithoutAnagramsArray(arr2));
    }

    private static List<String> selectWithoutAnagramsArray(String[] words) {
        if (words == null || words.length == 0) {
            return new ArrayList<>();
        }
        List<String> strings = new ArrayList<>(Arrays.asList(words));
        List<String> resultStringLust = new ArrayList<>();
        char[] currentWordCharSet = null;
        char[] previousWordCharSet = null;

        for (int i = 0; i < strings.size(); i++) {
            String currentString = strings.get(i);
            if (currentString == null || currentString.isEmpty()) {
                continue;
            }
            currentWordCharSet = currentString.toCharArray();
            if (previousWordCharSet == null || !areCharsSetEqual(currentWordCharSet, previousWordCharSet)) {
                resultStringLust.add(currentString);
            }
            previousWordCharSet = currentWordCharSet;
        }

        return resultStringLust;
    }

    private static boolean areCharsSetEqual(char[] currentWordCharSet, char[] previousWordCharSet) {
        List<Character> currentWordCharsList = quickSortingForArrays(convertCharArrayToCharactersList(currentWordCharSet));
        List<Character> previousWordCharsList = quickSortingForArrays(convertCharArrayToCharactersList(previousWordCharSet));

        return currentWordCharsList.equals(previousWordCharsList);
    }

    private static List<Character> convertCharArrayToCharactersList(char[] charArr) {
        if (charArr == null || charArr.length == 0) {
            return new ArrayList<>();
        } else {
            List<Character> characters = new ArrayList<>();
            for (char c : charArr) {
                characters.add(c);
            }
            return characters;
        }
    }

    private static List<Character> quickSortingForArrays(List<Character> characters) {
        if (characters.size() < 2) {
            return characters;
        } else {
            Character pivot = characters.get(0);
            return getCombinedChars(quickSortingForArrays(getLessValueChars(characters, pivot)),
                    quickSortingForArrays(getBiggerValueChars(characters, pivot)), pivot);
        }
    }

    private static List<Character> getLessValueChars(List<Character> chars, Character pivot) {
        List<Character> characters = new ArrayList<>();
        for (int i = 0; i < chars.size(); i++) {
            char currentChar = chars.get(i);
            if (currentChar < pivot) {
                characters.add(currentChar);
            }
        }

        return characters;
    }

    private static List<Character> getBiggerValueChars(List<Character> chars, Character pivot) {
        List<Character> characters = new ArrayList<>();
        for (int i = 0; i < chars.size(); i++) {
            char currentChar = chars.get(i);
            if (currentChar > pivot) {
                characters.add(currentChar);
            }
        }

        return characters;
    }

    private static List<Character> getCombinedChars(List<Character> lessChars, List<Character> biggerChars, Character pivot) {
        List<Character> combinedChars = new ArrayList<>();
        combinedChars.addAll(lessChars);
        combinedChars.add(pivot);
        combinedChars.addAll(biggerChars);

        return combinedChars;
    }
}
