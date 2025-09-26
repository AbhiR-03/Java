package POJO;
// for pojo
public class One {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.setId(12); //private property that's why using getID and setID
        System.out.println(e1.getId());
        e1.name = "abhi";
        e1.salary = 120000;
        System.out.println(e1.name);
        System.out.println(e1.salary);
    }
}
