class myException extends Exception{
    public myException(String string){
        super(string);
    }
}


public class CreateExp{
    public static void main(String[] args){
        var i = 20;
        int j;

        try{
            j = 18/i;
            //we create exception
            if(j == 0) throw new myException("Denominator is Greater then Numinetor");
        }catch(myException e){
            System.out.println(e);
        }catch(Exception ee){
            System.out.println(ee);
        }
    }
}
