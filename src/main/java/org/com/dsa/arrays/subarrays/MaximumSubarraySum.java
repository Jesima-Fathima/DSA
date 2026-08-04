package org.com.dsa.arrays.subarrays;

import java.util.HashMap;
import java.util.HashSet;

public class MaximumSubarraySum {
    public long maximumSubarraySum(int[] nums, int k) {
        long max = 0;
        for(int i = 0;i<=nums.length-k;i++){
            HashSet<Long> set = new HashSet<>();
            long current = 0;
            for(int j=0;j<k;j++){
                long temp = nums[i+j];
                if(set.contains(temp)){
                    current = 0;
                    break;
                }
                current += temp;
                set.add(temp);
            }
            max = Math.max(current, max);
        }
        return max;
    }

    public long maximumSubarraySumOptimized(int[] nums, int k) {
        HashSet<Integer> set = new HashSet<>();
        long windowSize = 0;
        long maxSum = 0;
        int left = 0;
        for(int right =0;right<nums.length;right++){
            while(set.contains(nums[right])){
                set.remove(nums[left]);
                windowSize -= nums[left];
                left++;
            }
            set.add(nums[right]);
            windowSize+=nums[right];

            if(right -left +1 >k){
                set.remove(nums[left]);
                windowSize -= nums[left];
                left++;
            }
            if(right - left + 1 == k){
                maxSum = Math.max(windowSize,maxSum);
            }
        }
        return maxSum;
    }

    public long maximumSubarraySumOptimizedHashMap(int[] nums, int k){
        long maxSum = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        long windowSize = 0;
        int left =0;
        for(int right = 0;right< nums.length;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            windowSize += nums[right];
            if(right - left + 1 > k){
                map.put(nums[left],map.get(nums[left])-1);
                if(map.get(nums[left]) == 0){
                    map.remove(nums[left]);
                }
                windowSize -= nums[left];
                left++;
            }
            if(right - left + 1 == k && map.size() == k){
                maxSum = Math.max(maxSum,windowSize);
            }
        }
        return maxSum;
    }

    public long maximumSubarraySumFrequencyArray(int[] nums, int k){
        int maxSum = 0;
        int[] freq = new int[1001];
        int left = 0;
        int windowSize = 0;
        int duplicateCount = 0;
        for(int right = 0; right < nums.length; right++){
            if(++freq[nums[right]] == 2){
                duplicateCount++;
            }
            windowSize += nums[right];
            if(right - left +1 > k){
                if(--freq[nums[left]]==1){
                    duplicateCount--;
                }
                windowSize -= nums[left];
                left++;
            }
            if(right - left + 1 == k && duplicateCount == 0){
                maxSum = Math.max(windowSize, maxSum);
            }
        }
        return maxSum;
    }
}
