package leetCodeTasks;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        System.out.println(getLongestCommonPrefix(new String[]{"dog","racecar","car"}));
    }

    private static String getLongestCommonPrefix(String[] arr) {
        int shortestLength = arr[0].length();

        for (String str : arr) {
            int curStringLength = str.length();
            if (curStringLength < shortestLength) {
                shortestLength = curStringLength;
            }
        }

        int i = 0;
        StringBuilder stringBuilder = new StringBuilder();
        while (i < shortestLength) {
            boolean isSameLetter = true;
            char currentCh = arr[0].charAt(i);
            for (String str : arr) {
                if (currentCh != str.charAt(i)) {
                    isSameLetter = false;
                    break;
                }
            }
            if (isSameLetter) {
                stringBuilder.append(currentCh);
                i++;
            } else {
                break;
            }
        }

        return stringBuilder.toString();
    }
}
