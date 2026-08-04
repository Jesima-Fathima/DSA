package org.com.dsa.arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TopKFrequentWords {
    // TC: O(n log n) where n is the number of unique words (sorting operation)
    // SC: O(n) for storing word frequencies and sorted map
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> wordMap = new HashMap<>();
        for(String word : words){
            wordMap.put(word,wordMap.getOrDefault(word,0)+1);
        }
        Map<String, Integer> sortedMap =
        wordMap.entrySet()
       .stream()
       .sorted(Map.Entry.<String,Integer>comparingByValue(Comparator.reverseOrder()).thenComparing(Map.Entry.comparingByKey()))
       .collect(Collectors.toMap(
           Map.Entry::getKey,
           Map.Entry::getValue,
           (e1, e2) -> e1,
           LinkedHashMap::new
       ));

    return sortedMap.keySet().stream().limit(k).collect(Collectors.toList());
    }

    public List<String> topKFrequentBruteForce(String[] words, int k) {
        Map<String,Integer> wordMap = new HashMap<>();
        for(String word : words){
            wordMap.put(word,wordMap.getOrDefault(word, 0)+1);
        }

        List<String> resultList = new ArrayList<>(wordMap.keySet());
        for(int i=0;i<resultList.size();i++){
            for(int j=i+1;j<resultList.size();j++){
                if(wordMap.get(resultList.get(i)) < wordMap.get(resultList.get(j))){
                    String temp = resultList.get(i);
                    resultList.set(i, resultList.get(j));
                    resultList.set(j, temp);
                }
            }
        }
        return resultList.subList(0,k);
    }

    public List<String> topKFrequentWordComparableAndComparator(String[] words,int k){
        Map<String,Integer> wordMap = new HashMap<>();
        for(String word : words){
            wordMap.put(word,wordMap.getOrDefault(word,0)+1);
        }
        List<String> resultList = new ArrayList<>(wordMap.keySet());
        Collections.sort(resultList , (a,b) -> {
            int freq = wordMap.get(b) - wordMap.get(a);
            if(freq != 0){
                return freq;
            }
            return a.compareTo(b);
        });
        return resultList.subList(0,k);
    }
}
