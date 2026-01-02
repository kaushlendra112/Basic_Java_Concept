//Annotation
@FunctionalInterface //may have only one method
interface A {
    void show(); //only declearation ?
}

public class Annotation {
    public static void main(String[] args) {
        // //Anonymous class
        // A obj = new A(){
        //     //defination
        //     public void show(){
        //         System.out.println("in show");
        //     }
        // };
        // obj.show();

        //simplicity by @FunctionalInterface
        //lameda expression, work with only functionalInterface
        A obj = () ->
            {
                System.out.println("in show");
            };
        obj.show();

        //we can also write
        // A obj = () -> System.out.println("in show");
        // obj.show();
    }
}