package InnerClass;

//outer class
public class Test {
    private int id = 10;
    public static void main(String[] args) {
        VariableTesting variableTesting = new Test().new VariableTesting();
        variableTesting.printId();
        Checking checking = new Test().new Checking();
        checking.check(); //non-abstract method
        checking.giveExam(); //abstract method
        CheckingAgain checkingAgain = new Test().new CheckingAgain();
        System.out.println(checkingAgain.getEmployeeID());
        checkingAgain.calculateSalary();
    }

    class VariableTesting{
        private int id = 20;
        public void printId(){
            int id = 30;
            //when variables are duplicated we can use this way.
            System.out.println(id); //access from local scope first
            System.out.println(this.id); //access from class level --inner class variable
            System.out.println(Test.this.id); //access from outer class (className.this.var)
        }

    }


    //inner class
    public class Testing {
        public void show(){       //we're able to access private data in inner-class
            System.out.println(id);
        }
        public void add(){
            Testing testing = new Testing();
            testing.show();
            testing.add();
        }
    }

    //checking if we can extend outer class from inner class
    class Checking extends Student{
        public void check(){
            System.out.println(getMarks()); //gets marks from student.
        }

        @Override
        public void giveExam() {
            System.out.println("I'm ready to give exam");
        }
    }

    class CheckingAgain implements Employee{
        //checking whether we can implement methods from inner class
        @Override
        public int getEmployeeID() {
            return 21;
        }

        @Override
        public void calculateSalary() {
            System.out.println("21L");
        }
    }

    class CheckingThrice extends CheckingAgain{ //inner class can extend another inner class
        @Override
        public int getEmployeeID(){
            return 32;
        }

    }

}
