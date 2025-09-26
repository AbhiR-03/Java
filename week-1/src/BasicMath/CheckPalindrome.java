package BasicMath;

public class CheckPalindrome {
    public static void main(String[] args) {
        System.out.println(optimal(102));
    }

    static boolean optimal(int n){
        int revNum = 0;
        int actNum = n;
        while(n > 0){
            int ld = n%10;
            revNum = (revNum*10)+ld;
            n = n/10;
        }
        return revNum==actNum;
    }

}
