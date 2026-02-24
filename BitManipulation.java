//import java.util.*;

public class BitManipulation {

    public static void OddOrEven(int n) {
        int bitMask = 1;
        if( (n & bitMask) == 0 ) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }

    public static int GetIthBit(int n, int i) {
        int bitMask = 1 << i;
        if( (n & bitMask) == 0 ) {
            return 0;
        } else {
            return 1;
        }
    }

    public static int SetIthBit(int n, int i) {
        int bitMask = 1 << i;
        return n | bitMask;
    }

    public static int ClearIthBit(int n, int i) {
        int bitMask = ~(1 << i);
        return n & bitMask;
    }

    public static int UpdateIthBit1(int n, int i, int newbit) {
        if(newbit == 0) {
            return ClearIthBit(n, i);
        } else {
            return SetIthBit(n, i);
        }
    }

    public static int UpdateIthBit2(int n, int i, int newbit) {
        n = ClearIthBit(n, i);
        int bitMask = newbit << i;
        return n | bitMask;
    }

    public static int ClearIBits(int n, int i) {
        int bitMask = (~0) << i;
        return n & bitMask;
    }

    public static int ClearRangeOfBits(int n, int i, int j) {
        int a = ( (~0) << (j+1) );
        int b = ( 1 << i ) - 1;
        int bitMask = a | b;
        return n & bitMask;
    }

    public static boolean IsPowerOfTwo(int n) {
        return (n & (n-1)) == 0;
    }

    public static int CountSetBits(int n) {
        int count = 0;
        while(n > 0) {
            if( (n & 1) != 0 ) {
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    public static void main(String args[]) {
        System.out.println("hello bit manipulation chapter");


        //System.out.println( 5 & 6 );   //Binary AND   (output = 4)

        //System.out.println( 5 | 6 );   //Binary OR    (output = 7)

        //System.out.println( 5 ^ 6 );   //Binary XOR   (output = 3)



        //System.out.println( ~5 );  //Binary 1's Complement  (output = -6)   (here, we will learn about LSB and MSB and 2's Complement)
        //System.out.println( ~0 );   //(output = -1)



        //System.out.println( 5 << 2 );  //Binary Left Shift   (output = 20)

        //System.out.println( 6 >> 1 );  //Binary Right Shift  (output = 3)




        /*Check if a number is odd or even */
        // int n = 5;
        // OddOrEven(n);     //(output = Odd)


        //Get ith bit
        // int n = 15,  i = 2;
        // System.out.println(GetIthBit(n, i));   //(output = 1)


        //Set ith bit (or set ith bit to 1)
        // int n = 10, i = 2;
        // System.out.println(SetIthBit(n, i));     //(output = 14)


        //Clear ith bit (or set ith bit to 0)
        // int n = 10, i = 1;
        // System.out.println(ClearIthBit(n, i));    //(output = 8)


        //Update ith bit (combination of set and clear ith bit)
        // int n = 10, i = 2, newbit = 1;
        // System.out.println(UpdateIthBit1(n, i, newbit));   //(output = 14)
        // System.out.println(UpdateIthBit2(n, i, newbit));


        //Clear last i bits
        // int n = 15, i = 2;
        // System.out.println(ClearIBits(n, i));     //(output = 12)


        //Clear range of bits
        // int n = 10, i = 2, j = 5;
        // System.out.println(ClearRangeOfBits(n, i, j));  //(output = 2)


        //Check if a number is a power of 2 or not.
        // int n = 16;
        // System.out.println(IsPowerOfTwo(n));    //(output = true)



        //Count set bits in a number (count number of 1's in a number)
        int n = 10;
        System.out.println(CountSetBits(n));    //(output = 2)













    }
}