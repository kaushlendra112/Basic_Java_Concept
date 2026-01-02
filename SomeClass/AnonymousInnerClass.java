class A{
    public void show(){
        System.out.println("In show..");
    }
}

public class AnonymousInnerClass {
    public static void main(String[] args) {
        //first we create obj then class
        //without using class keyword (Anonymous)
        A obj = new A(){
            public void show(){
                System.out.println("In Anonymous Inner Class show..");
            }
        };

        obj.show();
    }
}
