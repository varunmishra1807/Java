public class Command_Line_Arg {
    public static void main(String[] args) {
        // String var = args[0];
        // String var1 = args[1];
        // System.out.println(var + var1);
//         if(args.length==2){

//         int x= Integer.parseInt(args[0]);
//         int y= Integer.parseInt(args[1]);
//         System.out.println(x+y);
//         }
//         else {
//             System.out.println("False");
//         }
int sum=0;
for (int i = 0; i<args.length; i++){
    sum = sum + Integer.parseInt(args[i]);
}
System.out.println(sum);
 }
}