import java.util.*;

public class Strings {

    public static void PrintLetters(String str) {  //To print all elements in a string
        for(int i=0; i<str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }

    public static boolean IsPalindrome(String str) {   // check if a string is palindrome
        for(int i=0; i<str.length()/2; i++) {
            int n = str.length();
            if(str.charAt(i) != str.charAt(n-i-1)) {
                return false;
            }
        }
        return true;
    }

    public static float GetShortestPath(String str) { // To get shortest path
        int x = 0, y = 0;
        for(int i=0; i<str.length(); i++) {
            char dir = str.charAt(i);
            if(dir == 'N') {
                y++;
            }
            else if(dir == 'S') {
                y--;
            }
            else if(dir  == 'E') {
                x++;
            } else {
                x--;
            } 
        }
        int X2 = x*x, Y2 = y*y;
        return (float)Math.sqrt(X2 + Y2);
    }

    public static String SubString(String str, int si, int ei) {   //To get substring
        String substr = "";
        for(int i=si; i<ei; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }

    public static String getLargest(String fruits[]) {   //To get the largest string (in lexicographic order)
        String largest = fruits[0];
        for(int i=1; i<fruits.length; i++) {
            if( largest.compareTo(fruits[i]) < 0 ) {     //for comparing two strings we use the function ( .compareTo )
                largest = fruits[i];
            }
        }
        return largest;
    }

    public static String ToUpperCase(String str) {   //To convert each first  letter of a word to uppercase
        StringBuilder sb = new StringBuilder("");

        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for(int i=1; i<str.length(); i++) {
            if( str.charAt(i) == ' ' && i < str.length()-1 ) {
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));   // use this function ( Character.toUpperCase() ) to make letter to uppercase
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();     //to convert StringBuilder to String
    }

    public static String Compression1(String str) {   //with using String concept due to this it will take more time to execute
        String newstr = "";

        for(int i=0; i<str.length(); i++) {
            Integer count = 1;
            while(i < str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
                count++;
                i++;
            }
            newstr += str.charAt(i);
            if(count > 1) {
                newstr += count.toString();   //convert obj(count) of class(Integer) into String
            }
        }
        return newstr;
    }

    public static String Compression2(String str) {   //using StringBuilder concept to execute faster
        StringBuilder sb = new StringBuilder("");

        for(int i=0; i<str.length(); i++) {
            int count = 1;
            while(i < str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if(count > 1) {
                sb.append(count);  
            }
        }
        return sb.toString();
    }

    public static void main(String args[]) {


        // String str1 = "monu kumar";              //Creation of String
        // String str2 = new String("hello");
        // System.out.println(str1.length());   //String length



        // Scanner sc = new Scanner(System.in);   //Input / Output of a String
        // System.out.print("Enter a full name : ");
        // String fullname = sc.nextLine();  // To input more than a word
        // System.out.println(fullname);



        // String firstname = "monu";
        // String lastname = "kumar";
        // String fullname = firstname + " " + lastname;   //Concatenation (adding one string with another string)
        // System.out.println(fullname);



        // String name = "monu-kumar";      //String charAt() method
        // System.out.println(name.charAt(0));
        // System.out.println(name.charAt(9));
        // System.out.println(name.charAt(8));
        // PrintLetters(name);          //function to print all the elements in a string



        //Q1- Check if a String is palindrome  eg- racecar, noon, madam, e.t.c
        // String str1 = "racecar";
        // String str2 = "monu"; 
        // System.out.println(IsPalindrome(str1));
        // System.out.println(IsPalindrome(str2));



        //Q2- Given a route containing 4 directions(E, W, N, S). find the shortest path to reach the destination
        //  "WNEENESENNN"
        // String path = "WNEENESENNN";
        // System.out.println(GetShortestPath(path));



        // String s1 = "monu";     //String comparison
        // String s2 = "monu";
        // String s3 = new String("monu");

        // if(s1 == s2) {
        //     System.out.println("strings are equlal");
        // } else {
        //     System.out.println("not equal");
        // }

        // if(s1 == s3) {                                     //here not equal will print due to Interning Concept
        //     System.out.println("strings are equal");
        // } else {
        //     System.out.println("not equal");
        // }
        // if(s1.equals(s3)) {                                     //to check value of strings we use function .equals()
        //     System.out.println("strings are equal");
        // } else {
        //     System.out.println("not equal");
        // }



        // String str = "hello world";              // Substring   ( below ending index is not included )
        // System.out.println(SubString(str, 0, 4));
        // System.out.println(SubString(str, 3, 8));

        // System.out.println(str.substring(0, 4));      //Inbuilt  function to find substring  
        // System.out.println(str.substring(3, 5));



        //Q3- For a given set of strings, print the largest string.  ( Lexicographic Order )
        //for eg- "apple", "mango", "banana"   - here largest will be "mango".
        // String fruits[] = {"apple", "mango", "banana"};
        // System.out.println(getLargest(fruits)); 



        // StringBuilder sb = new StringBuilder("");    //StringBuilder Concept
        // for(char ch='a'; ch<='z'; ch++) {
        //     sb.append(ch);                          // ( .append ) is used to add character to end of a StringBuilder  
        // }
        // System.out.println(sb);
        // System.out.println(sb.toString());      // using ( .toSubstring ) to convert StringBuilder into String
        // System.out.println(sb.length());




        //Q4- For a given String convert each the first letter of each word to uppercase.
        //for eg- "hi i am monu"  --- "Hi I Am Monu"
        // String str = "hi i am monu";
        // System.out.println(ToUpperCase(str));




        //Q5- String Compression   ( for eg- "aaabbcccdd" --- "a3b2c3d2" )
        String str = "aaabbcccdd";
        System.out.println(Compression1(str));   //but this function has longer execution time because we are using string concept only
        System.out.println(Compression2(str));  //here execution time will be better as we are using StringBuilder Concept




    }
}