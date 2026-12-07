import java.util.Calendar;
import java.util.Date;
public class DateType{
    public static void main(String[] args) {
   Date x = new Date();
   Calendar y = Calendar.getInstance();
   y.setTime(x);
   y.add(Calendar.MONTH,10);
   System.out.println(y.getTime());


   System.out.println(x);
    }

    
}
