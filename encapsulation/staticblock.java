public class staticblock {
    public static void main(String args[]){
        System.out.println("main method");
    }

    static int a;
    static{
        a=10;
        System.out.println(a);
        System.out.println("static block");
    }
}
