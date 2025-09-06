package ProgramingLearning;

import java.util.*;

public class arrayConcept {

    //Storing an Array in LIst
    String[] arrList = {"Rahul", "Is", "a", "good", "boy"};
    List<String> newList = Arrays.asList(arrList);

    public static void main(String[] args) {

        int[] inputArray = {1, 2, 0, 1, 1, 2, 2, 2, 0, 0, 2, 1};
        /* sortArray(inputArray);*/
        String[] word = {"geeks", "for", "geeks", "continue", "coding"};
        /*countOfWordInString(word, "geeks", "coding");
        countOfWordInString(word, "for", "coding");
        countOfWordInString(word, "continue", "coding");
        countOfWordInString(word, "coding", "coding");*/
        /* playWithArraysClass();*/
        //bubbleSorting();
        // storeAsList();
        int[] inputArray1 = {1, 2, 3, 4, 5};
        rotateArray(1, inputArray1);
    }

    //Program 2 --> Min distance between words of a sting?
    /*word 1 = "geeks for geeks continue coding"
     * word 1 - geeks
     * words 2 - coding
     * output - 2*/

    //Sort an array of 0's, 1's and 2's /Dutch National Flag problem
    public static void sortArray(int[] arr) {
        //int[] inputArray = {1, 2, 0, 1, 1, 2, 2, 2, 0, 0, 2, 1};
        //int[] outputArray = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2};
        int tempArray[] = new int[arr.length];
        int temp = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                tempArray[temp] = arr[i];
                temp++;
            }
        }
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] == 1) {
                tempArray[temp] = arr[j];
                temp++;
            }
        }

        for (int k = 0; k < arr.length; k++) {
            if (arr[k] == 2) {
                tempArray[temp] = arr[k];
                temp++;
            }
        }
        //printArray(arr);
        printArray(tempArray);
    }

    public static void printArray(int[] arr) {
        for (int j : arr) {
            System.out.print(j + ",");
        }
    }

    /*@author - Rahul Ranjan
     * Parameters -
     * ReturnType -  */
    public static void countOfWordInString(String[] word, String word1, String word2) {
        int size1 = 0, size2 = 0;

        {
            for (int i = 0; i < word.length; i++) {

                if (Objects.equals(word[i], word1)) {
                    size1 = i;
                }
                if (Objects.equals(word[i], word2)) {
                    size2 = i;
                }
            }
            int output = size2 - size1;
            System.out.println("The output is : " + output);

        }
    }

    public static boolean searchElementsInArrayUsingList(int[] arr, int element) {
        // List<Integer> list = Arrays.asList(arr);
        List<int[]> list = Arrays.asList(arr);
        return list.contains(element);
    }

    public static void playWithArraysClass() {
        //int[] intArr = {1,3,5,3,2,5,1,2,0};
        //String[] strArr = {"a","b","c","d"};
        Map<String, Integer> hmap = new HashMap<>();
        hmap.put("Value1", 1);
        hmap.put("value2", 2);
        for (Map.Entry<String, Integer> entryMap : hmap.entrySet()) {
            System.out.println(entryMap.getKey() + " " + entryMap.getValue());
        }
        List<Integer> lst = new ArrayList<>();
        lst.add(1);
        lst.add(2);
        lst.add(5);
        lst.add(0);
        System.out.println(lst);
    }

    public static void bubbleSorting() {
        int[] intArr = {1, 6, 5, 4, 2, 0, 7};
        int temp = 0;
        boolean isSwapped;
        for (int j = 0; j < intArr.length; j++) {
            isSwapped = false;
            for (int i = 0; i < intArr.length - 1; i++) {
                if (intArr[i] > intArr[i + 1]) {
                    temp = intArr[i];
                    intArr[i] = intArr[i + 1];
                    intArr[i + 1] = temp;
                    isSwapped = true;
                }
            }
            if (isSwapped == false) {
                break;
            }
        }
        printArray(intArr);
    }

    public static void storeAsList() {
        //ArrayList
        List<String> arrayLst = new ArrayList<String>();
        {
            arrayLst.add("Rahul");
            arrayLst.add("Test");
            arrayLst.add("Automation");
            arrayLst.add("My");
        }
        System.out.println(arrayLst);
        //LinkedList
        System.out.println("-----------LinkedList---------------");
        List<String> linkedLst = new LinkedList<String>();
        {
            linkedLst.add("Rahul");
            linkedLst.add("Test");
            linkedLst.add("Automation");
            linkedLst.add("My");
        }
        System.out.println(linkedLst);

        //LinkedList
        System.out.println("-----------Vector List---------------");
        List<String> vectorLst = new Vector<String>();
        {
            vectorLst.add("Rahul");
            vectorLst.add("Test");
            vectorLst.add("Automation");
            vectorLst.add("My");
        }
        System.out.println(linkedLst);
    }

    public static void rotateArray(int n, int[] arr) {
        int tempIndex = 0;
        int[] temp = new int[n];
        for(int i = 0; i < n - 1; i++) {
            temp[i] = arr[i];
        }
        for (int i = n; i < arr.length; i++) {
            arr[i - n] = arr[n];
        }
        for (int i = n; i < arr.length; i++) {
            arr[i] = temp[tempIndex];
            tempIndex++;
        }
        printArray(arr);
    }
}

