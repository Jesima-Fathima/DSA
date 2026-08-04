package org.com.dsa.strings;

public class Palindrome {
    public boolean isPalindrome(String x){
        boolean isPalindrome = false;
        StringBuilder sb = new StringBuilder(x);
        if(sb.reverse().toString().equals(x)){
            return true;
        }
        return isPalindrome;
    }

    public boolean isPalindromeBruteForce(String s){
        boolean isPalindrome = true;
        StringBuilder sb = new StringBuilder();
        s = s.toLowerCase();
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sb.append(s.charAt(i));
            }
        }
        for(int i=0,j=sb.length()-1;i<sb.length()&&j>=0;i++,j--){
            if(sb.charAt(i) != sb.charAt(j)){
                return false;
            }
        }        
        return isPalindrome;
    }
    
}
