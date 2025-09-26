package InnerClass;
//IMP
public class Outer {
    private int id = 12;
    public static void main(String[] args) {

    //To create obj of inner class - steps
    // create outer class obj
    // using outer class obj we've to create inner class obj

        Outer outer = new Outer();
        Inner inner =  outer.new Inner();
        inner.show();
                //OR
        Inner inner1 = new Outer().new Inner();
        inner1.show();

        System.out.println(inner.getId());
    }

    class Inner{

        public void show(){
            System.out.println("I'm inner class!!");
        }

        public int getId(){
            return id;
        }

    }

}
