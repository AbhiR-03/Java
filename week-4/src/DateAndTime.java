import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateAndTime {
    public static void main(String[] args) {
        localDate();
        localTime();
        localDateTime();
        instant();
        periodAndDuration();
        dateFormatter();
    }

    static void localDate(){
        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(1998, 9, 24);
        System.out.println(today);
        System.out.println(birthday);
    }

    static void localTime(){
        LocalTime now = LocalTime.now();
        LocalTime fixed = LocalTime.of(14, 30);
        System.out.println(now);
        System.out.println(fixed);
    }

    static void localDateTime(){
        LocalDateTime dt = LocalDateTime.now();
        System.out.println(dt);
    }

    static void instant(){
        Instant instant = Instant.now();
        System.out.println(instant); // 2025-09-24T12:15:12.123Z
    }

    static void periodAndDuration(){
        LocalDate start = LocalDate.of(2020, 1, 1);
        LocalDate end = LocalDate.now();

        Period period = Period.between(start, end);
        System.out.println(period.getYears() + " years " + period.getMonths() + " months");

        Duration duration = Duration.between(LocalTime.NOON, LocalTime.MIDNIGHT);
        System.out.println(duration.toHours()); // 12
    }

    static void dateFormatter(){
        LocalDate date = LocalDate.now();
        String formatted = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(formatted); // 24/09/2025
    }

}
