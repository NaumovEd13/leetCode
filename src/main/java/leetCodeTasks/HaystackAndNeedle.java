package leetCodeTasks;

public class HaystackAndNeedle {
    public static void main(String[] args) {
        System.out.println(getFirstOccuranceOfNeedleInHaystack("leetcode", "leeto"));
    }

    private static int getFirstOccuranceOfNeedleInHaystack(String haystack, String needle) {
        return haystack.indexOf(needle);
    }
}
