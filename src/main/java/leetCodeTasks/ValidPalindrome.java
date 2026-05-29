package leetCodeTasks;

public class ValidPalindrome {
    public static void main(String[] args) {
        System.out.println(isValidPalindrome("A man, a plan, a canal: Panama"));
    }

    private static boolean isValidPalindrome(String str) {
        String lowerCaseString = str.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lowerCaseString.length(); i++) {
            char currentChar = lowerCaseString.charAt(i);
            if (isNotLetter(currentChar)) {
                continue;
            } else {
                sb.append(currentChar);
            }
        }
        String strWithoutNotLetterDigitSymbols = sb.toString();

        int leftPointer = 0;
        int rightPointer = strWithoutNotLetterDigitSymbols.length() - 1;
        while (leftPointer < rightPointer) {
            if (strWithoutNotLetterDigitSymbols.charAt(leftPointer) != strWithoutNotLetterDigitSymbols.charAt(rightPointer)) {
                return false;
            }
            leftPointer++;
            rightPointer--;
        }
        return true;
    }

    private static boolean isNotLetter(Character character) {
        return !Character.isLetterOrDigit(character);
    }
}
