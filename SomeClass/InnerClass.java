class A{
    int num;
    
    public void show(){
        System.out.println("in show...");
    }

    // class B{
    //     public void config(){
    //         System.out.println("in Config...");
    //     }
    // }

    //if inner class is static (we can only make inner class as "static")*
    static class B{
        public void config(){
            System.out.println("in Config...");
        }
    }

}


public class InnerClass {
    public static void main(String[] args) {
        //outer class obj
        A obj = new A();
        obj.show();

        //when class B is "default" member class
        // A.B obj1 = obj.new B();

        //if B is "static"
        A.B obj1 = new A.B();
        obj1.config();
    }
}
