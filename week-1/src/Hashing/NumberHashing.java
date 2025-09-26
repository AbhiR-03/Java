package Hashing;

import java.util.Arrays;

public class NumberHashing {
    public static void main(String[] args) {
        int[] arr = {1,3,2,1,3};
        Hashing(arr);
    }

    static void Hashing(int[] arr){
        int[] hashArray = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            hashArray[arr[i]] += 1;
        }
        System.out.println(Arrays.toString(hashArray));
    }

}
