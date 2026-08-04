package org.com.dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Objects;

public class ValidParantheses {

    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character,Character> paranthesisMap = Map.of('}','{',')','(',']','[');
        for(Character ch : s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                Character popped = stack.pop() ;
                if(!Objects.equals(popped, paranthesisMap.get(ch))){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
