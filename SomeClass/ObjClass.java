//Every class inheritance(extends) object.class
class Laptop{
    
}

//But when we create toString(), super() is not called
class A{
    public String toString(){
        return "hii";
    }
}

public class ObjClass {
    public static void main(String[] args) {
        Laptop obj1 = new Laptop();
        Laptop obj2 = new Laptop();

        //Same output
        System.out.println(obj1); //Already call toString method in obj.class by super() method
        System.out.println(obj1.toString());
        System.out.println(obj2.toString());

        A objA = new A();
        System.out.println(objA);
        System.out.println(objA.toString());
    }
}