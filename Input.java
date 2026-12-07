import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        //  System.out.println("enter the id ");
        // int id = sc.nextInt();
        // System.out.println("enter the name ");
        // String name= sc.nextLine();
       
        // System.out.println("enter the city");
        // String city = sc.next();
        // System.out.println(name);
        // System.out.println(id);
        // System.out.println(city);
        // System.out.println("entrt the first number ");
        // int x= sc.nextInt();
        // System.out.println("enter the second number ");
        // int y= sc.nextInt();
        // System.out.println(x+y);
        int count =0;
        Scanner sc= new Scanner("hello! how are you");
        while (sc.hasNext()) {
            // System.out.println(sc.nextLine());
            sc.next();
            count++;

            
        }
        System.out.println(count);

    }
    
}
