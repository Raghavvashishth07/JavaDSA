package Exercises;

// LEETCODE -> 1480 , 1929

/*  

Exercise 1 – Find the largest element
Write a Java program that:
- Accepts an array.
- Finds the largest element.
- Does not use built-in sorting.
Example:
Input: [3, 8, 2, 17, 6, 4]

Output: 17


Target: O(n) time, O(1) auxiliary space.


Exercise 2 – Reverse an array
Reverse the array without creating another array.

Target: O(n) time, O(1) auxiliary space.

Hint: Think about swapping the first element with the last, the second with the second-last, and so on.

Exercise 3 – Find the second largest distinct element
Example:
Input: [10, 20, 5, 20, 8]

Output: 10


Important: The second largest element must be distinct.

For example:
Input: [5, 5, 5, 5]

Output: No second largest element

single traversal 

int[] arr = {10, 20, 5, 20, 8};

int max = 0;
int secondMax = 0;

boolean hasMax = false;
boolean hasSecondMax = false;

for (int num : arr) {

    if (!hasMax || num > max) {

        if (hasMax) {
            secondMax = max;
            hasSecondMax = true;
        }

        max = num;
        hasMax = true;
    }

    else if (num < max && (!hasSecondMax || num > secondMax)) {

        secondMax = num;
        hasSecondMax = true;
    }
}

if (hasSecondMax) {
    System.out.println("Second largest: " + secondMax);
} else {
    System.out.println("No second largest element");
}


4. A small additional challenge
Before moving to the next LeetCode problems, try this one.
Bonus challenge
Find the second smallest distinct element

Input:
int[] arr = {12, 5, 8, 5, 20, 3};


Expected output:
5


Requirements:
- No sorting.
- One traversal.
- O(n) time.
- O(1) auxiliary space.
- Handle duplicates and negative numbers.


*/

public class Ex1 {


    public static void main(String[] args) {
       
        int[] arr1 = {3, 8, 2, 17, 6, 4};
        int max_ele = Integer.MIN_VALUE;

        for(int num:arr1){
            if (num > max_ele){
                max_ele=num;
            }
        }

        System.out.println("largest number in array is  : "+max_ele);

        // REVERSING THIS ARRAY 

        int left=0;
        int right=arr1.length-1;

        while(left<right){
            int temp = arr1[left];
            arr1[left] = arr1[right];
            arr1[right] = temp;
            
            left++;
            right--;
        }
        
        System.out.println("\n reversed array: ");
        for(int num: arr1){
            System.out.print("\n "+num+" ");
        }

        // SECOND LARGEST DISTINCT ELEMENT

        int[] arr2 = {5,5,5,5};

        int max = Integer.MIN_VALUE;

        for(int num : arr2){
            if(num > max){
                max=num;
            }
        }

        int smax=Integer.MIN_VALUE;

        for(int num : arr2){
            if(num > smax && num<max ){
                smax = num;
            }
        }

        if (smax == Integer.MIN_VALUE){
            System.out.println("\n No second largest distinct element. ");
        }
        else{
            System.out.println("\n second largest element is : "+smax);
        }


        int[] arr3 = {12, 5, 8, 5, 20, 3};

        boolean hasMin = false;
        boolean hasSecondMin = false;

        int min = 0;
        int sec_min = 0;

        for(int num : arr3){

            if( !hasMin ||  num < min){
                if (hasMin){
                     sec_min = min;
                     hasSecondMin = true;
                }
                min = num;
                hasMin = true;
            }

            else if ( num > min  && (!hasSecondMin || num < sec_min)){
                sec_min = num;
                hasSecondMin = true;
            }            

        }

       if (hasSecondMin) {
        System.out.println("Second largest: " + sec_min);
    } else {
        System.out.println("No second smallest element");
}

        
    }

}
