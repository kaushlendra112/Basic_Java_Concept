class A{
    //class not handle exception it throws to its caller
    public void show() throws ClassNotFoundException {
        Class.forName("Calc");
    }
}
public class Ducking {
    static{
        System.out.println("Class Loaded");
    }

    public static void main(String[] args) {
        A obj = new A();
        try {
            obj.show();
        } catch (ClassNotFoundException e) {
            //print in hierarchycal order
            e.printStackTrace();
        } 
    }
}
