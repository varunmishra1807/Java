import javax.lang.model.util.ElementScanner14;

public class odd_even {
    public static void main(String[] args) {
        int num =5;
        if((num^1) == num+1){
            System.out.println("even");

        }
        else{
            System.out.println("false");
        }
        if((num&1)==0){
            System.out.println("even");

        }
        else{
            System.out.println("false");
        }
        if((num|1)==num+1){
            System.out.println("EVEN ");
        }
        else{
            System.out.println("false");
        }
        System.out.println();;
    }

}
