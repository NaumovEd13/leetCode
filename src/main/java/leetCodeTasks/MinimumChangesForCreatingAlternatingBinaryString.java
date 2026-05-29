package leetCodeTasks;

public class MinimumChangesForCreatingAlternatingBinaryString {
    public static void main(String[] args) {
        System.out.println(getMinChangesToFindAlternatingBinaryString("10010100"));
    }

    private static int getMinChangesToFindAlternatingBinaryString(String binaryString) {
        char[] chars = binaryString.toCharArray();
        char initialChar = chars[0];

        int maxAlterationsWithoutFirstCharFlipping = getMaxCountOfAlteration(chars, initialChar, 0);

        char flippedChar = initialChar == '0' ? '1' : '0';
        int maxAlterationsWithFirstCharFlipping = getMaxCountOfAlteration(chars, flippedChar, 1);

        return Integer.min(maxAlterationsWithFirstCharFlipping, maxAlterationsWithoutFirstCharFlipping);
    }

    private static int getMaxCountOfAlteration(char[] charArray, char initialChar, int initialNumberOfAlterations) {
        for (int i = 1; i < charArray.length; i++) {
            char currentChar = charArray[i];
            if (initialChar == currentChar) {
                initialNumberOfAlterations++;
                if (currentChar == '0') {
                    currentChar = '1';
                } else {
                    currentChar = '0';
                }
            }
            initialChar = currentChar;
        }

        return initialNumberOfAlterations;
    }
}
