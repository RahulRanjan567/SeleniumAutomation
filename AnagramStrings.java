package ProgramingLearning;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;


public class AnagramStrings {


    public static void main(String[] args) {
        String str1 = "SILENT";
        String str2 = "LISTEN";
        String str3 = "My Name is Rahul";
        // String str2 = "madam";
        // str1.charAt(i);

       /* reverseString(str1, str2);
        anagramString(str1, str2);
        anagramStringUsingHahMap(str1, str2);*/
        /*anagramStringUsingHahMap(str1, str2);*/
        duplicateCharactersInString(str3);
    }

    public static void reverseString(String str1, String str2) {
        //sort String and then compare if they are equal

        char[] ch1 = str1.trim().toCharArray();
        char[] ch2 = str2.trim().toCharArray();
        String rev1 = "";
        String rev2 = "";

        for (int i = ch1.length - 1; i >= 0; i--) {
            rev1 = rev1 + ch1[i];
        }
        System.out.println("Reverse string of : " + rev1);

        for (int j = ch2.length - 1; j >= 0; j--) {
            rev2 = rev2 + ch2[j];
        }
        System.out.println("Reverse string of : " + rev2);
    }

    public static void anagramString(String str1, String str2) {
        char[] char1 = str1.trim().toCharArray();
        char[] char2 = str2.trim().toCharArray();

        Arrays.sort(char1);
        Arrays.sort(char2);
        printAnArray(char1);
        printAnArray(char2);

        String str11 = char1.toString();
        String str22 = char2.toString();
        System.out.print("str11 : " + str11);
        System.out.print("str22 : " + str22);
        if (Arrays.equals(char1, char2)) {
            System.out.println("The given String is an anagram string");
        } else {
            System.out.println("The given String is not an an an an anagram string");
        }

    }


    public static void anagramStringUsingHahMap(String str1, String str2) {
        //Initialize 1 HashMap
        HashMap<Character, Integer> hmap = new HashMap<Character, Integer>();

        //running loop from str1 and storing values in Map
        for (int i = 0; i < str1.length(); i++) {
            if (!hmap.containsKey(str1.charAt(i))) {
                hmap.put(str1.charAt(i), 1);
            } else {
                hmap.put(str1.charAt(i), hmap.get(str1.charAt(i)) + 1);
            }
        }

        //Running loop with 2nd String and decreasing the  value pair if the key is same
        for (int i = 0; i < str2.length(); i++) {
            if (hmap.containsKey(str2.charAt(i))) {
                hmap.put(str2.charAt(i), hmap.get(str2.charAt(i)) - 1);
            } else {
                hmap.put(str2.charAt(i), 1);
            }
        }

        for (Map.Entry<Character, Integer> hentrySet : hmap.entrySet()) {
            System.out.println("getKey : " + hentrySet.getKey() + "and get Value is : " + hentrySet.getValue());
            if (hentrySet.getValue() == 0)
                System.out.print("Anagram String");
            else {
                System.out.print("Not an anagram String");
            }
        }
    }

    public static void printAnArray(char[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ",");
        }
    }

    public static void duplicateCharactersInString(String str) {
        //String str = "My Name is Rahul";
        /*M-1,y-1 N-1 a-2, m-1,e-1*/
        char[] ch = str.trim().toCharArray();
        HashMap<Character, Integer> mapCount = new HashMap<Character, Integer>();
        //for( int i   : ch)
        for (char c : ch) {
            if (!mapCount.containsKey(c)) {
                mapCount.put(c, 1);
            } else {
                mapCount.put(c, mapCount.get(c) + 1);
            }
        }
        /* Print each characters count of the String */
        for (Map.Entry<Character, Integer> entryCount : mapCount.entrySet()) {
            System.out.println(entryCount.getKey() + " : " + entryCount.getValue());
        }
        /* Print only characters count > 1 */
        System.out.println("---------------------------------");
        for (Map.Entry<Character, Integer> entryCount : mapCount.entrySet()) {
            if (entryCount.getValue() > 1) {
                System.out.println(entryCount.getKey() + " : " + entryCount.getValue());
            }
        }

    }


    public static void playWithString() {

    }
}




