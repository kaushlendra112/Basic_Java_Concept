class Calculator{
    public int add(int n1, int n2){
        return n1 + n2;
    }
}

public class sum {
    public static void main(String[] args) {
        Calculator calc = new Calculator(); //first create object of that class
        System.out.println(calc.add(4,5)); //then access its method
    }
}
