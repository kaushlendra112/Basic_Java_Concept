import java.util.Scanner; //import Scanner class

public class input {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in); //Create an object scan

        System.out.print("Enter Your Name : ");
        String name = scan.next(); //Only first word

        //nextLine();  //for whole line
        //nextInt(); //Taking input int data type
        //nextFloat(); //for Float data type

        System.out.print("Name : ");
        System.out.println(name); 
    }
}
