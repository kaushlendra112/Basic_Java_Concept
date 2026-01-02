class A{ //super class
    public A(){
        System.out.println("inside A");
    }

    public A(int i){
        System.out.println("inside A i");
    }
}

class B extends A{ //sub class
    public B(){
        // super(); => By default call
        System.out.println("inside B");
    }

    public B(int i){
        // super(); => By default call
        super(i);
        System.out.println("inside B i");
    }
}


public class SuperMethod {
    public static void main(String[] args) {
        // B obj = new B();

        B obj2 = new B(5);
    }
}
