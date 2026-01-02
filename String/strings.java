import java.util.Scanner;

public class strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //String are imutable (no change)
        System.out.print("Enter First Name : ");
        String FirstName = sc.next();
        System.out.print("Enter Last Name : ");
        String LastName = sc.next();

        //Concatenation
        String Name = FirstName + " " + LastName;
        System.out.print("Full Name is : ");
        for(int i=0; i<Name.length(); i++){
            System.out.print(Name.charAt(i)); //charAt(i) , Name[i]
        }
        System.out.println();

        //compareTo
        int a = FirstName.compareTo(LastName);
        //a > 0 if first > last
        //a < 0 if first < last
        //a = 0 if first = last

        //SubString , last idx not include
        System.out.println(Name.substring(0, 6));
    }
}
