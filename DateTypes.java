import java.util.Calendar;
import java.util.Date;
import java.text.DateFormat;

public class DateTypes {
  public static void main(String[] args){
    Date date = new Date();
    System.out.println("Current date: " + date);
    Calendar c = Calendar.getInstance();
    c.setTime(date);
    c.add(Calendar.MONTH, 10); // Add ten months
    System.out.println("Date after adding ten months: " + c.getTime());
    DateFormat df = DateFormat.getDateInstance(DateFormat.SHORT);
    System.out.println("Formatted date: " + df.format(c.getTime()));

}
}
