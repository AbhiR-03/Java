package Arrays;

import java.util.HashMap;
import java.util.Map;

public class LongestSubArray {  // no negatives and no zeros
    public static void main(String[] args) {
        int[] arr = {-3, 2, 1};
        int K = 6;
        brute(arr,K);
        brute2(arr,K);
        System.out.println(better(arr,K));
        System.out.println(optimal(arr,K));
    }

    //generate all subarrays
    static void brute(int[] arr,int K){     //O(n)^3
        int len = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum = sum+arr[k];
                }
                if(sum==K)
                    len = Math.max(len,j-i+1);
            }
        }
        System.out.println(len);
    }

    static void brute2(int[] arr,int K){ //two loops    O(n)^2    O(1)
        int len = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if(sum==K)
                    len = Math.max(len,j-i+1);
            }
        }
        System.out.println(len);
    }

    //Hashing
    static int better(int[] arr,int K){    //O(logN)    O(n)

        Map<Long,Integer> preSumMap = new HashMap<>();
        long sum = 0;
        int maxLen = 0;
        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if(sum == K)
                maxLen = Math.max(maxLen,i+1);

            long rem = sum - K;

            if(preSumMap.containsKey(rem)){
                int len = i - preSumMap.get(rem);
                maxLen = Math.max(maxLen,len);
            }

            if(!preSumMap.containsKey(sum)){
                preSumMap.put(sum,i);
            }

        }

        return maxLen;
    }

    //2 pointer
    static int optimal(int[] arr,int K){        //O(2n)

        int left = 0;
        int right = 0;
        long sum = arr[0];
        int maxLen = 0;

        while(right < arr.length) {

            while (left <= right && sum > K) {
                sum = sum - arr[left];
                left++;
            }

            if (sum == K)
                maxLen = Math.max(maxLen, right - left + 1);

            right++;

            if (right < arr.length)
                sum = sum + arr[right];
        }
        return maxLen;
    }

}