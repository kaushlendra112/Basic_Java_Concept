class Counter{
    int count;
    public synchronized void increment(){
        //synchronized = both obj. can't call summultanously
        count++;
    }
}

public class AtmUse {
    public static void main(String[] args) throws InterruptedException {

        Counter c = new Counter();

        Runnable obj1 = () ->
        {
             for(int i=1; i<=10; i++){
                c.increment();
            }
        };
        Runnable obj2 = () ->
        {
             for(int i=1; i<=10; i++){
                c.increment();
            }
        };
        
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        //main() thread is wait till both are not complete and join
        t1.join(); //come from throws InterruptedException
        t1.join(); //come from throws InterruptedException

        System.out.println(c.count);
    }  
}
