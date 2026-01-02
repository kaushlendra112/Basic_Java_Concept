class A{
    public void show(){
        System.out.println("show in A");
    }
}

class B extends A{
    public void show(){
        System.out.println("show in B");
    }
}

public class Overriding {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}
