package ProgramingLearning;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class stringConcept {


    public static void main(String[] args) {

        //learnMap();
        //learnString();
        String str = "madam222";
        String str11 = "tomorrow";
        int[] array = {5, 2, 1, 7, 4, 8, 9, 11, 23, 4, 5, 6, 7, 8, 1, 9};
        int[] array1 = {};
        int[] arr = {12, 41, 42, 45, 43};
        //findMinimumValueInArray(array);
        //findMinimumValueInArray(array1);
        //sortAnArrayUsingLoop(array);
        //sortAnArray(array);
        //reverseAnArray(array);
        //palindromeString(str);
        //secondLargestElementInArray(arr);
        // stringPlayAndReplace(str11, 'o' , '$');
        stringMagic(str11, 'o', "$");
    }

    public static void learnString() {
        String iStr = "My name is Rahul";
        StringBuilder strB = new StringBuilder(iStr);
        // System.out.println(strB.reverse());
        System.out.println(strB.append(1));
        System.out.println(strB.replace(1, 2, "x"));

        System.out.println(iStr.substring(1));
        System.out.println(iStr.substring(0));
        //System.out.println(iStr.substring(2));
        System.out.println("------------------");
        System.out.println(iStr.substring(1, 3));
        System.out.println(iStr.substring(1, 4));
        System.out.println(iStr.subSequence(1, 4));
        System.out.println(iStr.replace("XX", "MM"));
    }


    public static void learnMap() {
        HashMap<String, String> hmap = new HashMap<String, String>();
        {
            hmap.put("Name", "Rahul");
            hmap.put("Age", "25");
            hmap.put("city", "Bangalore");
            System.out.println(hmap);

            //Iterating through Maps for a better output
            //Step 1 - Using entrySet

            for (Map.Entry<String, String> hmapEntry : hmap.entrySet()) {
                System.out.println(hmapEntry.getKey() + " : " + hmapEntry.getValue());
                System.out.println(hmapEntry.getValue());
                System.out.println(hmapEntry.getKey());
            }

            System.out.println("------------------------");

            // 2nd Method : using keySet()
            for (String hmapKey : hmap.keySet()) {
                System.out.println(hmapKey);
            }

            for (String hmapValues : hmap.values()) {
                System.out.println(hmapValues);
            }

        }
    }


    public static void findMinimumValueInArray(int[] arr) {
        if (arr == null || arr.length == 0)
            throw new IllegalArgumentException("Invalid Input");
        System.out.println("Invalid Input");
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("The minimum value in the array is : " + min);
    }

    public static void sortAnArrayUsingLoop(int[] array) {
        int temp = 0;
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    temp = array[j];
                    array[j] = array[i];
                    array[i] = temp;
                }
            }
        }
        printAnArray(array);
    }

    public static void sortAnArray(int[] arr) {
        Arrays.sort(arr);
        printAnArray(arr);
        //System.out.print(arr);
    }

    public static void printAnArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ",");
        }
    }

    public static void reverseAnArray(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + ",");
        }

    }

    public static boolean palindromeString(String str) {
        char[] str1 = str.toCharArray();
        int start = 0;
        int end = str1.length - 1;

        while (start < end) {
            if (str1[start] != str1[end]) {
                return false;
            } else {
                //System.out.println("Its not a palindrome String") ;
                //return false;
                start++;
                end--;
            }
        }
        return true;
    }

    public static void secondLargestElementInArray(int[] arr) {
        int[] ar1r = {12, 41, 42, 45, 43};
        //logic explained
        //first = 0, Second = 0
        //12>0 - Yes [first = 12 , second = 0]
        //41>12 - Yes [first = 41 , second = 12]
        //42>41 - Yes  [first = 42 , second = 41 ]
        //45>42 - Yes [first = 45 , second = 42]
        //43>45 - No [first = , second = ]
        // 43 > 42
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > first) {
                second = first;
                first = arr[i];
            } else if (arr[i] > second || arr[i] != first) {
                second = arr[i];

            }
        }
        System.out.println(second);
        System.out.println(first);
    }

    public static void stringPlayAndReplace(String str, char findChar, char replaceChar) {
        //String inputStr = "tomorrow";
        //String outputStr = "t$m$rr$w";

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == findChar) {
                sb.append(replaceChar);
            } else {
                sb.append(str.charAt(i));
            }
        }
        System.out.println("New String is : " + sb.toString());
    }

    public static void stringMagic(String str, Character findChar, String replaceChar) {
        //String str11 = "tomorrow";
        //String finalStr22 = "t$m$$rr$$$w";
        int count = 0;
        String toReplace = "";
        StringBuffer strBuilder = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char c = str.toLowerCase().charAt(i);
            if (c == Character.toLowerCase(findChar)) {
                count = count + 1;
                toReplace = countReplaceString(replaceChar, count);
                {
                    strBuilder = strBuilder.append(toReplace);
                }
            } else {
                strBuilder = strBuilder.append(c);
            }
        }
        System.out.println("New String is : " + strBuilder.toString());
    }

    public static String countReplaceString(String replaceChar, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= count; i++) {
            sb = sb.append(replaceChar);
        }
        return sb.toString();
    }

}





