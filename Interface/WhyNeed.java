abstract class Computer{
    public abstract void code();
}

class Laptop extends Computer{
    public void code(){
        System.out.println("Code, Compile, Run");
    }
}

class Desktop extends Computer{
    public void code(){
        System.out.println("Code, Compile, Run : Faster");
    }
}

class Developer{
    public void devApp(Computer C){
        C.code();
    }
}

public class WhyNeed {
    public static void main(String[] args) {
        Computer lap = new Laptop();
        Developer Kaush = new Developer();
        Kaush.devApp(lap);

        Computer desk = new Desktop();
        Developer Abc = new Developer();
        Abc.devApp(desk);
    }
}
