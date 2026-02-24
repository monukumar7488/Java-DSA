//This file contains questions about Operators.

import java.util.*;
public class assign2 {
    public static void main (String args[]) {
        System.out.println("hello world");


         /*Q-what will be the output of the following programs:
              (1):- int x = 2 , int y = 5;
                    int exp1 = (x * y / x);
                    int exp2 = (x * (y / x));
                    syso(exp1 + ",");
                    syso(exp2);*/
        // int x = 2;
        // int y = 5;
        // int exp1 = (x * y / x);
        // int exp2 = (x * (y / x));
        // System.out.print(exp1 + ",");          //solution will be 5,4
        // System.out.print(exp2);


         /*Q- (2):- int x = 200 , y = 50 , z = 100;
                    if(x > y && y > z){
                        Syso("hello");
                    }
                    if(z > y && z < x){
                        syso("java");
                    }
                    if((y+200) < x && (y+150) < z){
                        syso("hello java");
                    }   */
        // int x = 200;
        // int y = 50;
        // int z = 100;
        // if(x > y && y > z){
        //     System.out.println("hello");
        //       }                                   //solution will be java
        // if(z > y && z < x){
        //     System.out.println("java");
        //      }
        // if((y+200) < x && (y+150) < z){
        //     System.out.println("hello java");
        //      }


         /*Q- (3):- int x, y, z;
                    x = y = z = 2;
                    x += y;
                    y -= z;
                    z /= (x + y);
                    syso(x + " " + y + " " + z);*/
        // int x = 2;
        // int y = x;
        // int z = x;
        // x += y;                                        //soultion will be 4 0 0  
        // y -= z;
        // z /= (x + y);
        // System.out.println(x + " " + y + " " + z);            
                     

         /*Q- (4):- int x = 9, y = 12;
                    int a = 2, b = 4, c = 6;
                    int exp = 4/3 * (x + 34) + 9 * (a + b * c) + (3 + y * (2 + a)) / (a + b*y);
                    syso(exp); */
        // int x = 9;
        // int y = 12;
        // int a = 2;
        // int b = 4;                                          //solution will be 278
        // int c = 6;
        // int exp = 4/3 * (x + 34) + 9 * (a + b * c) + (3 + y * (2 + a)) / (a + b*y);
        // System.out.println(exp);                         
       

         /*Q- (5):- int x = 10, y = 5;
                    int exp1 = (y * (x / y + x / y));
                    int exp2 = (y * x / y + y * x / y);
                    syso(exp1);
                    syso(exp2); */
        // int x = 10;
        // int y = 5;
        // int exp1 = (y * (x / y + x / y));
        // int exp2 = (y * x / y + y * x / y);
        // System.out.println(exp1);                   //soultion will be 20 and 20 
        // System.out.println(exp2);




    }
}
