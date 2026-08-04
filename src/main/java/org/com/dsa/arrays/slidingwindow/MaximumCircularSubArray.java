package org.com.dsa.arrays.slidingwindow;

public class MaximumCircularSubArray {

    //Kadane's Method
    public int MaximumCircularSubArrayMethodmaxCircularSum(int[] arr) {
        
        int totalSum = arr[0];    
        int currMaxSum = arr[0], currMinSum = arr[0];
        int maxSum = arr[0], minSum = arr[0];
        
        for(int i = 1; i < arr.length; i++) {
          
            // Kadane's to find maximum sum subarray
            currMaxSum = Math.max(currMaxSum + arr[i], arr[i]);
            maxSum = Math.max(maxSum, currMaxSum); 
          
            // Kadane's to find minimum sum subarray
            currMinSum = Math.min(currMinSum + arr[i], arr[i]);
            minSum = Math.min(minSum, currMinSum);
            
            // Sum of all the elements of input array
            totalSum += arr[i];
        }
        
        int circularSum = totalSum - minSum;
        
        // If the minimum subarray is equal to total Sum
        // then we just need to return normalSum
        if(minSum == totalSum)
            return maxSum;
        
        return Math.max(maxSum, circularSum);
    }

    public int maxCircularSumPrefix(int[] arr){
        int n = arr.length;
        int suffixSum = arr[n - 1];

        // maxSuffix array to store the value of 
        // maximum suffix occurred so far.
        int[] maxSuffix = new int[n + 1];
        maxSuffix[n - 1] = arr[n - 1];

        for(int i = n - 2; i >= 0; i--) {
            suffixSum = suffixSum + arr[i];
            maxSuffix[i] = Math.max(maxSuffix[i + 1], suffixSum);
        }

        // circularSum is Maximum sum of circular subarray
        int circularSum = arr[0];

        // normalSum is Maximum sum subarray considering 
        // the array is non-circular
        int normalSum = arr[0];

        int currSum = 0;
        int prefix = 0;

        for(int i = 0; i < n; i++) {
            
            // Kadane's algorithm
            currSum = Math.max(currSum + arr[i], arr[i]);
            normalSum = Math.max(normalSum, currSum);
          
			// Calculating maximum Circular Sum
            prefix = prefix + arr[i];
            circularSum = Math.max(circularSum, prefix + maxSuffix[i + 1]);
        }

        return Math.max(circularSum, normalSum);
    }

    //BruteForce
    public int MaximumCircularSubArrayNaive(int[] nums){
        int maxSum = nums[0];
        for(int i=0;i<nums.length;i++){
            int currentSum = 0;
            for(int j=0;j<nums.length;j++){
                currentSum += nums[(i+j)% nums.length];
                maxSum = Math.max(currentSum, maxSum);
            }
            maxSum = Math.max(maxSum, nums[i]);
        }
        return maxSum;
    }
    
}
