class cal{
    int a;

    public int add(int n1, int n2){
        
        int r= n1+n2;
        return r;

    }
}



public class classes {
    public static void main(String[] args) {
        int i=5;
        int j=9;
        cal c= new cal();

       int r= c.add(i,j);
       System.out.println(r);
    }
}
