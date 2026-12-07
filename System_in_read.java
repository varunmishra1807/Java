import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.SocketImplFactory;

public class System_in_read{
    public static void main(String[] args) throws IOException {
    //     int x = System.in.read();
    //     System.out.println(x);
    // byte q[]= System.in.readAllBytes();
    // System.out.println(q);

    BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
    System.out.println("Enter the name ");
    String name = br.readLine();
    System.out.println("Enter id;");
    int id= Integer.parseInt(br.readLine());
    System.out.println("name:" + name );
    System.out.println("id is" + id);
    br.close();


    }
    
    
    
}
