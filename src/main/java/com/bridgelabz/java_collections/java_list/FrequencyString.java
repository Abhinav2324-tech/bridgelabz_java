/*
 * Counts repeated strings in a list.
 */
package com.bridgelabz.java_collections.java_list;

import java.util.*;

public class FrequencyString {
    public static Map<String,Integer> findFrequency(List<String> list){
        // Count the number of occurrences for each distinct value.
        Map<String,Integer>map=new LinkedHashMap<>();

        // Visit each value in the list.
        for(String value:list){
            if(map.containsKey(value)){
                map.put(value,map.get(value)+1);
            }
            else {
                map.put(value,1);
            }
        }
        return map;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        List<String>list=new ArrayList<>(List.of("apple", "banana", "apple", "orange"));
        System.out.println(findFrequency(list));
    }
}
