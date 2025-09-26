package Enums;

public class Shop {
    public static void main(String[] args) {

        enum days{

            MONDAY(1,"Open"), TUESDAY(2,"Open"), WEDNESDAY(3,"Open"), THURSDAY(4), FRIDAY(5), SATURDAY(6), SUNDAY(7);

            int index; //any variables or methods should be created only after Constants.
            String status = "Closed"; //if we don't provide status, 'closed' will be default.

            private days(int index){
                this.index = index;
            }

            private days(String status){
                this.status = status;
            }

            private days(int index,String status){
                this.index = index;
                this.status = status;
            }

        }

        days day = days.WEDNESDAY;
        switch (day) {
            case MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY -> System.out.println("Weekday!! and date is "+day.index+" day and my shop is "+day.status+" today");
            case SUNDAY, SATURDAY -> System.out.println("Weekend!! and date is "+day.index+" day and my shop is "+day.status+" today");
        }

    }
}
