package BasicMath;

public class CheckPrime {
    public static void main(String[] args) {
        System.out.println(brute(5));
        System.out.println(optimal(5));
    }

    static boolean brute(int n){
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if(n % i == 0)
                count++;
        }
       return count==2;
    }

    static boolean optimal(int n){
        int count = 0;
        for (int i = 1; i <= (int)Math.sqrt(n); i++) {
            if(n%i==0)
                count++;
            if(n/i != i)
                count++;
        }
        return count==2;
    }

}
