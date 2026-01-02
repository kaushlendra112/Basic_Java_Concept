//Dynamic Method Dispatch

class A{
    public void show(){
        System.out.println("in A Show");
    }
}

class B extends A {
    public void show(){
        System.out.println("in B Show");
    }
}

class C extends A {
    public void show(){
        System.out.println("in C Show");
    }
}

public class RunTime {
    
    public static void main(String[] args) {
        
        A obj = new A();
        obj.show();

        obj = new B(); //new object created and obj, is pointing(behaving) to B
        obj.show();

        obj = new C(); //new object created and obj, is pointing(behaving) to C
        obj.show();
    }
}
