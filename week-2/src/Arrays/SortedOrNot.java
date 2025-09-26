package Arrays;

public class SortedOrNot {
    public static void main(String[] args) {
        int[] arr = {1,2,31,4,5};
        System.out.println(brute(arr));
    }

    static boolean brute(int[] arr){
        for (int i = 0; i < arr.length -1; i++) {
            if(arr[i+1] < arr[i])
                return false;
        }
        return true;
    }

}
