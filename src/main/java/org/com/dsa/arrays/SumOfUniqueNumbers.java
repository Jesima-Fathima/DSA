package org.com.dsa.arrays;

import java.util.HashMap;

public class SumOfUniqueNumbers {
    public int sumOfUniqueNaive(int[] nums){
        int result = 0;
        for(int i = 0; i<nums.length;i++){
            int count = 0;
            for(int j=0;j<nums.length;j++){
                if(nums[i] == nums[j]){
                    count++;
                }
            }
            if(count == 1){
                result += nums[i];
            }
        }
        return result;
    }

    public int sumOfUniqueHashMap(int[] nums){
        int result = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int n : nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int n : nums){
            if(map.get(n) == 1){
                result += n;
            }
        }
        return result;
    }

    public int sumOfUniqueIntuitive(int[] nums){
        int result = 0;
        int[] arr = new int[101];
        for(int i=0;i<nums.length;i++){
            arr[nums[i]]++;
        }
        for(int i=0;i<101;i++){
            if(arr[i] == 1){
                result += i;
            }
        }
        return result;
    }
}
