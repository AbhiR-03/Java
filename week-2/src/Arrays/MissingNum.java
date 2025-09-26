package Arrays;

public class MissingNum {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,6};
        System.out.println(brute(arr));
        System.out.println(optimal(arr));
    }

    static int brute(int[] arr) {
        for (int i = 1; i <= arr.length; i++) {
            boolean flag = false;
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == i) {
                    flag = true;
                    break;
                }
            }
            if (!flag)
                return i;
        }
        return -1;
    }

//    static int brutal(int[] arr) {
//        int j = 1;
//        for (int i = 1; i <= arr.length; i++) {
//            j++;
//            if (arr[i] != j)
//                return arr[i]-1;
//        }
//        return -1;
//    }

    static int optimal(int[] arr){
        int n = arr.length;
        int sum = (n * (n+1)) / 2;
        int arrSum = 0;
        for (int i = 0; i < arr.length-1; i++) {
            arrSum+=arr[i];
        }
        return sum - arrSum;
    }



}
