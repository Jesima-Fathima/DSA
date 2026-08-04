package org.com.dsa.strings;

import java.util.Arrays;

public class FirstUniqueCharacter {
    public int firstUniqueChar(String s){
        int result = -1;
        for(int i=0;i<s.length();i++){
            boolean found = false;
            for(int j=0;j<s.length();j++){
                if(i != j && s.charAt(i) == s.charAt(j)){
                    found = true;
                    break;
                }
            }
            if(!found){
                return i;
            }
        }
        return result;
    }

    public int firstUniqueCharacterFrequencyArray(String s){
        int result =-1;
        int[] arr = new int[26];
        for(char c : s.toCharArray()){
            arr[c - 'a']++;
        }
        for(int i=0;i<s.length();i++){
            if(arr[s.charAt(i) - 'a'] == 1){
                return i;
            }
        }
        return result;
    }

    public int firstUniqueSingleTraversal(String s){
        int result = -1;
        int[] index = new int[26];
        Arrays.fill(index, result);

        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(index[ch - 'a'] == -1){
                index[ch - 'a'] = i;
            }else if (index[ch -'a'] >= 0){
                index[ch - 'a'] = -2;
            }
        }

        int min = Integer.MAX_VALUE;
        for(int i=0;i<26;i++){
            if(index[i] >=0){
                min = Math.min(min,index[i]);
            }
        }
        if(min == Integer.MAX_VALUE){
            return -1;
        }
        return min;
    }
}
