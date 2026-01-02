import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class FinallyUse {
    public static void main(String[] args) throws NumberFormatException, IOException {
        // int num = 0;
        // BufferedReader br = null;
        // try{
        //     InputStreamReader in = new InputStreamReader(System.in);
        //     br = new BufferedReader(in);
        //     num = Integer.parseInt(br.readLine());
        //     System.out.println(num);
        // }
        // finally{
        //     br.close();
        // }


        // int num = 0;
        // BufferedReader br = null;
        // try{
        //     br = new BufferedReader(new InputStreamReader(System.in));
        //     num = Integer.parseInt(br.readLine());
        //     System.out.println(num);
        // }
        // finally{
        //     br.close();
        // }


        //try with resources *
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            int num = Integer.parseInt(br.readLine());
            System.out.println(num);
        }
        /*
         * once the try get over resources is Auto-Closed
         */
    }
}
