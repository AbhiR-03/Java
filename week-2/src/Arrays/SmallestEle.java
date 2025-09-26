package Arrays;

public class SmallestEle {
    public static void main(String[] args) {
        int[] arr = {2,1,4,7,7,5,0,-4};
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] <= min)
                min = arr[i];
        }
        System.out.println(min);
    }
}
