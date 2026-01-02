package TypeDownUpCasting;
public class A{
    public void show(){
        System.out.println("Show in A");
    }
}

public class B extends A{
    public void show(){
        System.out.println("Show in B");
    }
}

public class DownUpCasting { 
    public static void main(String[] args) {
        
        A obj = new B();
        //A obj = (A) new B() //UpCasting (child to parent)
        obj.show();

        B obj1 = (B) new A(); //DownCasting
        //B obj1 = new A(); //show error
        obj1.show();
    }
}
