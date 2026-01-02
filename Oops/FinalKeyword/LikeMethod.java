//final = const

//final method = can't be over-ride
//stop method over-riding

class Calc{

    public final void show(){
        System.out.println("By Kau");
    }

    public int add(int a, int b){
        return a+b;
    }
}

class AdvCalc extends Calc{

    public void show(){ //show error
        System.out.println("By ABC");
    }
}
public class LikeMethod {
    
    public static void main(String[] args) {
        

    }
}
