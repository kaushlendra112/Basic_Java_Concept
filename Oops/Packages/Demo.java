import tools.Calc;
import tools.AdvCalc;

//All .java file already import =
import java.lang.*; // * = All file inside that packages(folder)
//inside lang folder "System" (sout) class is also exist

public class Demo {
    public static void main(String[] args) {
        
        Calc obj1 = new Calc();
        AdvCalc obj2 = new AdvCalc();
        int r1 = obj1.add(3,5);
        int r2 = obj1.sub(4,7);
        int r3 = obj2.mult(2,8);
        int r4 = obj2.div(4,2);

        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4);
    }
}