package BasicMath;

public class ReverseNumber {
    public static void main(String[] args) {
        optimal(123);
    }

    static void optimal(int n){
        int revNum = 0;
        while(n > 0){
            int ld = n%10; //getslast digit
            revNum = (revNum*10) + ld;
            n = n/10; //removes last digit
        }
        System.out.println(revNum);
    }

}
