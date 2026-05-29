package leetCodeTasks.find_smallest_letter_greater_than_target;

public class BinarySearchingSmallestLetterGreaterThanTarget {
    public static void main(String[] args) {
        System.out.println(findSmallestLetterGreaterThanTarget(new char[]{'c', 'f', 'j'}, 'a'));
        System.out.println(findSmallestLetterGreaterThanTarget(new char[]{'c', 'f', 'j'}, 'c'));
        System.out.println(findSmallestLetterGreaterThanTarget(new char[]{'x', 'x', 'y', 'y'}, 'z'));
    }

    private static char findSmallestLetterGreaterThanTarget(char[] letters, char target) {
        int left = 0, right = letters.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (letters[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return letters[left % letters.length];
    }
}
