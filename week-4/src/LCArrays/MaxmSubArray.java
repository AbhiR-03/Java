package LCArrays;

public class MaxmSubArray {
    public static void main(String[] args) {
        int[] arr1 = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(Brute(arr1));
        int[] arr2 = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(Better(arr2));
        System.out.println(Optimal(arr1));
    }

    static int Brute(int[] arr){ //3-Loops
        int maxi = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int sum = 0;
                for (int k = i; k < j; k++) {
                    sum+=arr[k];
                }
                maxi = Math.max(sum,maxi);
            }
        }
        return maxi;
    }

     static int Better(int[] arr){ //2 -Loops
        int maxi = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum+=arr[j];
                maxi = Math.max(sum,maxi);
            }
        }
        return maxi;
    }

    //kadane's algo
    static int Optimal(int[] arr){ //2 -Loops
        int maxi = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            if (sum > maxi)
                maxi = sum;
            if (sum < 0)
                sum = 0;
        }
        return maxi;
    }


}
