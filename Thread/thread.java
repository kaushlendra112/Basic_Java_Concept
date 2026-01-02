class A extends Thread {
    public void run(){ //come from Runnable class
        for(int i=1; i<=20; i++){
            System.out.println("Hi");
            //Create thread so that both class run pallearly
            try {
                Thread.sleep(10);
            } 
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class B extends Thread {
    public void run(){ //come from Runnable class
        for(int i=1; i<=20; i++){
            System.out.println("Hello");
            //Create thread so that both class run pallearly
            try {
                Thread.sleep(10);
            } 
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


public class thread{
    public static void main(String[] args) {
        
        A obj1 = new A();
        B obj2 = new B();

        obj1.start(); //come from Thread class which implement Runnable class
        obj2.start(); //come from Thread class which implement Runnable class
    }
}

/*Thread priority in java =
 *  1 = lowest priority
 * 10 = highest priority
 */