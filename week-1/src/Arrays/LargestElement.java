package Arrays;

import java.util.Arrays;

public class LargestElement {
    public static void main(String[] args) {
        int[] arr = {3,5,1,9,23};
        System.out.println(brute(arr));
        System.out.println(brute2(arr));
        System.out.println(optimal(arr,0));
    }

    static int brute(int[] arr){
        Arrays.sort(arr);
        return arr[arr.length-1];
    }

    static int brute2(int[] arr){
        int temp = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > temp)
                temp = arr[i];
        }
        return temp;
    }

    static int optimal(int[] arr,int index){
        if(index == arr.length-1)
            return arr[index];
        int max = optimal(arr,index+1);
        return Math.max(arr[index],max);
    }

}
