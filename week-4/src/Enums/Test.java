package Enums;

public class Test {
    public static void main(String[] args) {

        enum days{
            MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;

            private days(){
                System.out.println("calling constructor");
            }

            private void time() {
                System.out.println("what's the day");
            }

        }

        days day = days.SUNDAY;
        if(day == days.SATURDAY || day == days.SUNDAY)
            System.out.println("Weekend!!");
        else
            System.out.println("Weekday!!");

        switch (day) {
            case MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY -> System.out.println("Weekday!!");
            case SUNDAY, SATURDAY -> System.out.println("Weekend");
        }

    }
}
