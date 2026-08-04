package org.com.dsa.arrays.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ProfitDevelopment {

    static class Country {
        int index;      // original country number
        int[] ratings;  // sorted ratings
    }

    public void profitDevelopment(int N, int S, int M, int[] A){
        int countries = N / S;

        List<Country> list = new ArrayList<>();
        int count = 0;

        for(int i=0;i<countries;i++){
            int[] temp = new int[S];
            for(int j=0;j<S;j++){
                temp[j] = A[count++];
            }

            Arrays.sort(temp);

            Country c = new Country();
            c.index = i+1;
            c.ratings = temp;

            list.add(c);
        }

        Collections.sort(list,(c1,c2) -> {
            for(int i =0;i<S;i++){
                if(c1.ratings[i] != c2.ratings[i]){
                    return c1.ratings[i] - c2.ratings[i];
                }
            }
            return 0;
        });

        int month = 0;
        for(Country c : list){
            for(int val : c.ratings){
                if(M == ++month){
                    System.out.println("Country " + c.index+ "Rating "+val);
                }
            }
        }

    }





    
    
    
    
    
    
    
    /*public void sort(){
        int N = 12;
        int S = 4;
        int M = 7;

        int[] A = {8,3,6,2, 5,9,1,7, 4,6,2,10};

        int countries = N / S;
        List<Country> list = new ArrayList<>();

        // Step 1 & 2: Split and sort each country
        int pos = 0;

        for (int i = 0; i < countries; i++) {

            int[] temp = new int[S];

            for (int j = 0; j < S; j++) {
                temp[j] = A[pos++];
            }

            Arrays.sort(temp);

            Country c = new Country();
            c.index = i + 1; // 1-based
            c.ratings = temp;

            list.add(c);
        }

        // Step 3: Sort countries lexicographically
        Collections.sort(list, (c1, c2) -> {

            for (int i = 0; i < S; i++) {
                if (c1.ratings[i] != c2.ratings[i]) {
                    return c1.ratings[i] - c2.ratings[i];
                }
            }
            return 0;
        });

        // Step 4 & 5: Traverse and find M-th
        int count = 0;

        for (Country c : list) {

            for (int val : c.ratings) {

                count++;

                if (count == M) {
                    System.out.println(c.index + " " + val);
                    return;
                }
            }
        }
    }*/
}
