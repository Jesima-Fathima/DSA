package org.com.dsa.arrays.slidingwindow;

public class MaximumSumOfArray {
    
    /*public int maximumSumOfSubArray(int[] arr,int k){
        int windowSize = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            windowSize += arr[i];
            if(i>=k-1){
                maxSum = Math.max(maxSum, windowSize);
                windowSize -= arr[i-(k-1)];
            }
        }
        return maxSum;
    }


    public int maximumSumOfSubArray(int[] nums, int k){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<=nums.length-k;i++){
            int sum =0;
            for(int j=0;j<k;j++){
                sum += nums[i+j];
            }
            max = Math.max(sum, max);
        }
        return max;
    }

    public int maximumSumOfSubArrayKadane(int[] nums){
        int maxSum = nums[0];
        int currentSum = nums[0];
        for(int i=1; i<nums.length;i++){
            currentSum = Math.max(nums[i], currentSum+nums[i]);
            maxSum = Math.max(maxSum,currentSum);
        }
        return maxSum;
    }

    public int maximumSumOfSubArrayVariableSW(int[] nums){
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;
        for(int i : nums){
            currentSum += i;
            if(currentSum > maxSum){
                maxSum = currentSum;
            }
            if(currentSum < 0){
                currentSum = 0;
            }
        }
        return maxSum;
    }*/

    public int maximumSumOfSubArrayBrute(int[] nums,int k){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<=nums.length-k;i++){
            int sum =0;
            for(int j=0;j<k;j++){
                sum += nums[i+j];
            }
            max = Math.max(sum, max);
        }
        return max;
    }

    public int maximumSumOfSubArraySliding(int[] nums,int k){
        int max = Integer.MIN_VALUE;
        int windowSize = 0;
        for(int i=0;i<nums.length;i++){
            windowSize += nums[i];
            if(i>=k-1){
                max = Math.max(max, windowSize);
                windowSize -= nums[i-(k-1)];
            }
        }
        return max;
    }

    public int maximumSumOfSubArrayKadane(int[] nums){
        int maxSum = nums[0];
        int currentSum = nums[0];
        for(int i=1;i<nums.length;i++){
            currentSum = Math.max(nums[i], currentSum+nums[i]);
            maxSum = Math.max(currentSum, maxSum);
        }
        return maxSum;
    }

    public int maximumSumOfSubArrayVariableSWKadaneSecondApproach(int[] nums){
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;
        for(int i : nums){
            currentSum += i;
            if(currentSum > maxSum){
                maxSum = currentSum;
            }
            if(currentSum < 0){
                currentSum = 0;
            }
        }
        return maxSum;
    }

    public int bruteForce(int[] nums){
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                int start = i;
                int currentSum = 0;
                while(start<=j){
                    currentSum += nums[start];
                    start++;
                }
                maxSum = Math.max(currentSum, maxSum);
            }
            maxSum = Math.max(maxSum, nums[i]);
        }
        return maxSum;
    }

    public int variableSlidingWindowOptimizedBruteForce(int [] nums){
        int maxSum = nums[0];
        for(int i =0;i<nums.length;i++){
            int currentSum = 0;
            for(int j =i; j<nums.length;j++){
                currentSum += nums[j];
                maxSum = Math.max(currentSum, maxSum);
            }
        }
        return maxSum;
    }

}
