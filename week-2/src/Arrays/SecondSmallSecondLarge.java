package Arrays;

public class SecondSmallSecondLarge {
    public static void main(String[] args) {
        int[] arr = {5,2,1,7,4,7};
        better(arr);
        optimal(arr);
    }

    //brute - sort (only applicable if duplicates aren't there)

    static void better(int[] arr){
        int small = arr[0];
        int large = arr[arr.length-1];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < small)
                small = arr[i];
            else if(arr[i] > large)
                large = arr[i];
        }
        System.out.println("small:"+ small +" "+"large:"+ large);
        int secondsmall = Integer.MAX_VALUE;
        int secondlarge = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < secondsmall && arr[i]!= small)
                secondsmall = arr[i];
            if(arr[i] > secondlarge&& arr[i]!= large)
                secondlarge = arr[i];
        }
        System.out.println("secondsmall:"+ secondsmall +" secondlarge:"+ secondlarge);
    }

    static void optimal(int[] arr){
        System.out.println(second_small(arr));
        System.out.println(second_large(arr));
    }

    static int second_small(int[] arr){
        if(arr.length < 2)
            return -1;
        int small = Integer.MAX_VALUE;
        int second_small = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < small){
                second_small = small;
                small = arr[i];
            }
            else if(arr[i] < second_small && arr[i]!=small){
                second_small = arr[i];
            }
        }
        return second_small;
    }

    static int second_large(int[] arr){
        if(arr.length < 2)
            return -1;
        int large = Integer.MIN_VALUE;
        int second_large = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > large){
                second_large = large;
                large = arr[i];
            }
            else if(arr[i] > second_large && arr[i]!=large){
                second_large = arr[i];
            }
        }
        return second_large;
    }

}