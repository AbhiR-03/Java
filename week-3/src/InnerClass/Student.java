package InnerClass;

public abstract class Student {

    public void takeAttendance(){
        System.out.println("takeAttendance called");
    }
    public int getMarks(){
        return 85;
    }

    public abstract void giveExam();
}
