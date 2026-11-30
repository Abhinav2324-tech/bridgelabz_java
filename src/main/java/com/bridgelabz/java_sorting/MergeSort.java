/*
 * Divides an array into smaller ranges and merges them back in sorted order.
 */
package com.bridgelabz.java_sorting;

public class MergeSort {
    public void mergeSort(int[] arr, int low, int high) {
        // Split the range into halves and merge them back after sorting each half.
        if (low < high) {
            int mid = low + (high - low) / 2;
            mergeSort(arr, low, mid);
            mergeSort(arr, mid + 1, high);
            merge(arr, low, mid, high);
        }
    }

    public void merge(int[] arr, int low, int mid, int high) {
        // Compare the leading values of the two sorted halves and copy the smaller one next.
        int n1 = mid - low + 1;
        int n2 = high - mid;

        int[] left = new int[n1];
        int[] right = new int[n2];

        for (int i = 0; i < n1; i++) {
            left[i] = arr[low + i];
        }
        for (int j = 0; j < n2; j++) {
            right[j] = arr[mid + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = low;
        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            arr[k] = left[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = right[j];
            j++;
            k++;
        }

    }
    public void display(int[] arr){
        // Print the array elements in their current order.
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        MergeSort mergeSort=new MergeSort();
        int[] arr={4,8,3,1,0,6};
        mergeSort.mergeSort(arr,0,arr.length-1);
        mergeSort.display(arr);
    }
}

