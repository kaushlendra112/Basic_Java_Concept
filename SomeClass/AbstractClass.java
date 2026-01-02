abstract class A{
    abstract void show();
}

public class AbstractClass {
    public static void main(String[] args) {
        //This in not a objcet of an abstract class(?)
        //this obj is for anonymous class
        A obj = new A() {
            public void show(){
                System.out.println("In show..");
            }
        };

        obj.show();
    }
}
