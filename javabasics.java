import java.util.*;

public class javabasics {                      //boilerplate code
    public static void main(String args[]) {
        // System.out.println("Hello World");     // ; ~ statement terminater
        // System.out.println("Hello World");     //println ~ cursor will go to next line after printing

        // System.out.println("****");   
        // System.out.println("***");   
        // System.out.println("**");   
        //System.out.println("*");   
        
          
        //                    // code to calculate sum of two numbers
        // int a = 25;
        // int b = 127;
        // int sum = a + b;
        // System.out.println(sum);
        // System.out.println(a);

    

     Scanner sc = new Scanner(System.in);
    //  String input = sc.next();                //use next for taking input only one word
    //  System.out.println(input);
    //  String input2 = sc.nextLine();          //use nextLine for taking input more than one word or sentence
    //  System.out.println(input2);

    
   
    // int a = sc.nextInt();                    //use nextInt for taking input integer
    // int b = sc.nextInt();
    // int product = a * b;
    // int sum = a + b;
    // System.out.println(product);
    // System.out.println(sum);
 
                                  
                    
    // long a = 25;                                //type conversion topic practiced here
    //    //int b = a;                     //lossy conversion occur here
    // int b = (int) a;               //type conversion as we force to convert long into int
    // System.out.println(b);
    //   //float z = 3.14;                //in jave any decimal value taken automatically as double
    // float z = 3.14f;                                     
    // System.out.println(z);



    // char ch1 = 'a';
    // char ch2 = 'b';
    // char ch3 = 'A';
    // char ch4 = 'B';

    // int num1 = ch1;                   //in java every letter is associated with a number
    // int num2 = ch2;
    // int num3 = ch3;
    // int num4 = ch4;

    // System.out.println(num1);
    // System.out.println(num2);
    // System.out.println(num3);
    // System.out.println(num4);
    
    
    
    // int a = 10;                       //type promotion in expression
    // float b = 20.25f;
    // long c = 25;
    // double d = 30;
    // double ans = a + b + c + d;
    // System.out.println(ans);


                           //learning arithmatic operators
    // int a = 10;                         
    // int b = 5;
    // System.out.println("add = " + (a+b));
    // System.out.println("subtract = " + (a-b));        //binary operators(minimum 2 operand required)
    // System.out.println("divide = " + (a/b));
    // System.out.println("remainder(modulo) = " + (a%b));

    // int a =10;                    //unary operators(only one operand required) 
    // int b = ++a;                 //pre-increment(first change value and then use it)  
    // int c =a--;                  //post-decrement(first use the value then change it) 
    // System.out.println(a);
    // System.out.println(b);
    // System.out.println(c);

                   //learning relational operators
    // int a = 30;
    // int b = 10;
    // System.out.println(a==b);  //check is both value are equal
    // System.out.println(a!=b);  //check is both value are not equal
    // System.out.println(a<=b);
    // System.out.println(a>=b);

                 //learning logical operators
    // int a = 30;
    // int b = 10;             
    // System.out.println((a==b) || (a!=b));      //logical OR (||) is false only if both statement is false 
    // System.out.println((a==b) && (a!=b));      //logical AND (&&) is true only if both statement is true
    // System.out.println( !(a!=b));             //logical NOT (!) make true statement false and vice versa 

                 //learning assignment operators
    // int a = 20;
    // int b = 15;             
    // a += 5;         //or a = a + 5;
    // b -= 5;         //or b = b - 5;
    // System.out.println(a);
    // System.out.println(b);            
                     

    // int age = 18;
    // if(age >= 18) {
    //     System.out.println("adult");
    // } else if(age > 13 && age < 18) {
    //     System.out.println("teenage");
    // } else {
    //     System.out.println("child");
    // }
    
    // int a = 60;
    // int b = 50;
    // if(a > b) {
    //     System.out.println("a is greater than b"); 
    // }
    // if(a == b) {
    //     System.out.println("both a and b are equal");
    // }
    
    // else {
    //     System.out.println("b is greater than a");
    // }

   
    // int num = sc.nextInt();
    // if(num % 2 == 0) {
    //     System.out.println("even number");
    // }
    // else {
    //     System.out.println("odd number");
    // }


    // int income = sc.nextInt();
    // int tax;
    // if(income < 500000) {
    //     tax = 0;
    //     System.out.println("tax is :" + tax);
    // } else if(income >= 500000 && income <= 1000000) {
    //     System.out.println("tax is : " + (income * (.20)));
    // } else {
    //     System.out.println("tax is : " + (income * (.30)));
    // }


    // int a = 10;
    // int b = 55;
    // int c = 15;
    // if(a>b && a>c) {
    //     System.out.println(a);
    // } else if(b>c) {
    //     System.out.println(b);
    // } else {
    //     System.out.println(c);
    // }

    //   int number = 190;
    //   String type = ((number%2) == 0) ? "even" : "odd";     //ternary operator
    //   System.out.println(type);



    //   int marks = sc.nextInt();
    //   String result = ((marks>=33)) ? "pass" : "fail";
    //   System.out.println(result);
      
    //   int number =5;
    //   switch (number) {
    //     case 1 : System.out.println("hello");
    //                 break;
    //     case 2 : System.out.println("world");             //switch statement
    //                 break;
    //     case 3 : System.out.println("hand shake");
    //                 break;
    //     default : System.out.println("just kidding");
    //   }
                                      //making the basic calculator using switch statement
    // System.out.println("enter number a :");
    // int a = sc.nextInt();
    // System.out.println("enter number b");
    // int b = sc.nextInt();
    // System.out.println("enter the operator");
    // char operator = sc.next().charAt(0);     //why use this charAt(0)  will learn later in this course

    // switch(operator) {
    //     case '+' : System.out.println(a+b);
    //                   break;
    //     case '-' : System.out.println(a-b);
    //                   break;
    //     case '*' : System.out.println(a*b);
    //                   break;
    //     case '/' : System.out.println(a/b);
    //                   break;
    //     case '%' : System.out.println(a%b);
    //                   break;              
    //     default : System.out.println("sorry i am only designed to do some basic tasks only");                                                        
    // }


                      //learning loops concept
                //code to print number from 1 to 10 using while loop
    // int counter =1;
    // while(counter<=10) {
    //     System.out.println(counter);
    //     counter++;
    // } 
   
    
    // System.out.print("Enter the number :");        //code to print numbers from 1 to n
    // int n = sc.nextInt();
    // int number = 1;
    // while(number <= n) {
    //     System.out.println(number);
    //     number++;
    // }
  

    //                     //code to print sum of first n natural numbers (using while loop)
    // System.out.print("Enter the number :");
    // int number = sc.nextInt();
    // int counter = 1;
    // int sum = 0;
    // while(counter <= number) {
    //     //int sum = 0;
    //     sum = counter + sum;
    //     counter++; 
    // }
    // System.out.println(sum);
    

                      //learning FOR loop concept

    // for(int i=1; i<=4; i++) {
    //     System.out.println("* * * *");     //print 4 star in four line
    // }



    // int n = 532;
    // while(n>0) {
    //     int lastdigit = n % 10;
    //     System.out.print(lastdigit);         //print reverse of a number
    //     n = n / 10;
    // }
    // System.out.println();


    // System.out.print("Enter the number:");
    // int n = 543;
    // int rev = 0;
    // while(n>0) {
    //     int lastdigit = n%10;
    //     rev = (rev*10) + lastdigit;            //reverse the given number
    //     n = n/10;
    // }
    // System.out.println(rev);


                      //learning DO WHILE loop
    // int counter = 1;
    // do {
    //     System.out.println("hello world");
    //     counter++;
    // }while(counter<=5);



    // int i;
    // for(i=1; i<=5; i++) {
    //     if(i==3) {
    //         break;             //break statement in loop
    //     }
    //     System.out.println(i);
    // }
    // System.out.println("i am out of the loop");
 

    // do {
    //     int n = sc.nextInt();
    //     if(n%10==0) {
    //         break;               //code to exit from the loop when the user input multiple of 10.
    //     }
    //     System.out.println(n);
    // }while(true);


    // for(int i=1; i<=5; i++) {
    //     if(i==3) {
    //         continue;               //continue statement in loop
    //     }
    //     System.out.println(i);
    // }



    // int n;
    // do {
    //     n = sc.nextInt();          //code to display all numbers input by user except multiple of 10.
    //     if(n%10==0) {              //this code keeps running so to stop we have to delete the termianal. 
    //         continue;
    //     }
    //     System.out.println(n);
    // }while(true);


    // int n = sc.nextInt();
    // if(n==2) {
    //     System.out.println("n is prime");          //code to check the number is prime or not
    // } else {
    //     boolean isprime = true;
    //     for(int i=2; i<=Math.sqrt(n); i++) {
    //         if(n % i == 0) {
    //             isprime = false;
    //             break;
    //         }

    //     }
    //     if(isprime ==true) {
    //         System.out.println("n is prime");
    //     } else {
    //         System.out.println("n is not prime");
    //     }
    // }



        

               //here we ends the topic of javabasics where we learn all the basics concept of java language.
               //now we will learn about the printing of the different pattern or kind of shape;









    }
}