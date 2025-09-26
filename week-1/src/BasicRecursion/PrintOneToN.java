package BasicRecursion;

public class PrintOneToN {
    public static void main(String[] args) {
        print(1,5);
        printNtoOne(1,5);
    }

    static void print(int i,int n){
        if(i>n)
            return;
        System.out.println(i);
        print(i+1,n);
    }

    static void printNtoOne(int i,int n){
        if(i>n)
            return;
        print(i+1,n);
        System.out.println(i);
    }

}
