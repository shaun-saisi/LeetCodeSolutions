class Solution {
    public void moveZeroes(int[] nums) {
        int insertPos = 0;

        // 1. Move all non-zero elements to the front in their original order
        for (int num : nums) {
            if (num != 0) {
                nums[insertPos++] = num;
            }
        }

        // 2. Fill the remaining positions with zeroes
        while (insertPos < nums.length) {
            nums[insertPos++] = 0;
        }
    }
}
