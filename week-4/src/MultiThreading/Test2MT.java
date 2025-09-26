package MultiThreading;

public class Test2MT {
    public static void main(String[] args) {
        Thread t1 = new Thread();
        t1.start(); //points to default

        Employee employee = new Employee();
        employee.start();

        Manager manager = new Manager();
        manager.start();

        Student student = new Student("Abhi");
        student.start();
    }
}

// 1 type of creating thread
class Employee extends Thread{
    @Override
    public void run(){
        System.out.println("Employee thread is running");
    }
}

class Manager extends Thread{
    @Override
    public void run(){
        System.out.println("Manager thread is running");
    }
}

//giving a name for thread!!, we can't define thread ID
class Student extends Thread{

    public Student(String tName){
        super(tName);
    }
    @Override
    public void run(){
        System.out.println("StudentComparable thread is running, Thread name :"+Thread.currentThread().getName()+"Thread ID: "+ Thread.currentThread().getId());
    }
}