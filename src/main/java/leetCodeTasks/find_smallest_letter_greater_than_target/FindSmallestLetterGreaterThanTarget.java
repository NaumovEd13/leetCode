package leetCodeTasks.find_smallest_letter_greater_than_target;

import java.util.Arrays;
import java.util.HashSet;

public class FindSmallestLetterGreaterThanTarget {
    public static void main(String[] args) {
        System.out.println(findSmallestCharGreaterThanTarget(new char[]{'c', 'f', 'j'}, 'a'));
        System.out.println(findSmallestCharGreaterThanTarget(new char[]{'c', 'f', 'j'}, 'c'));
        System.out.println(findSmallestCharGreaterThanTarget(new char[]{'x','x','y','y'}, 'z'));
    }

    private static char findSmallestCharGreaterThanTarget(char[] chars, char targetChar) {
        HashSet<Character> charSet = new HashSet<>();

        for (char ch : chars) {
            charSet.add(ch);
        }
        charSet.add(targetChar);

        Character[] newCharArr = charSet.toArray(Character[]::new);
        Arrays.sort(newCharArr);
        for (int i = 0; i < newCharArr.length; i++) {
            if (targetChar == newCharArr[i] && i != newCharArr.length - 1) {
                return newCharArr[i + 1];
            }
        }

        return chars[0];
    }
}
