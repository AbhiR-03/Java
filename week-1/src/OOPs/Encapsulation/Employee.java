package OOPs.Encapsulation;

public class Employee {
    private int EmpId;
    private String name;
    private byte experience;
    private float salary;

    public Employee(){

    }

    public void setEmpId(int EmpId){
        this.EmpId = EmpId;
    }

    public int getEmpId(){
        return EmpId;
    }

    public void setSalary(float salary){
        this.salary = salary;
    }

    public float getSalary(){
        return salary;
    }
}
