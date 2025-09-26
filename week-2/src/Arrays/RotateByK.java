package Arrays;

import java.util.Arrays;

public class RotateByK {
    public static void main(String[] args) {
        int[] arr = {5,6,7,8,9,10,11,12,13,14,15};
        brute(arr,2);
        brutegpt(arr,2);
        optimal(arr,2);
    }
    //own
    static void brute(int[] arr,int k){
        int n = arr.length;
        k = k%n;
        int K = k;
        int[] temp = new int[n];
        int j=0;
        for (int i = n-k; i < n; i++) {
            temp[j++] = arr[i];
        }
        for (int i = 0; i < arr.length-K; i++) {
            temp[k++] = arr[i];
        }
        System.out.println(Arrays.toString(temp));
    }

    static void brutegpt(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        int[] temp = new int[n];
        int j = 0;

        for (int i = k; i < n; i++) {
            temp[j++] = arr[i];
        }

        for (int i = 0; i < k; i++) {
            temp[j++] = arr[i];
        }

        System.out.println(Arrays.toString(temp));
    }

    static void optimal(int[] arr,int k){
        reverse(arr,0,k-1);
        reverse(arr,k,arr.length-1);
        reverse(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    static void reverse(int[] arr, int start, int end){
        while(start<=end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

}
