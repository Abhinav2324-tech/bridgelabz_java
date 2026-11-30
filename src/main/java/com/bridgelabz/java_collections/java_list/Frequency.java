/*
 * Counts the occurrences of values in the supplied input.
 */
package com.bridgelabz.java_collections.java_list;

import java.util.ArrayList;
import java.util.List;

public class Frequency {
    public static void findFrequency(List<Integer> list){
        // Count the number of occurrences for each distinct value.
        List<Integer>checked=new ArrayList<>();

        // Visit each value in the list.
        for(int value:list){
            if(!checked.contains(value)){
                int count=0;
                // Visit each nums in the list.
                for(int nums:list){
                    if(nums==value){
                        count++;
                    }
                }
                System.out.println(value+"->"+count);
                checked.add(value);
            }
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        List<Integer>list=new ArrayList<>(List.of(1, 2, 1, 3, 2, 1));
        findFrequency(list);
    }
}
