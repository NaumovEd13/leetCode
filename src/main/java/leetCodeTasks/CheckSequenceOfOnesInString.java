package leetCodeTasks;

public class CheckSequenceOfOnesInString {
    public static void main(String[] args) {
        System.out.println(checkOnesSegmentAtMostOneTime("1001"));
        System.out.println(checkOnesSegmentAtMostOneTime("110"));
        System.out.println(checkOnesSegmentAtMostOneTime("10"));
        System.out.println(checkOnesSegmentAtMostOneTime("00001000"));
    }

    public static boolean checkOnesSegmentAtMostOneTime(String s) {
        int countOfOneSegments = 0;
        boolean isPreviousStrIsOne = false;
        String[] stringArray = s.split("");
        for (String str : stringArray) {
            boolean isCurrentStrIsOne = "1".equals(str);
            if (isCurrentStrIsOne) {
                if (!isPreviousStrIsOne) {
                    countOfOneSegments++;
                }
                isPreviousStrIsOne = true;
            } else {
                isPreviousStrIsOne = false;
            }
        }

        return countOfOneSegments < 2;
    }

}
