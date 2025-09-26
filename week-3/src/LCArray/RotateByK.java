package LCArray;

import java.util.Arrays;

public class RotateByK {
    public static void main(String[] args) {
        rotate(new int[]{1,2,3,4,5,6,7},5);
    }

    static void rotate(int[] nums,int k){
        int n = nums.length;
        k = k % n;

        int[] temp = new int[n];
        int j = 0;

        for (int i = n - k; i < n; i++) {
            temp[j++] = nums[i];
        }

        for (int i = 0; i < n - k; i++) {
            temp[j++] = nums[i];
        }
        //instead of Arrays.toString() do this!!
        for (int i = 0; i < n; i++) {
            nums[i] = temp[i];
        }
    }

}
