package BasicMath;

public class Amstrong {
    public static void main(String[] args) {
        System.out.println(optimal(371));
    }

    static boolean optimal(int n){
        int sumNum = 0;
        int orgNum = n;
        while(n > 0){
            int ld = n%10;
            sumNum = (ld*ld*ld)+sumNum;
            n = n/10;
        }
        return sumNum==orgNum;
    }
}
