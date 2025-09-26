package OOPs.Encapsulation;

public class Student {
    private int rollNumber;
    private String name;
    private boolean isAttended;

    public Student(int rollNumber){
        this.rollNumber = rollNumber;
    }
    public void setStudentAttendance(boolean flag){
        if(!isAttended)
            isAttended = flag;
        System.out.println("Attendance Recorded");
    }

    public boolean getStudentAttendance(){
        return isAttended;
    }
}
