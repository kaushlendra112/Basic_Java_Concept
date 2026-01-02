class Emp{
    int salary;
    int age;
    static String ceo;

    public Emp(){
        salary = 25000;
        age = 22;
        System.out.println("inside Construcktor");
    }

    //Load first in the heap
    //Load only once
    static{
        ceo = "Abc";
        System.out.println("Inside static");
    }
}

public class StaticKeyWord {
    public static void main(String[] args) {
        Emp e1 = new Emp();
        Emp e2 = new Emp();
    }
}
