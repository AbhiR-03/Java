package OOPs;

public class Dog {

    String name = "Anji";
    int age = 20;
    int weight = 30;

    public static void main(String[] args) {
        Dog dog = new Dog();
        System.out.println(dog.age);
        System.out.println(dog.name);
        System.out.println(dog.weight+12);

        Test test = new Test();
        System.out.println(test.add());
        System.out.println(test.i);
    }

}
