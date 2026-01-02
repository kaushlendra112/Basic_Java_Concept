abstract class Car{
    abstract void drive(); //already public
    abstract void fly();
    //Car class must be abstract

    public void playMusic(){
        System.out.println("Play Music");
    }
}

abstract class wagonR extends Car{
    public void drive(){
        System.out.println("Driving...");
    }
}

//Concrete class
class UpdatedwagonR extends wagonR{
    public void fly(){
        System.out.println("Flying...");
    }
}
public class ConcreteClass {
    public static void main(String[] args) {
        Car obj = new UpdatedwagonR();
        //we can't create obj of an abstract class
        obj.drive();
        obj.fly();
        obj.playMusic();
    }
}
