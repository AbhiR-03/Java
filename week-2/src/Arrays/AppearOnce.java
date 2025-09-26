package Arrays;

public class AppearOnce {
    public static void main(String[] args) {
        int[] arr = {4, 1, 2, 1, 2};
        System.out.println(brute(arr));
        System.out.println(better(arr));
        System.out.println(optimal(arr));
    }
    
    static int brute(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if(arr[i] == arr[j])
                    count++;
            }
            if(count==1)
                return arr[i];
        }
        return -1;
    }

    static int better(int[] arr){
        //finding max in arr
        int n = arr.length;
        int max = arr[0];
        for (int i = 0; i < n; i++) {
            max = Math.max(max,arr[i]);
        }

        int[] hash = new int[max+1];
        for (int i = 0; i < n; i++) {
            hash[arr[i]]++;
        }
        for (int i = 0; i < n; i++) {
            if(hash[arr[i]]==1)
                return arr[i];
        }
        return -1;
    }

    static int optimal(int[] arr){
        int n = arr.length;
        int xorr = 0;
        for (int i = 0; i < n; i++) {
            xorr = xorr ^ arr[i];
        }
        return xorr;
    }

}
