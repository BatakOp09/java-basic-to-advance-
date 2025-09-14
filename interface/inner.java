//inner = member, static, Anonymous

class a{
    public void display(){
        System.out.println("inside display");

    }
    static class b{
        int num =45;
        public void show(){
            System.out.println("inside show");
        }
    }
}

public class inner {
    public static void main(String[] args) {
        a obj = new a();
        a.b obj1 = new a.b();
        // a.b gg = obj.new b();
        // System.out.println(gg.num);

        obj.display();
        obj1.show();
        System.out.println(obj1.num);
    }
}
