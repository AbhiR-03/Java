package Arrays;

import java.util.Arrays;

public class MoveAllZerosToEnd {
    public static void main(String[] args) {
        int[] arr = {1,2,0,1,0,4,0};
        brute(arr);
        System.out.println(Arrays.toString(optimal(arr)));
    }

    //own
    static void brute(int[] arr){
        int[] temp = new int[arr.length];
        int count=0;
        int j=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0) {
                count++;
                temp[j++] = arr[i];
            }
        }
        for (int i = count; i < temp.length; i++) {
            temp[i] = 0;
        }
        System.out.println(Arrays.toString(temp));
    }

    //also brute using AL.

    static int[] optimal(int[] arr){
        int j = -1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == 0){
                j = i;
                break;
            }
        }
        if(j == -1)
            return arr;
        for (int i = j+1; i < arr.length; i++) {
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        return arr;
    }

}
