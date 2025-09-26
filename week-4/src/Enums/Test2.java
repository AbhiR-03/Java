package Enums;

public class Test2 {
    public static void main(String[] args) {

        enum days{

            MONDAY(1), TUESDAY(2), WEDNESDAY(3), THURSDAY(4), FRIDAY(5), SATURDAY(6), SUNDAY(7);

            int index; //any variables or methods should be created only after Constants.
            private days(){

            }

            private days(int index){
                this.index = index;
            }

        }

        //System.out.println(days.SATURDAY.index);
        days day = days.SUNDAY;
        switch (day) {
            case MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY -> System.out.println("Weekday!!");
            case SUNDAY, SATURDAY -> System.out.println("Weekend!! and date is "+day.index+" day");
        }
    }
}
