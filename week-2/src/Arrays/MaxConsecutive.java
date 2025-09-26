package Arrays;

public class MaxConsecutive {
    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 1, 0, 1};
        System.out.println(brute(arr));
    }
    static int brute(int[] arr){
        int count = 0;
        int c = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==1)
                count++;
            else if(arr[i]==0) {
                c = count;
                count = 0;
            }
        }
        return Math.max(c,count);
    }

}
