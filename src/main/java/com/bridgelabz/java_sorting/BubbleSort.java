/*
 * Orders array values by swapping adjacent elements that are out of order.
 */
package com.bridgelabz.java_sorting;

public class BubbleSort {
    public void bubbleSort(int[] arr){
        // Make passes over the unsorted range and swap neighbors that are out of order.
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public void display(int[] arr){
        // Print the array elements in their current order.
        for(int i=0;i< arr.length;i++){
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        BubbleSort obj = new BubbleSort();

        int[] arr = {6, 3, 8, 4, 2};

        obj.bubbleSort(arr);

        obj.display(arr);
    }
    }
