package BasicRecursion;

public class PrintN {
    public static void main(String[] args) {
        display(5);
        displayName(1,3);
    }

    static void display(int n){
        if(n<=0)
            return;
        System.out.println(n+" ");
        display(n-1);
    }

    static void displayName(int i,int n) {
        if (i > n)
            return;
        System.out.println("abhi"+" ");
        displayName(i+1,n);

    }

}
