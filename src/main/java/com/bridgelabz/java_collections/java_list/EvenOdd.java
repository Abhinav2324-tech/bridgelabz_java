/*
 * Separates or checks integers according to whether they are even or odd.
 */
package com.bridgelabz.java_collections.java_list;
import java.util.*;

public class EvenOdd {
    public static void evenOdd(List<Integer>list){
        List<Integer>even=new ArrayList<>();
        List<Integer>odd=new ArrayList<>();

        // Visit each value in the list.
        for(int value:list){
            // Handle the even case when division by two leaves no remainder.
            if(value%2==0){
                even.add(value);
            }
            else{
                odd.add(value);
            }
        }
        System.out.println("Even: "+even);
        System.out.println("Odd: "+odd);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        List<Integer>list=new ArrayList<>(List.of(1,3,62,7,8,9,4,86));
        evenOdd(list);
    }
}
