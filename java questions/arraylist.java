import java.util.*;

public class arraylist {

    public static boolean isMonotonic(ArrayList<Integer> num) {
        if(num.get(0) <= num.get(num.size()-1)) {
            for(int i=0; i<num.size()-1; i++) {
                if(num.get(i) > num.get(i+1)) {
                    return false;
                }
            }
        } else if(num.get(0) >= num.get(num.size()-1)) {
            for(int i=0; i<num.size()-1; i++) {
                if(num.get(i) < num.get(i+1)) {
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean isMonotonic2(ArrayList<Integer>num) {
        boolean inc = true;
        boolean dec = true;
        for(int i=0; i<num.size()-1; i++) {
            if(num.get(i) > num.get(i+1)) {
                inc = false;
            }
            if(num.get(i) < num.get(i+1)) {
                dec = false;
            }
        }
        return inc || dec;
    }

    public static void main(String args[]) {
        System.out.println("hello ");

        /*Q1- (Monotonic ArrayList) An ArrayList is monotonic if it is either monotonic increasing or monotonic decreasing
        An ArrayList num is monotonic increasing if for all i<=j, num.get(i) <= num.get(j). */
        ArrayList<Integer>num = new ArrayList<>();
        num.add(6);
        num.add(5);
        num.add(3);
        num.add(4);
        System.out.println(isMonotonic(num));




        /*Q2-(Lonely number in ArrayList) You are given an integer arraylist nums. A number x is lonely when it appears only 
        once, and no adjacent numbers(i.e x+1 or x-1) appears in the arraylist. Return all the lonely numbers in the arraylist. */
        ArrayList<Integer>nums = new ArrayList<>();
        nums.add(10);
        nums.add(6);
        nums.add(5);
        nums.add(8);
    }
}