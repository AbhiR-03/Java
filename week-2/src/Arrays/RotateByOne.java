package Arrays;
import java.util.Arrays;

public class RotateByOne {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        brute(arr);
        brute1(arr);
        better(arr);
    }

    static void brute(int[] arr){
        int[] temp = new int[arr.length];
        for(int i = 1; i < temp.length; i++) {
            temp[i - 1] = arr[i];
        }
        temp[arr.length - 1] = arr[0];
        System.out.println(Arrays.toString(temp));
    }

    static void brute1(int[] arr){
        int[] temp = new int[arr.length];
        if (temp.length - 1 >= 0) System.arraycopy(arr, 1, temp, 0, temp.length - 1);
        temp[arr.length - 1] = arr[0];
        System.out.println(Arrays.toString(temp));
    }

    static void better(int[] arr){
        int temp = arr[0];
        for (int i = 0; i < arr.length-1; i++) {
            arr[i] = arr[i+1];
        }
        arr[arr.length - 1] = temp;
        System.out.println(Arrays.toString(arr));
    }


}
