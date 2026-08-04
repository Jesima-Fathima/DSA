package org.com.dsa.arrays.sorting;

public class SetMismatch {
    public int[] findErrorNums(int[] nums) {

        int[] result = new int[2];

        // Find duplicate
        for (int i = 0; i < nums.length; i++) {

            int index = Math.abs(nums[i]) - 1;

            if (nums[index] < 0) {
                result[0] = Math.abs(nums[i]); // duplicate
            } else {
                nums[index] = -nums[index];
            }
        }

        // Find missing
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] > 0) {
                result[1] = i + 1; // missing
                break;
            }
        }

        return result;
    }
}
