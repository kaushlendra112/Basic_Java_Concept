import TypeDownUpCasting.A;
import TypeDownUpCasting.B;

class A{
    public void show(){
        System.out.println("Hi");
    }
}

//we Can't extends both(A and Thread) symmultanously,
class B extends A implements Runnable{
    public void run(){
        System.out.println("Hello");
    }
}

public class runnable {   
    public static void main(String[] args) {
        /*
            B obj = new B();
            obj.start(); //but start() is come from Thread
            //How to slove Problem?
        */

        //Ans =
        Runnable obj = new B();

        Thread t1 = new Thread(obj);

        t1.start();
    }
}
