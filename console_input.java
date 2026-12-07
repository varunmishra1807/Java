public class console_input {
    public static void main(String[] args) {
        System.out.println("enter the user id ");
        String id= System.console().readLine();
        System.out.println("enter the password");
        char[] pwd= System.console().readPassword();
        System.out.println(id);
        System.out.println(new String(pwd));
    }
    
}
