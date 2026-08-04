package org.com.dsa.hashmap;

import java.util.HashMap;


public class RomanToInteger {

    private static final HashMap<Character,Integer> romanToInt = new HashMap<>();
    static {
        romanToInt.put('I',1);
        romanToInt.put('V',5);
        romanToInt.put('X',10);
        romanToInt.put('L',50);
        romanToInt.put('C',100);
        romanToInt.put('D',500);
        romanToInt.put('M',1000);
    }
    public int romanToInt(String s) {
        int result = 0;
        int prev = 0;
        int curr;
        for(int i=s.length()-1;i>=0;i--){
            curr = romanToInt.get(s.charAt(i));
            result += curr < prev ? -curr : curr ;
            prev =  curr;
        }
        return result;
    }
}

