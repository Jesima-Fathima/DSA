package org.com.dsa.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;


public class FrequencySort {
    public String frequencySort(String s) {
        Map<Character,Integer> freq = new HashMap<>();
//Find the frequency of the elements
        for(char c : s.toCharArray()){
            freq.put(c,freq.getOrDefault(c,0)+1);
        }
//Find the unique characters using keyset
        List<Character> chars = new ArrayList<>(freq.keySet());

//Sort the map based on counting

        for(int i=0;i<chars.size();i++){
            for(int j=i+1;j<chars.size();j++){
                if(freq.get(chars.get(i))<freq.get(chars.get(j))){
                    char temp = chars.get(i);
                    chars.set(i, chars.get(j));
                    chars.set(j,temp);
                }
            }
        }

//Build the String using String Builder
        StringBuilder result = new StringBuilder();
        for(char c : chars){
            int count = freq.get(c);
            for(int i=0;i<count;i++){
                result.append(c);
            }
        }
        return result.toString();
    }

    public String frequencySortUsingPriorityQueue(String s){
        Map<Character,Integer> freq = new HashMap<>();
        for(char c : s.toCharArray()){
            freq.put(c,freq.getOrDefault(c,0)+1);
        }

        PriorityQueue<Character> pq = new PriorityQueue<>((a,b)->freq.get(b)-freq.get(a));

        pq.addAll(freq.keySet());

        StringBuilder result = new StringBuilder();
        while(!pq.isEmpty()){
            char letter = pq.poll();
            int count = freq.get(letter);
            for(int i=0;i<count;i++){
                result.append(letter);
            }
        }
        
        return result.toString();
    }

    @SuppressWarnings("unchecked")
    public String frequencySortUsingBucketSort(String s){
        Map<Character,Integer> freq = new HashMap<>();
        for(char c : s.toCharArray()){
            freq.put(c,freq.getOrDefault(c,0)+1);
        }

        List<Character>[] bucket = new ArrayList[s.length()+1];

        for(char ch : freq.keySet()){
            int count = freq.get(ch);
            if(bucket[count] == null){
                bucket[count] = new ArrayList<>(); 
            }
            bucket[count].add(ch);
        }

        StringBuilder result = new StringBuilder();
        for(int i= bucket.length-1;i>0;i--){
            if(bucket[i] != null){
                for(char ch : bucket[i]){
                    for(int j=0;j<i;j++){
                        result.append(ch);
                    }
                }
            }
        }
        return result.toString();
    }

}
