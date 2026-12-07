import java.util.Scanner;

public class GreaterNumberThree {
    public static void main(String[] args) {
        Scanner Sc= new Scanner(System.in);
        int x,y,z,a;
        x=Sc.nextInt();
        y=Sc.nextInt();
        z=Sc.nextInt();
        a=Sc.nextInt();
        if((x>y)&(x>z)&(x>a)){
            System.out.println("the greater number is "+x);
        }
        else if ((y>x)&(y>z)&(y>a)) {
            System.out.println("the greater number is "+y);
        } else if((z>x)&(z>y)&(z>a)) {
            System.out.println("the greater number is "+z);
        }
        else{
            System.out.println("the greate rnumber is" + a);
        }
    }
    
}
