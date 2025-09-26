package Searching;

public class LinearSearch {
    public static void main(String[] args) {
        //basic linear searching.
        //solved basics.

        System.out.println(digits2(12345));//5
        int[] nums = {12,345,2,6,2348};
        System.out.println(findNumbers(nums));
    }


    static int findNumbers(int[] arr){
        int count = 0;
        for(int num : arr){
            if(even(num))
                count++;
        }
        return count;
    }

    static boolean even(int num){
        int numberOfDigits = digits(num);
        return numberOfDigits % 2 == 0;
    }

    static int digits(int num){
        if(num < 0)
            num = num * -1;
        if(num == 0)
            return 1;
        int count = 0;
        while(num > 0){
            count++;
            num = num/10;
        }
        return count;
    }

    //n.o of digits in num
    static int digits2(int num){
        return (int)(Math.log10(num))+1;
    }


}
