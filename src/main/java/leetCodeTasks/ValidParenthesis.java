package leetCodeTasks;

import java.util.LinkedList;
import java.util.Set;

public class ValidParenthesis {
    private final static Character SQUARE_PARENTHESIS = '[';
    private final static Character FIGURE_PARENTHESIS = '{';
    private final static Character ROUND_PARENTHESIS = '(';
    private final static Set<Character> OPEN_PARENTHESIS_SET = Set.of(SQUARE_PARENTHESIS, FIGURE_PARENTHESIS, ROUND_PARENTHESIS);

    public static void main(String[] args) {
        System.out.println(areParenthesisCorrect("()[]{}"));
        System.out.println(areParenthesisCorrect("(]"));
        System.out.println(areParenthesisCorrect("([])"));
        System.out.println(areParenthesisCorrect("([)]"));
        System.out.println(areParenthesisCorrect("){"));
    }

    private static boolean areParenthesisCorrect(String str) {
        LinkedList<Character> openParenthesis = new LinkedList<>();

        char[] stringChars = str.toCharArray();
        for (int i = 0; i < stringChars.length; i++) {
            char currentChar = stringChars[i];
            if (OPEN_PARENTHESIS_SET.contains(currentChar)) {
                openParenthesis.add(currentChar);
            } else {
                if (openParenthesis.isEmpty()) {
                    return false;
                }
                char lastOpenCharacter = openParenthesis.removeLast();
                if (!areOpenAndClosedParenthesisMatched(lastOpenCharacter, currentChar)) {
                    return false;
                }
            }
        }
        if (!openParenthesis.isEmpty()) {
            return false;
        } else {
            return true;
        }
    }

    private static boolean areOpenAndClosedParenthesisMatched(char open, char closed) {
        if (SQUARE_PARENTHESIS == open) {
            return ']' == closed;
        } else if (ROUND_PARENTHESIS.equals(open)) {
            return ')' == closed;
        } else if (FIGURE_PARENTHESIS == open) {
            return '}' == closed;
        }
        return false;
    }

}
