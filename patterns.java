//this file also contains function to print some advanced pattern based questions.


import java.util.*;

public class patterns {

    public static void hollow_rectangle(int totrows, int totcolms) {
        for(int i=1; i<=totrows; i++) {                            //outer loop
            for(int j=1; j<=totcolms; j++) {                        //inner loop
                if(i==1 || i==totrows || j==1 || j==totcolms) {    //boundaryline condition
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }


    public static void inverted_rotated_halfpyramid(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n-i; j++) {                   //for spaces
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++) {                   //for stars
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public static void inverted_halfpyramid_withnumbers(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n-i+1; j++) {           //for numbers
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    public static void floyds_triangle(int n) {
        int counter=1;
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
    }


    public static void zero_one_triangle(int n) {
        for(int i=1; i<=n; i++) {             //outer loop(rows)
            for(int j=1; j<=i; j++) {         //inner loop(columns)
                if((i+j) % 2 == 0) {        //if sum of the i+j(cell) is even then print 1 and if sum odd then print 0 
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }


    public static void hollow_rhombus(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n-i; j++) {                //for spaces
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++) {
                if(i==1 || i==n || j==1 || j==n) {          //same as the boundary rectangle code
                    System.out.print("*");                 //for clear understanding dry run this code 
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }


    public static void solid_rhombus(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n-i; j++) {             //for spaces
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++) {            //for stars
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public static void butterfly(int n) {
        //first half
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            for(int j=1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //second half
        for(int i=n; i>=1; i--) {         //for second half make changes only in outer loop
            for(int j=1; j<=i; j++) {     //becasue in second half we wanted to print mirror image only of first half
                System.out.print("*");
            }
            for(int j=1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        
    }


    public static void diamond(int n) {
        //first half
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n-i; j++) {     //for spaces
                System.out.print(" ");
            }
            for(int j=1; j<=(2*i)-1; j++) {   //for stars
                System.out.print("*");
            }
            System.out.println();
        }
        //second half
        for(int i=n; i>=1; i--) {          //make changes only in outer loop of second half
            for(int j=1; j<=n-i; j++) {    //inner loop of both first and second half is same
                System.out.print(" ");
            }
            for(int j=1; j<=(2*i)-1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public static void number_pyramid(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n-i; j++) {         //for spaces
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++) {           //for numbers with one space
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }


    public static void palindromic_pattern_withnumbers(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n-i; j++) {    //for spaces
                System.out.print(" ");
            }
            for(int j=i; j>=1; j--) {      //for numbers in decending order
                System.out.print(j);
            }
            for(int j=2; j<=i; j++) {      //for numbers in ascending order
                System.out.print(j);
            }
            System.out.println();
        }
    }


    public static void zigzag(int n) {
        //int counter = 0;
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=3;j++) {
                int value = n - (n-j);
                if(value == j) {
                    System.out.print("* ");
                    //counter++;
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
            
            
        }
    }



    public static void main(String args[]) {
        //zigzag(5);
        System.out.println("hello");
        Scanner sc = new Scanner(System.in);
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print("*");            //printed star pattern
        //     }
        //     System.out.println();
        // }


        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=(n-i+1); j++) {
        //         System.out.print("*");                       //printed inverted star pattern
        //     }
        //     System.out.println();
        // }


        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(j);            //printed half pyramid pattern of numbers
        //     }
        //     System.out.println();
        // }



        // int n =4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=(n-i+1); j++) {
        //         System.out.print(j);           //printed inverted half pyramid pattern of numbers
        //     }
        //     System.out.println();
        // }


        // int n = 4;
        // char ch = 'A';
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(ch);        //printed character pattern
        //         ch++;
        //     }
        //     System.out.println();
        // }



        //from here some advanced pattern questions solved both using function and without using function.


        //hollow_rectangle(4,5); 

        // int n = 6; 
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n+1; j++) {
        //         if(i==1 || i==n || j==1 || j==n+1) {
        //             System.out.print("*");
        //         } else {
        //             System.out.print(" ");           //hollow rectangle pattern
        //         }
        //     }
        //     System.out.println();
        // }



        //inverted_rotated_halfpyramid(5);

        // int n = 7;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n; j++) {
        //         if(j<=n-i) {
        //             System.out.print(" ");             //inverted and rotated half pyramid pattern 
        //         } else {
        //             System.out.print("*");
        //         }
        //     }
        //     System.out.println();
        // }



        //inverted_halfpyramid_withnumbers(5);

        // int num = 1;
        // int n = 5;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i+1; j++) {
        //         System.out.print(num);                  //inverted half pyramid with numbers pattern
        //         num++;
        //     }
        //     System.out.println();
        //     num=1;
        // }



        //floyds_triangle(4);

        // int num = 1;
        // int n =5;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(num + " ");               //FLOYD'S Triangle pattern
        //         num++;
        //     }
        //     System.out.println();
        // }



        //zero_one_triangle(5);

        // int num = 1;
        // int n = 5;
        // for(int i=1; i<=n; i++) {
        //     if(i%2==0) {
        //         num=0;
        //     } else {
        //         num=1;
        //     }
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(num + " ");                //0-1 triangle pattern
        //         if(num==1) {
        //             num=0;
        //         } else {
        //             num=1;
        //         }
        //     }
        //     System.out.println(); 
        // }



        //hollow_rhombus(5);

        // int n = 5;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=(2*n-i); j++) {
        //         if(j<=n-i) {
        //             System.out.print(" ");
        //         } else if(i!=1 && i!=n && j<(2*n-i) && j>(n-i+1)) {
        //             System.out.print(" ");
        //         } else {
        //             System.out.print("*");                    //hollow rhombus pattern
        //         }
        //     }
        //     System.out.println();
        // }



        //solid_rhombus(5);

        // int n=5;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=(2*n-i); j++) {
        //         if(j<=n-i) {
        //             System.out.print(" ");
        //         } else {
        //             System.out.print("*");                     //solid rhombus pattern
        //         }
                
        //     }
        //     System.out.println();
        // }




        //butterfly(4);

        // int n = 4;
        // //first half
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=2*n; j++) {              //butterfly pattern
        //         if( (j<(2*n-i)+1) && (j>i) ) {
        //             System.out.print(" ");    
        //         } else {
        //             System.out.print("*");
        //         }
        //     }
        //     System.out.println();
        // }
        // //second half
        // for(int i=n; i>=1; i--) {            //in second half make changes in outer loop only
        //     for(int j=1; j<=2*n; j++) {      //becasue we are printing mirror image of first half so inner loop will be same
        //         if( (j<(2*n-i)+1) && (j>i) ) {
        //             System.out.print(" ");    
        //         } else {
        //             System.out.print("*");
        //         }
        //     }
        //     System.out.println();
        // }



        //diamond(6);           //diamond pattern using function


        //number_pyramid(5);      //number pyramid pattern using function


        //palindromic_pattern_withnumbers(5);       //palindromic pattern with numbers using function





        



        //now here are around 25 pattern based questions 

        //1- hollow square pattern
        // int n = 5;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n; j++) {
        //         if(i==1 || i==n || j==1 || j==n) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }


        //2- number triangular pattern
        // int n = 6;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=i; k++) {
        //         System.out.print(i + " ");
        //     }
        //     System.out.println();
        // }


        //3- number increasing pyramid pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(j + " ");
        //     }
        //     System.out.println();
        // }


        //4- number increasing pyramid reverse pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i+1; j++) {
        //         System.out.print(j + " ");
        //     }
        //     System.out.println(); 
        // }


        //5- number changing pyramid pattern
        // int n = 4;
        // int counter =1;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(counter + " ");
        //         counter++;
        //     }
        //     System.out.println();
        // }


        //6- zero one triangle pattern
        // int n = 4;
        // for(int i=1; i<=n ; i++) {
        //     for(int j=1; j<=i; j++) {
        //         if( (i+j) % 2 == 0) {
        //             System.out.print("1 ");
        //         } else {
        //             System.out.print("0 ");
        //         }
        //     }
        //     System.out.println();
        // }


        //7- palindrome triangular pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     }

        //     for(int j=i; j>=1; j--) {
        //         System.out.print(j);
        //     }

        //     for(int k=1; k<=i-1; k++) {
        //         int num = 2;
        //         System.out.print(k+1);
        //         num++;
        //     }
        //     System.out.println();
        // }


        //8- rhombus pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i-1; j++) {
        //         System.out.print("  ");
        //     }
        //     for(int k=1; k<=n; k++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //9- diamond pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {         //1st half
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=i; k++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }
        // for(int i=1; i<=n-1; i++) {       //2nd half (we can also make only changes in outer loop and inner loop will be same of 1st half)
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=n-i; k++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //10- butterfly star pattern 
        // int n = 4;
        // for(int i=1; i<=n; i++) {       //1st half
        //     for(int j=1; j<=i; j++) {
        //         System.out.print("* ");
        //     }
        //     for(int k=1; k<=(2*(n-i)-1); k++) {
        //         System.out.print("  ");
        //     }
        //     for(int m=1; m<=i; m++) {
        //         if(m==n) {
        //             continue;
        //         } else {
        //             System.out.print("* ");
        //         }
        //     }
        //     System.out.println();
        // }
        // for(int i=n-1; i>=1; i--) {       //2nd half
        //     for(int j=1; j<=i; j++) {
        //         System.out.print("* ");
        //     }
        //     for(int k=1; k<=(2*(n-i)-1); k++) {
        //         System.out.print("  ");
        //     }
        //     for(int m=1; m<=i; m++) {
        //         if(m==n) {
        //             continue;
        //         } else {
        //             System.out.print("* ");
        //         }
        //     }
        //     System.out.println();
        // }
          //another one just optimize code in some specific way(make it more beautiful butterfly pattern)
        // int n=4;
        // for(int i=1; i<=n; i++) {       //1st half
        //     for(int j=1; j<=i; j++) {
        //         if((i+j) % 2 == 0) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }  
        //     }
        //     for(int k=1; k<=(2*(n-i)-1); k++) {
        //         System.out.print("  ");
        //     }
        //     for(int m=1; m<=i; m++) {
        //         if(m==n) {
        //             continue;
        //         } else {
        //             if(i==n) {
        //                 if(m % 2 == 0) {
        //                     System.out.print("* ");
        //                 } else {
        //                     System.out.print("  ");
        //                 }
        //             } else {
        //                 if(m % 2 == 0) {
        //                     System.out.print("  ");
        //                 } else {
        //                     System.out.print("* ");
        //                 }
        //             }
                    
        //         }
        //     }
        //     System.out.println();
        // }
        // for(int i=n-1; i>=1; i--) {       //2nd half
        //     for(int j=1; j<=i; j++) {
        //         if((i+j) % 2 == 0) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }  
        //     }
        //     for(int k=1; k<=(2*(n-i)-1); k++) {
        //         System.out.print("  ");
        //     }
        //     for(int m=1; m<=i; m++) {
        //         if(m==n) {
        //             continue;
        //         } else {
        //             if(i==n) {
        //                 if(m % 2 == 0) {
        //                     System.out.print("* ");
        //                 } else {
        //                     System.out.print("  ");
        //                 }
        //             } else {
        //                 if(m % 2 == 0) {
        //                     System.out.print("  ");
        //                 } else {
        //                     System.out.print("* ");
        //                 }
        //             }
                    
        //         }
        //     }
        //     System.out.println();
        // }



        //11- square pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //12- right half pyramid pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for (int j=1; j<=i; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //13- reverse right half pyramid pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i+1; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //14- left half pyramid pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print("  ");
        //     }
        //     for(int k=1; k<=i; k++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //15- reverse left half pyramid pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i-1; j++) {
        //         System.out.print("  ");
        //     }
        //     for(int k=1; k<=n-i+1; k++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //16- k shape star pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i+1; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }
        // for(int i=1; i<=n-1; i++) {
        //     for(int j=1; j<=i+1; j++) {      //or   for(int j=0; j<=i; j++)
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //17- triangle shape star pattern
        // int n = 6;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=i; k++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //18- reverse number triangle pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i-1; j++) {
        //         System.out.print(" ");
        //     }
        //     int num =i;
        //     for(int k=1; k<=n-i+1; k++) {
        //         System.out.print(num + " ");
        //         num++;
        //     }
        //     System.out.println();
        // }


        //19- mirror image triangle pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i-1; j++) {
        //         System.out.print(" ");
        //     }
        //     int num =i;
        //     for(int k=1; k<=n-i+1; k++) {
        //         System.out.print(num + " ");
        //         num++;
        //     }
        //     System.out.println();
        // }
        // for(int i= n-1; i>=1; i--) {
        //     for(int j=1; j<=i-1; j++) {
        //         System.out.print(" ");
        //     }
        //     int num =i;
        //     for(int k=1; k<=n-i+1; k++) {
        //         System.out.print(num + " ");
        //         num++;
        //     }
        //     System.out.println();
        // }


        //20- hollow triangle pattern
        // int n = 5;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=i; k++) {
        //         if(k==1 || k==i || i==n) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }


        //21- hollow reverse triangle pattern
        // int n = 5;
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i-1; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=n-i+1; k++) {
        //         if(k==1 || k==n-i+1 || i==1) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }


        //22- hollow diamond pyramid pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {      //1st part
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=i; k++) {
        //         if(k==1 || k== i) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }
        // for(int i=1; i<=n-1; i++) {   //2nd part  (or we can make only change in outer loop for(int i=n-1; i>=1; i--)  )
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=n-i; k++) {
        //         if( k==1 || k==(n-i) ) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }


        //23- hollow hourglass pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {    //1st part
        //     for(int j=1; j<=i-1; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=n-i+1; k++) {
        //         if(k==1 || k== n-i+1 || i==1) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }
        // for(int i=1; i<=n-1; i++) {    //2nd part (or make change in only outer loop    for(int i=n-1; i>=1; i--) )
        //     for(int j=1; j<=n-i-1; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=i+1; k++) {
        //         if(k==1 || k== i+1 || i==n-1) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }


        //24- right pascal triangle pattern
        // int n = 4;
        // for(int i=1; i<=n; i++) {    //1st part
        //     for(int j=1; j<=i; j++) {
        //         if( (i+j) % 2 == 0) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }
        // for(int i=1; i<=n-1; i++) {    //2nd part  (or make change in only outer loop    for(int i=n-1; i>=1; i--) )
        //     for(int j=1; j<=n-i; j++) {
        //         if( (i+j) % 2 == 0) {
        //             System.out.print("* ");
        //         } else {
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }


        //25- pascal's triangle pattern
        // int n = 4;    // this code is only valid till n=4
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int k=1; k<=i; k++) {
        //         if(k==1 || k==i) {
        //             System.out.print(1 + " ");
        //         } else {
        //             System.out.print((i-1) + " ");
        //         }
        //     }
        //     System.out.println();
        // }
        

        //right triangle with alternate capital small letters pattern
        // int n = 5;
        // int counter = (n*(n+1)) / 2;
        // char capital = 'A';
        // char small = 'a';
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print((counter % 2 == 0) ? capital + " " : small + " ");
        //         counter++;
        //         capital++;
        //         small++;
        //     }
        //     System.out.println();
        // }



        //Q- another pattern question
        int n = 4;
        int c = 4;
        for(int i=1; i<=n; i++) {
            int num = (c*(c+1)/2) - (n-i);
            for(int j=1; j<=n-i+1; j++) {
                System.out.print(num+" ");
                num++;
            }
            c--;
            System.out.println();
        } 
        






        
        



    }
}