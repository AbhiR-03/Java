package BasicMath;

public class findGCD {
    public static void main(String[] args) {
        System.out.println(1%2);
        System.out.println(brute(7,12));
        System.out.println(optimal(7,12));
    }

    public static int brute(int n1,int n2){
        int gcd = 1;
        for (int i = 1; i <= Math.min(n1, n2); i++) {
            if(n1%i==0 && n2%i==0)
                gcd = i;
        }
        return gcd;
    }

    static int optimal(int n1,int n2) {
        while (n1 > 0 && n2 > 0){
            if(n1 > n2)
                n1 = n1%n2;
            else
                n2 = n2%n1;
        }
        if(n1==0)
            return n2;
        else
            return n1;
    }
}
