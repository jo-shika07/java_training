lass Solution {
    public int findGCD(int[] nums) {
        int minVal = nums[0];
        int maxVal = nums[0];

        for (int num : nums) {
            if (num < minVal) {
                minVal = num;
            }
            if (num > maxVal) {
                maxVal = num;
            }
        }

        while (maxVal != 0) {
            int temp = maxVal;
            maxVal = minVal % maxVal;
            minVal = temp;
        }

        return minVal;
    }
}