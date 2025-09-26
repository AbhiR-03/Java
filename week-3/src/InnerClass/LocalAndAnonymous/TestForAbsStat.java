package InnerClass.LocalAndAnonymous;

public class TestForAbsStat {
    public static void main(String[] args) {
        AbstractClass ac = new AbstractClass() {
            @Override
            public void print() {
                System.out.println("I'm in AIC been using by AbstractClass");
            }
        };
        ac.show();
        ac.print();
    }

    class class1 extends AbstractClass{
        //i want to only use the print() method in AbstractClass
        //but creating another class extending is waste of resources and time.
        //so we create anonymous class, no one can see and no can use it, it's one time creation only.
        @Override
        public void print(){

        }
    }
}
