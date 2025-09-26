package OOPs;
public class Test {
//object
    int i=1;
    int j=2;
    int k;

    public Test(){
        i = 69;
        j = 69;
    }

    public Test(int i,int j,int k){
        this.i = i;
        this.j = j;
        this.k = k;
    }

    public Test(int i,int j){
        this.i = i;
        this.j = j;
    }

    public int add(){
        return i+j+k;
    }

    public static void main(String[] args) {
        Test t1 = new Test();
        Test t2 = new Test(1,2,3);
        Test t3 = new Test(10,1);
        Test t4 = new Test(5,6,0);


        System.out.println(t1.hashCode());
        System.out.println(t2.hashCode());
        System.out.println(t1.add());
        System.out.println(t2.add());
        System.out.println(t3.add());
        System.out.println(t4.add());
        System.out.println(t3==t4); //different objects and address
        System.out.println(t3.equals(t4));
        System.out.println(t1.i);
    }
}
