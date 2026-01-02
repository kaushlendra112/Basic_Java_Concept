public class LemdaExp {
    public static void main(String[] args) {
        //Heare we implement an anynomous class - Runnable 
        Runnable obj1 = new Runnable() {
            public void run(){
                for(int i=1; i<=10; i++){
                    System.out.println("Hi");

                    try{
                        Thread.sleep(10);
                    }catch (InterruptedException e){
                        e.printStackTrace();
                    }
                }
            }
        };

        //Convert Anynomous class into LemdaExpression
        //LemdaExp work whenever we hava "functionalInterface" and Runnable is it.
        Runnable obj2 = () ->
        {
             for(int i=1; i<=10; i++){
                System.out.println("Hello");

                try{
                    Thread.sleep(10);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        };
        
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();    
    }
}
