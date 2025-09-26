package BasicRecursion;

public class SumOfN {
    public static void main(String[] args) {
        sum(5,0);
    }

    static void sum(int n,int Tsum){
        if(n<=0){
            System.out.println(Tsum);
            return;
        }
        Tsum=Tsum+n;
        sum(n-1,Tsum);
    }
}
