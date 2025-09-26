package BasicMath;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class PrintAllDivisors {
    public static void main(String[] args) {
        System.out.println(optimal(36));
    }

    //replace with AL
    static LinkedHashSet<Integer> optimal(int n){
        LinkedHashSet<Integer> divisors =  new LinkedHashSet<>();
        int sqrtN = (int)Math.sqrt(n);

        for (int i = 1; i <= sqrtN; i++) {
            if(n%i == 0)
                divisors.add(i);
            if(i!=n / i)
                divisors.add(n/i);
        }
        LinkedHashSet<Integer> lh = new LinkedHashSet<>();
        for(int i=0;i<divisors.toArray().length;i++)
            lh.addAll(divisors);
        return lh;
    }

}