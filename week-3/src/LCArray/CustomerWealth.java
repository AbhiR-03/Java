package LCArray;

public class CustomerWealth {
    public static void main(String[] args) {
        int[][] accounts = {
                {1,2,3},
                {3,2,4}
        };
        System.out.println(maximumWealth(accounts));
    }

    static int maximumWealth(int[][] accounts){
        int sum = Integer.MIN_VALUE;
        for (int i = 0; i < accounts.length; i++) {
            int AccountSum = 0;
            for (int j = 0; j < accounts[i].length; j++) {
                AccountSum += accounts[i][j];
            }
            if(AccountSum > sum)
                sum = AccountSum;
        }
        return sum;
    }

}
