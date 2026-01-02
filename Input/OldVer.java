import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class OldVer {
    public static void main(String[] args) throws IOException {
        System.out.print("Enter any number : ");
        
        //Method 1
        int n = System.in.read();
        /*
         * This idea throws an exception
         * retrun ASCII value, which we input
         * it read only one char at one time
         * for multiple char(large num) use loop
         */
        System.out.println(n-48);

        
        //Method 2
        InputStreamReader in = new InputStreamReader(System.in); //"in" is an obj of InputStream
        BufferedReader bf = new BufferedReader(in); //it can take input from anywhere (file, network ...)
        int num = Integer.parseInt(bf.readLine()); //bf.readLine return String
        System.out.println(num);
        bf.close();
        /*
         * "bf" is a resource from where we accept input
         * so, it is good idea that closed the resource after using
         * otherwise you'r leeking the resources(data, file)
         */
    }
}
