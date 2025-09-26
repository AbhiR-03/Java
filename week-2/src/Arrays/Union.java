package Arrays;

import java.util.ArrayList;
import java.util.HashSet;

public class Union {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
        brute(arr1,arr2,10,7);
    }

    static void brute(int[] arr1,int[] arr2,int n,int m){
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> union = new ArrayList<>();
        for (int i = 0; i < n; i++)
            set.add(arr1[i]);
        for (int j = 0; j < m; j++)
            set.add(arr2[j]);
        for(int it:set)
            union.add(it);
        System.out.println(union);
    }


}
