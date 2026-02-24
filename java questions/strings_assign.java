import java.util.*;

public class strings_assign {

    public static int countvowels(String str) {
        int count = 0;
        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public static boolean IsAnagrams(String str1, String str2) {
        for(int i=0; i<str1.length(); i++) {
            char ch1 = FindChar(str2,  str1.charAt(i));
            if(str1.charAt(i) != ch1) {
                return false;
            }
        }
        return true;
    }

    public static char FindChar(String str2, char ch) {
        for(int i=0; i<str2.length(); i++) {
            if(str2.charAt(i) == ch) {
                return ch;
            }
        }
        return '1';
    }

    public static void main(String args[]) {
        
        /*Q1- Count how many times lowercase vowels occurred in a string entered by the user  */

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a lowercase word : ");
        // String word = sc.next();
        // System.out.println("The number of vowels in the word is : " + countvowels(word));




        /*Q2- what will be the output of the following code ?
              String str = "monukumar";
              String str1 =  "sonukumar";
              String str2 = "monukumar";
              System.out.println(str.equals(str1) + " " + str.equals(str2)); */
        
        // String str = "monukumar";
        // String str1 =  "sonukumar";
        // String str2 = "monukumar";
        // System.out.println(str.equals(str1) + " " + str.equals(str2)); 




        /*Q3- what will be the output of the following code ?
              String str = "ApnaCollege".replace("l","");
              System.out.println(str); */

        // String str = "ApnaCollege".replace("l","");
        // System.out.println(str);




        /*Q4- Determine if the two strings are Anagrams of each other.
        Anagrams- if two strings contain the same characters but in a different order, they can be said to be anagrams.
        
        consider 'race' and 'care'. In this case race's characters can be formed into 'care', or care's characters can be
        formed into 'race' */
        String str1 = "listen";
        String str2 = "slentz";
        System.out.println(IsAnagrams(str1, str2)); 




        /*Q5- Search and Read about 
            (a)- intern() method in String
            (b)- stringBuffer */     



    }
}