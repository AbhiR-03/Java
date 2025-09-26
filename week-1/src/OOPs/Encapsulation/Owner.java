package OOPs.Encapsulation;

public class Owner {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setSalary(12345);
        emp.setEmpId(21);
        System.out.println(emp.getEmpId());
        System.out.println(emp.getSalary());
    }
}
