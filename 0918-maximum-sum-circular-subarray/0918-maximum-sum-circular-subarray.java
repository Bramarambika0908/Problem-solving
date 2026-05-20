class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int totalSum = 0;

        int currentMax = 0;
        int maxSum = nums[0];

        int currentMin = 0;
        int minSum = nums[0];

        for(int num : nums) {

            // Normal Kadane for maximum
            currentMax = Math.max(num,
                                  currentMax + num);

            maxSum = Math.max(maxSum,
                              currentMax);

            // Kadane for minimum
            currentMin = Math.min(num,
                                  currentMin + num);

            minSum = Math.min(minSum,
                              currentMin);

            totalSum += num;
        }

        // all negative case
        if(maxSum < 0)
            return maxSum;

        return Math.max(maxSum,
                        totalSum - minSum);
    }
}