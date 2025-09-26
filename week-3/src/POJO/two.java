package POJO;
// for java bean class

public class two {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setId(21);
        System.out.println(s1.getId());
        s1.setName("abhi");
        System.out.println(s1.getName());
        s1.setMarks(17);
        System.out.println(s1.getMarks());
        Student s2 = new Student();

        Student[] students = new Student[] {
                s1,s2
        }; //array of students variable

    }
}
