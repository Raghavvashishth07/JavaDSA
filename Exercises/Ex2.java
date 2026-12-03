package Exercises;

/*  

Count vowels and consonants: Given a String, count vowels and consonants.



Reverse a String: Reverse a String without using StringBuilder.reverse().



Palindrome check: Check whether a String reads the same forward and backward.



Character frequency: Count how many times each character occurs in a String.

*/

public class Ex2 {
    public static void main(String[] args) {

        String str = "java";

        // Count vowels and consonants: Given a String, count vowels and consonants.

        int vowels =0;
        int consonants=0;
        for(char ch : str.toCharArray()){
           
            if (ch=='a' || ch =='e' || ch=='i' || ch=='o' || ch == 'u'){
               vowels++;
            }
            else{
                consonants++;
            }
        }

        System.out.println("vowels : " + vowels  + " consonants : "+ consonants);


        // REVERSE A STRING 

        String original = "Brother";
        char[] chars = original.toCharArray();

        int left = 0;
        int right = original.length()-1;

        while(left < right){
            char temp = original.charAt(left);
            chars[left] = original.charAt(right);
            chars[right] = temp;

            left++;
            right--;
        }

        String reversed = new String(chars);

        System.out.println("\n original : "+ original + "  reversed: "+ reversed);

        


    }
}
