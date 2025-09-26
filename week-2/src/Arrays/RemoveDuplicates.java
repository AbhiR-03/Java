package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {0,0,1,1,1,2,2,3,3,4};
        brute(arr);
        better(arr);
        optimal(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void brute(int[] arr){
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        System.out.println(set);
    }

    static void better(int[] arr){
        ArrayList<Integer> al = new ArrayList<>();
        al.add(arr[0]);
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[j]!=arr[i]) {
                    al.add(arr[j]);
                    i = j;
                    j = j+1;
                }
                else{
                    j = j+1;
                }
            }
        }
        System.out.println(al);
    }

    static void optimal(int[] arr){
        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            if(arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }
    }

}
