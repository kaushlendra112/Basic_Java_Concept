//Java Does't supoort multiple inheritance

class A{
    public void show(){

    }
}

class B{
    public void show(){

    }
}

class C extends A, B{ //not alow multiple inheritance

}


public class AmbiguityProb {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}
