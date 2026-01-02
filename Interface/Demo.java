// ** inside interface methods are "public and abstract"
//** inside interface variables are "final and static"

interface Computer{
    int age = 18;
    String area = "Delhi";
    void code();
}

class Laptop implements Computer{
    public void code(){
        System.out.println("Code, Compile, Run");
    }
}

class Desktop implements Computer{
    public void code(){
        System.out.println("Code, Compile, Run : Faster");
    }
}

class Developer{
    public void devApp(Computer C){
        C.code();
    }
}

public class Demo {
    public static void main(String[] args) {
        Computer lap = new Laptop();
        Developer Kaush = new Developer();
        Kaush.devApp(lap);

        Computer desk = new Desktop();
        Developer Abc = new Developer();
        Abc.devApp(desk);
    
        //Computer.area = "Mumbai"; //show error(?) = final
        System.out.println(Computer.age); //can be access by interface name
    }
}


