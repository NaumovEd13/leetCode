package leetCodeTasks;

public class MinimumSizeSubarraySum {
    public static void main(String[] args) {
        System.out.println(getMinSizeSubarraySum(9, new int[]{8, 2}));
    }

    private static int getMinSizeSubarraySum(int target, int[] nums) {
        int rightIndex = 0;
        int leftIndex = 0;
        int maxReachedSum = 0;
        int arrayOutOfBoundsLength = nums.length + 1;
        int minSizeMaxSumSubarray = arrayOutOfBoundsLength;

        for (int i = 0; i < nums.length; i++) {
            rightIndex = i;
            maxReachedSum += nums[i];

            while (maxReachedSum >= target) {
                int difBetweenLeftAndRightPointers = rightIndex - leftIndex + 1;
                minSizeMaxSumSubarray = Math.min(minSizeMaxSumSubarray, difBetweenLeftAndRightPointers);
                maxReachedSum -= nums[leftIndex];
                leftIndex++;
            }
        }

        return arrayOutOfBoundsLength == minSizeMaxSumSubarray ? 0 : minSizeMaxSumSubarray;
    }
}
