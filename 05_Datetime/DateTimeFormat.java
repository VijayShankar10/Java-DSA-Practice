import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTimeFormat {
    public static void main(String[] args) {

        //Getting the Time
        LocalTime myTime = LocalTime.now();
        System.out.println("My Current Time: "+myTime);

        //Getting the Date
        LocalDate myDate = LocalDate.now();
        System.out.println("My Current Date: "+ myDate);

        //Getting both date and time in custome format
        LocalDateTime myDateObj = LocalDateTime.now();
        System.out.println("Before Formatting: "+myDateObj);
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yy HH:mm:ss");

        String formattedDate = myDateObj.format(myFormatObj);
        System.out.println("After Foramtting: "+formattedDate);
    }
}
