package org.com.dsa.arrays.prefixsum;

public class PivotIndex {
    //BruteForce Method
    public int pivotIndex(int[] nums) {
        for(int i=0;i<nums.length;i++){
            int left = 0;
            int right=0;
            for(int j=0;j<nums.length;j++){
                if(i>j){
                    left += nums[j];
                }
                else if(i<j){
                    right += nums[j];
                }
            }
            if(left == right){
                return i;
            }
        }
        return -1;
    }

    //Prefix and Suffix Method
    public int pivotIndexPrefix(int[] nums){
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = nums[0];
        suffix[n-1] = nums[n-1];
        for(int i=1,j=n-2;i<n && j>=0;i++,j--){
            prefix[i] = prefix[i-1] + nums[i];
            suffix[j] = suffix[j+1] + nums[j];
        }
        for(int i=0;i<n;i++){
            if(prefix[i] == suffix[i]){
                return i;
            }
        }
        return -1;
    }

    //Running Sum
    public int pivotIndexRunningSum(int[] nums){
        int leftSum = 0;
        int totalSum = 0;
        for(int i: nums){
            totalSum += i;
        }
        for(int i=0;i<nums.length;i++){
            if(leftSum == totalSum - leftSum - nums[i]){
                return i;
            }
            leftSum += nums[i];
        }
        return -1;
    }
}
