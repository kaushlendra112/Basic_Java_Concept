interface A{
    void show();
    void config();
}

interface B{
    void run();
}

interface C extends B{

}

class Child implements C, A{
    public void show(){
        System.out.println("In Show..");
    }

    public void config(){
        System.out.println("Config..");
    }

    public void run(){
        System.out.println("Running..");
    }
}
public class Multiple {
    public static void main(String[] args) {
        A obj;
        obj = new Child();
        obj.show();
        obj.config();

        C obj1 = new Child();
        obj1.run();
    }
}
