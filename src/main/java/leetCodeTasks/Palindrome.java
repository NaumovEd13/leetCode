package leetCodeTasks;

public class Palindrome {
    public static void main(String[] args) {
        System.out.println(isPalindrome(121));
        System.out.println(isPalindrome(546));
        System.out.println(isPalindrome(1234));
        System.out.println(isPalindrome(1234554321));
    }

    private static boolean isPalindrome(int x) {
        String s = String.valueOf(x);
        char[] chars = s.toCharArray();
        StringBuilder newString = new StringBuilder();
        for (int i = chars.length - 1; i >= 0; i--) {
            newString.append(chars[i]);
        }
        String palindromeString = newString.toString();
        return s.equals(palindromeString);
    }
}
