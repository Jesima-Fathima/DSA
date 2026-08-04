package org.com.dsa.stack;

import java.util.Stack;

public class DailyTemperatures{

    public int[] dailyTempNaive(int temp[]){
        int[] ans = new int[temp.length];
        for(int i=0;i<temp.length;i++){
            for(int j=i+1;j<temp.length;j++){
                int count = j-i;
                if(temp[i] < temp[j]){
                    ans[i] = count;
                    break;
                }
            }
        }
        return ans;
    }

    public int[] dailyTemperaturesMonotonic(int[] temp){
        int[] ans = new int[temp.length];
        Stack<Integer> stack = new Stack<>();

        for(int i=0;i<temp.length;i++){
            while(!stack.isEmpty() && temp[stack.peek()] < temp[i]){
                ans[stack.peek()] = i - stack.pop();
            }
            stack.push(i);
        }
        return ans;
    }
}