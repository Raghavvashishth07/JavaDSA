import java.util.ArrayList;

public class Day1 {
   

    public static void main(String[] args) {
        
    
    // int[] arr = {1,2,3,4,5};
    // int n = arr.length; 

    // reverse traversal
    // for(int i=n-1;i>=0;i--){
    //       System.out.println(arr[i]);
    // }

    // finding maximum

    // int max = arr[0];
    // for(int i=0;i<n;i++){
    //     if (arr[i]>max){
    //         max=arr[i];
    //     }
    // }

    // System.out.println("max-> "+max);

    // Finding minimum

    // int min = arr[0];

    // for (int i = 1; i < arr.length; i++) {
    //     if (arr[i] < min) {
    //         min = arr[i];
    //     }
    // }

    // System.out.println(min); 

    // FINDING AVERAGE AND SUM

    // int sum = 0;

    // for (int num : arr) {
    //     sum += num;
    // }

    // double average = (double) sum / arr.length;

    // System.out.println(sum);
    // System.out.println(average);

    // Important: When calculating an average, cast to double to avoid integer division.

    // ARRAY MANIPULATION -> INSERTION AND DELETION

        int[] arr = new int[6];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        int size = 5;
        int index = 2;
        int value = 99;

        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }

        arr[index] = value;
        size++;

        // Now the logical array is:
        // 10 20 99 30 40 50


        // Time complexity: O(n) in the worst case.

        // Deleting an element
        // Suppose we delete the element at index 2.

        // int[] arr = {10, 20, 30, 40, 50};
        // int size = arr.length;
        // int index = 2;

        // for (int i = index; i < size - 1; i++) {
        //     arr[i] = arr[i + 1];
        // }

        // size--;


        // The logical contents become:
        // 10 20 40 50


        // The original array still has 5 slots. We track the logical size separately; the last slot is no longer part of the logical array.

        // This will also help you understand how ArrayList works internally later.


        







}
         
}

