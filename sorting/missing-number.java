class Solution {
    public int missingNumber(int[] nums) {
        // Store the size of the array
        int n = nums.length;
        // Calculate the expected sum of numbers from 0 to n
        int expectedSum = 0;
        for (int i = 0; i <= n; i++) {
            expectedSum = expectedSum + i;
        }
        // Calculate the actual sum of the elements in the array
        int actualSum = 0;
        for (int i = 0; i < n; i++) {
            actualSum = actualSum + nums[i];
        }
        // The difference is the missing number
        int missing = expectedSum - actualSum;
        return missing;
    }
}