public class hello {
    public static void main(StringDemo[] args) {
    //    int x=19;
    //     System.out.println(x+20);
    //    System.out.println(x );
    // }
    StringBuffer y= new StringBuffer("Varun");
    StringBuffer x = y;
    y.append("Mishra");
    x.remove("ru");
    System.out.println(x);
    }

}
