public class Tries {

    public static Node root = new Node();
    static class Node {
        Node children[] = new Node[26];
        boolean eow = false;

        public Node() {
            for(int i=0; i<26; i++) {
                children[i] = null;
            }
        }
    }

    public static void insert(String word) {   //insert word in a Trie    Tc = O(L) L=largest word length
        Node curr = root;

        for(int level=0; level<word.length(); level++) {
            int idx = word.charAt(level) - 'a';

            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static boolean search(String key) {   //search word in a Trie   Tc = O(L)
        Node curr = root;

        for(int level=0; level<key.length(); level++) {
            int idx = key.charAt(level) - 'a';

            if(curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }
        return curr.eow == true;
    }

    public static boolean wordBreak(String key) {
        if(key.length() == 0) {
            return true;
        }

        for(int i=1; i<=key.length(); i++) {
            if(search(key.substring(0, i)) && wordBreak(key.substring(i))) {
                return true;
            }
        }
        return false;
    }

    public static boolean startsWith(String prefix) {
        Node curr = root;

        for(int i=0; i<prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';

            if(curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

    public static int countNodes(Node root) {
        if(root == null) {
            return 0;
        }
        int count = 0;
        for(int i=0; i<26; i++) {
            if(root.children[i] != null) {
                count += countNodes(root.children[i]);
            }
        }
        return count + 1;
    }

    public static String ans = "";
    public static void longestWord(Node root, StringBuilder temp) {
        if(root == null) {  //this case will never hit
            return;
        }
        for(int i=0; i<26; i++) {
            if(root.children[i] != null && root.children[i].eow == true) {
                char ch = (char)(i+'a');
                temp.append(ch);
                if(temp.length() > ans.length()) {
                    ans = temp.toString();
                }

                longestWord(root.children[i], temp);
                temp.deleteCharAt(temp.length()-1);  //backtrack step (special function to delete last char in StringBuilder)
            }
        }
    }

    public static void main(String args[]) {
        System.out.println("Hello Tries ");

        String words[] = {"the", "a", "there", "their", "any", "thee"};

        // for(int i=0; i<words.length; i++) {  //inserting words in a Trie
        //     insert(words[i]);
        // }

        // System.out.println(search("any"));   //search in a Trie
        // System.out.println(search("an"));
        // System.out.println();




        /*(Word Break Problem)
        Given an input String and a dictionary of words, find out if the input string can be broken into a space-separated
        sequence of dictionary words.
        words[]={"i", "like", "sam", "samsung", "mobile", "ice"}
        key = "ilikesamsung" -----> return  true   */
        String arr[] = {"i", "like", "sam", "samsung", "mobile", "ice"};
        String key = "ilikesamsung";

        // for(int i=0; i<arr.length; i++) {
        //     insert(arr[i]);
        // }
        // System.out.println(wordBreak(key));
        // System.out.println();





        /*(Prefix Problem)
        Find the shortest unique prefix for every word in a given list.
        Assume no word is prefix of another.
        arr[]={"zebra", "dog", "duck", "dove"} ||  ans ={"z", "dog", "du", "dov"} */


        //solution of above problem requires modified Node class, insert and search function. so we will create separate
        //file for the solution  file name = Trie_PrefixProblem.




        /*(StartsWith Problem)
        Create a function boolean startsWith(String prefix) for a trie. Return true if there is a previously inserted
        string word that has the prefix, and false otherwise.
        words[]= {"apple", "app", "mango", "man", "woman"}
        prefix="app"-----> return true
        prefix="moon"----->return false
        prefix="man"----->return true */
        String word[] = {"apple", "app", "mango", "man", "woman"};
        String prefix1 = "app";
        String prefix2 = "moon";
        String prefix3 = "man";

        // for(int i=0; i<word.length; i++) {
        //     insert(word[i]);
        // }
        // System.out.println(startsWith(prefix1));
        // System.out.println(startsWith(prefix2));
        // System.out.println(startsWith(prefix3));
        // System.out.println();




        /*(Count Unique Substrings)
        Given a String of length n of lowercase alphabet characters, we need to count total number of distinct substrings
        of this string.
        str = "ababa"  || ans = 10
        str = "apple"   || ans = 15 */
        String str = "ababa";
        String str2 = "apple";
        // for(int i=0; i<str.length(); i++) {
        //     String suffix = str.substring(i);
        //     insert(suffix);
        // }
        // System.out.println(countNodes(root));





        /*(Longest word with all prefixes)
        Find the largest String in words such that every prefix of it is also in words.
        words[] = {"a", "banana", "app", "appl", "ap", "apply", "apple"}   || answer is both apple and apply(
        we will return answer as apple because it is lexicographically smaller) */
        String words2[] = {"a", "banana", "app", "appl", "ap", "apply", "apple"};
        for(String s : words2) {
            insert(s);
        }
        longestWord(root, new StringBuilder(""));
        System.out.println(ans);



    }
}