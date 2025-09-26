package LambdaExpressions;

public class classA {
    public static void main(String[] args) {

        //way 1 of using interface
        class Audi implements Car{
            @Override
            public void drive() {
                System.out.println("I'm driving AUDI!!!!!");
            }
        }
        Audi audi = new Audi();
        audi.drive();

        //way 2 - anonymous class
        Car benz = new Car() {
            @Override
            public void drive() {
                System.out.println("I'm driving Benz");
            }
        };
        benz.drive();

        // way3- Lambda expression with anonymous function.
        //'()'-FI, '->'-ArrowToken.
        Car ferrari = () -> { System.out.println("Am driving ferrari!!!!"); };
        ferrari.drive();

        Bike bmw = (speed,model) -> System.out.println("I'm riding "+model+" in speed "+speed);
        bmw.ride(90,"BMW");

        //return lambdaExp
        Speedometer speedometer = () -> { int topSpeed = 290; System.out.println("BMW Speed: "+topSpeed); return topSpeed; };
        speedometer.getSpeed();

        Mileage mileage = () -> 28; //no need of return keyword.
        System.out.println(mileage.kiloMeters());
    }
}

@FunctionalInterface
interface Car {
    void drive();
}

@FunctionalInterface
interface Bike{
    void ride(int speed,String model);
}

@FunctionalInterface
interface Speedometer{
    int getSpeed();
}

@FunctionalInterface
interface Mileage{
    int kiloMeters();
}