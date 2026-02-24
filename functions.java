import java.util.*;

public class functions {
    public static void printhelloworld() {             //helper function
        System.out.println("hello world");
        System.out.println("hello world");
        return;
    }

    public static int calculatesum(int num1, int num2) {   //parameters or formal parameters
        int sum = num1 + num2;
        return sum;
    }

    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        return;
    }

    public static int multiply(int a, int b) {
        int product = a * b;                                   //functin to multiply two integers
        return product;
    }

    public static int factorial(int n) {
        int f = 1;
        for(int i=1; i<=n; i++) {                                 //function to find factorial of a number
            f = f * i;
        }
        return f;
    }

    public static int bincoeff(int n, int r) {
        int fact_n = factorial(n);
        int fact_r = factorial(r);                               //fuction to find binomial coefficient using helper function factorial
        int fact_nmr = factorial(n-r);
        int bincoeff = fact_n / (fact_r * fact_nmr);
        return bincoeff;
    }

    public static int sum(int a, int b) {
        return a+b;                                               
    }                                                               //function overloading using parameters
    public static int sum(int a, int b, int c) {
        return a+b+c;
    }

    // public static int sum(int a, int b) {
    //     return a+b;
    // }                                                             //function overloading using DataTypes
    // public static float sum(float a, float b) {
    //     return a+b;
    // }

    public static boolean isprime(int n) {                      //function to check if a number is prime or not
        if(n == 2) {
            return true;
        }
        for(int i=2; i<=Math.sqrt(n); i++) {
            if(n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void primesinrange(int n) {
        for(int i=2; i<=n; i++) {
            if(isprime(i)) {
                System.out.print(i + " ");                     //function to print prime numbers in range(from 2 to n)
            } 
        }
        System.out.println();
        return;
    }

    public static void bintodec(int binum) {                //function to convert binary to decimal
        int mynum = binum;
        int pow = 0;
        int decnum = 0;
        while(binum > 0) {
            int lastdigit = binum % 10;
            decnum = decnum + (lastdigit * (int)Math.pow(2, pow));
            pow++;
            binum = binum / 10;
        }
        System.out.println("decimal of " + mynum + " = " + decnum);
    }

    public static void dectobin(int n) {                      //function to convert decimal to binary
        int mynum = n;
        int pow = 0;
        int binum = 0;
        while(n > 0) {
            int rem = n % 2;
            binum = binum + (rem * (int)Math.pow(10, pow));
            pow++;
            n = n / 2;
        }
        System.out.println("binary of" + mynum + " = " + binum);
    }



    public static void main(String args[]) {
        // System.out.println("hello");
        // printhelloworld();        //function call
        
        // Scanner sc =new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int sum = calculatesum(a, b);     //arguments or actual parameters
        // System.out.println("sum is : " + sum);

        // int a = 5;
        // int b = 10;
        // swap(a, b);
        // System.out.println("a is " + a);         //java always calls by value so output will be a=5, b=10
        // System.out.println("b is " + b);

        // int a = 3;
        // int b = 5;
        // int prod = multiply(a, b);                  //product of a and b using function
        // System.out.println("the product of a and b : " + prod);
        // System.out.println(multiply(5,10));

        // System.out.println(factorial(4));           //factorial using function
        // System.out.println(factorial(5));

        // System.out.println(bincoeff(5, 2));         //binomial coefficient using fuction

        // System.out.println(sum(2, 4));          
        // System.out.println(sum(2, 4, 6));            //function overloading using parameters

        // System.out.println(sum(3,5));
        // System.out.println(sum(3.14f, 5.14f));          //fuction overloading using DataTypes

        // System.out.println(isprime(111));
        // System.out.println(isprime(7));
        // System.out.println(isprime(2));                                 //fuction to check prime numbers
        // System.out.println(isprime(133));

        // primesinrange(10);                         //fuction to print prime numbers in range(2 to n)
        // primesinrange(20);

        // bintodec(1001);                             //function to convert binary to decimal
        // bintodec(1000);

        dectobin(10);                                //function to convert decimal to binary
        dectobin(4);

        




    }
}
