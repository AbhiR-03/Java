package LCArray;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {3,3};
        int target = 6;
        System.out.println(Arrays.toString(brute(arr, target)));
        System.out.println(Arrays.toString(optimal(arr,target)));
    }

    static int[] brute(int[] arr, int target){
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i] + arr[j] == target)
                    return new int[]{i,j};
            }
        }
        return new int[]{-1,-1};
    }

    static int[] optimal(int[] arr, int target){
        HashMap<Integer,Integer> hashMap = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int comp = target - arr[i];
            if(hashMap.containsKey(comp))
                return new int[]{hashMap.get(comp),i};
            hashMap.put(arr[i],i);
        }
        return new int[]{};
    }


}
