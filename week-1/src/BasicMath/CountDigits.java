package BasicMath;

public class CountDigits {
    public static void main(String[] args) {
        brute(12345);
        optimal(12345);
    }

    static void brute(int n){
        int c=0;
        while(n>0){
            c++;
            n = n/10;
        }
        System.out.println(c);
    }

    static void optimal(int n){
        int c = (int) (Math.log10(n) + 1);
        System.out.println(c);
    }
}
