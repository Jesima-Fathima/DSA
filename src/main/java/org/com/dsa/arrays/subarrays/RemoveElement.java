package org.com.dsa.arrays.subarrays;

public class RemoveElement {
    /*public int removeElementFromArray(int[] nums,int val){
        if(nums.length == 0){
            return 0;
        }
        int slow = 0;
        for(int fast=0;fast<nums.length;fast++){
            if(nums[fast] != val){
                slow++;
                nums[slow] = nums[fast];
            }
        }
        return slow+1;
    }*/
   public int removeElementFromArray(int[] nums, int val) {
    int slow = 0;

    String abd = "anajsanjsaj";
    if(abd.indexOf("abds") > 0 ){
        System.err.println("Hai");
    }

    for (int fast = 0; fast < nums.length; fast++) {
        if (nums[fast] != val) {
            nums[slow] = nums[fast];
            slow++;
        }
    }
    return slow;
}
}
