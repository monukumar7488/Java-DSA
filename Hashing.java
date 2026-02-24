import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.Set;
import java.util.Map;
import java.util.*;

public class Hashing {

    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(int i=0; i<t.length(); i++) {
            char ch = t.charAt(i);
            if(map.get(ch) != null) {
                if(map.get(ch) == 1) {
                    map.remove(ch);
                } else {
                    map.put(ch, map.get(ch)-1);
                }
            } else {
                return false;
            }
        }
        return map.isEmpty();
    }

    public static String getStart(HashMap<String, String> tickets) {
        HashMap<String, String> revMap = new HashMap<>();
        for(String key : tickets.keySet()) {
            revMap.put(tickets.get(key), key);
        }

        for(String key : tickets.keySet()) {
            if(!revMap.containsKey(key)) {
                return key;  //starting point
            }
        }

        return null;  //this case will never come(just write to make function valid)
    }

    public static void main(String args[]) {
        System.out.println("Hello HashMap and HashSet");

        HashMap<String, Integer> hm = new HashMap<>();
        // hm.put("India", 100);
        // hm.put("China", 150);
        // hm.put("Us", 50);
        // System.out.println(hm);

        // System.out.println(hm.get("India"));   //return value as 100
        // System.out.println(hm.get("Nepal"));  //return value as null

        // System.out.println(hm.containsKey("India"));   //return true
        // System.out.println(hm.containsKey("Nepal"));  //return false

        // System.out.println(hm.remove("China"));   //return 150
        // System.out.println(hm);
        // System.out.println(hm.remove("Nepal"));  //return null

        // System.out.println(hm.size());   //return 2
        // System.out.println(hm.isEmpty());  //return false

        // hm.clear();
        // System.out.println(hm.isEmpty());  //return true






        //Iteration on HashMap
        HashMap<String, Integer> population = new HashMap<>();
        // population.put("India", 100);
        // population.put("China", 150);
        // population.put("Us", 50);
        // population.put("Indonesia", 6);
        // population.put("Nepal", 5);

        // Set <String> keys = population.keySet();
        // System.out.println(keys);   //print all the values(India, China,....etc)

        // for(String k : keys) {   //foreach loop  or advanced for loop
        //     System.out.println("( Key = " + k + ", Value = " + population.get(k) + ")");
        // }

        // for(Map.Entry<String, Integer> s : population.entrySet()) {  //loop to print both value and key at the same time
        //     System.out.println(s);
        // }

        //The Implementation of HashMap is in the file HashMapCode(in this we implement all the methods of HashMap from scratch)




        //Linked HashMap
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();   //keys are inserted in ordered manner.
        // lhm.put("India", 100);
        // lhm.put("China", 150);
        // lhm.put("Us", 50);
        // System.out.println(lhm);



        //TreeMap
        TreeMap<String, Integer> tm = new TreeMap<>();   //keys are sorted in descending order
        // tm.put("India", 100);
        // tm.put("China", 150);
        // tm.put("Us", 50);
        // System.out.println(tm);




        /*(Majority Element) Given an integer array of size n. Find all elements that appear more than [n/3] times. */
        int arr[] = {1, 3, 2, 5, 1, 3, 1, 5, 1};
        HashMap<Integer, Integer> map = new HashMap<>();

        // for(int i=0; i<arr.length; i++) {                   //long line code
        //     if(map.containsKey(arr[i])) {
        //         map.put(arr[i], map.get(arr[i]) + 1);
        //     } else {
        //         map.put(arr[i], 1);
        //     }
        // }
        // Set<Integer> keyset = map.keySet();
        // for(Integer key : keyset) {
        //     if(map.get(key) > arr.length/3) {
        //         System.out.println(key);
        //         break;
        //     }
        // }

        // for(int i=0; i<arr.length; i++) {               //modified short line code 
        //     map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        // }
        // for(Integer key : map.keySet()) {
        //     if(map.get(key) > arr.length/3) {
        //         System.out.println(key);
        //         break;
        //     }

        // }




        /*(Valid Anagrams) Given two Strings s and t, return true if t is an anagram of s, and false otherwise.
        An anagram is a word or phrase formed by rearranging  the letters of a different word or phrase, typically using
        all the original letters exactly once.
        s= "race" , t="care"   return true
        s= "tulip" , t="lipid"  return false*/
        String s = "race";
        String t = "care";
        //System.out.println(isAnagram(s, t));






        //  HashSet  (stores only unique elements)
        HashSet<Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(2);
        hs.add(4);
        hs.add(2);
        hs.add(1);
        // System.out.println(hs);
        // hs.remove(2);
        // if(hs.contains(2)) {
        //     System.out.println("contains 2");
        // } else {
        //     System.out.println("does not contain 2");
        // }
        // System.out.println(hs);
        // System.out.println(hs.isEmpty());
        // System.out.println(hs.size());
        // hs.clear();
        // System.out.println(hs.isEmpty());
        // System.out.println(hs.size());




        //Iteration on HashSet
        HashSet<String> cities = new HashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Bangalore");
        cities.add("Patna");

        // Iterator it = cities.iterator();       //using iterators
        // while(it.hasNext()) {
        //     System.out.println(it.next());
        // }


        // for(String city : cities) {           //using enhanced for loop(for Each loop)
        //     System.out.println(city);
        // }




        //Linked HashSet (Ordered maintained Using LinkedList)
        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        // lhs.add("Delhi");
        // lhs.add("Mumbai");
        // lhs.add("Bangalore");
        // lhs.add("Patna");
        // System.out.println(lhs);


        //TreeSet (Sorted in ascending order)
        TreeSet<String> ts = new TreeSet<>();
        // ts.add("Delhi");
        // ts.add("Mumbai");
        // ts.add("Bangalore");
        // ts.add("Patna");
        // System.out.println(ts);




        //(Count Distinct Elements)
        int num[] = {4, 3, 2, 5, 6, 7, 3, 4, 2, 1};
        HashSet<Integer> set = new HashSet<>();
        // for(int i=0; i<num.length; i++) {
        //     set.add(num[i]);
        // }
        // System.out.println("answer = " + set.size());




        //Union and Intersection of 2 arrays
        int arr1[] = {7, 3, 9},  arr2[] = {6, 3, 9, 2, 9, 4};   
        HashSet<Integer> sets = new HashSet<>();

        // for(int i=0; i<arr1.length; i++) {       //union
        //     sets.add(arr1[i]);
        // }
        // for(int i=0; i<arr2.length; i++) {
        //     sets.add(arr2[i]);
        // }
        // System.out.println("Union = " + sets.size());  //total number of union elements
        // for(Integer i : sets) {   //print all elements of union
        //     System.out.println(i);
        // }
        // System.out.println();

        // sets.clear();

        // for(int i=0; i<arr1.length; i++) {      //Intersection
        //     sets.add(arr1[i]);
        // }
        // int count = 0;
        // for(int i=0; i<arr2.length; i++) {
        //     if(sets.contains(arr2[i])) {
        //         count++;
        //         System.out.println(arr2[i]);  //print all elements of intersection
        //         sets.remove(arr2[i]);
        //     }
        // }
        // System.out.println("Intersection = " + count);   //total number of intersection elements
        






        //Find Itinerary (journey) from tickets
        HashMap<String, String> tickets = new HashMap<>();
        tickets.put("Chennai", "Bangalore");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");

        // String start = getStart(tickets);
        // System.out.print(start);
        // for(String key : tickets.keySet()) {
        //     System.out.print("->" + tickets.get(start));
        //     start = tickets.get(start);
        // }
        // System.out.println();






        //Largest SubArray with 0 sum
        int array[] = {15, -2, 2, -8, 1, 7, 10, 23};
        HashMap<Integer, Integer> maps = new HashMap<>();
        // int sum = 0;
        // int len = 0;
        // for(int j=0; j<array.length; j++) {
        //     sum += array[j];
        //     if(maps.containsKey(sum)) {
        //         len = Math.max(len, j-maps.get(sum));
        //     } else {
        //         maps.put(sum, j);
        //     }
        // }
        // System.out.println("largest subArray with sum 0 = " + len);






        //subArray sum equal to K (return number of such subArrays)
        int ar[] = {10, 2, -2, -20, 10};
        int k = -10;
        HashMap<Integer, Integer> hashM = new HashMap<>();
        hashM.put(0, 1);   //important 
        int sums = 0, ans = 0;
        for(int j=0; j<ar.length; j++) {
            sums += ar[j];
            if(hashM.containsKey(sums-k)) {
                ans += hashM.get(sums-k);
            }
            hashM.put(sums, hashM.getOrDefault(sums, 0) + 1);
        }
        System.out.println(ans);






        




    }
}