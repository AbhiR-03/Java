package Hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class CharacterHashing {
    public static void main(String[] args) {
        //lowerCase("abhi");
        //upperCaseAndLowerCase("Checkin everything");
        int[] arr = {1,2,3,1,3,2,12};
        usingHashMap(arr);
    }

    static void lowerCase(String s){
        int[] hash = new int[26];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i) - 'a']++;
        }
        System.out.println(Arrays.toString(hash));
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while(q-- > 0){
            char c = sc.next().charAt(0);
            System.out.println(hash[c - 'a']);
        }
    }

    static void upperCaseAndLowerCase(String s){
        int[] hash = new int[256];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i)]++;
        }
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while(q-- > 0){
            char c = sc.next().charAt(0);
            System.out.println(hash[c]);
        }
    }

    static void usingHashMap(int[] arr){
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int key = arr[i];
            int freq = 0;
            if(map.containsKey(key))
                freq = map.get(key);
            freq++;
            map.put(key,freq);
        }
        //fetch
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while(q-- > 0) {
            int num = sc.nextInt();
            if(map.containsKey(num))
                System.out.println(map.get(num));
            else
                System.out.println(0);
        }
    }

}
