public class Throw{
    public static void main(String[] args){
        var i = 20;
        int j;

        try{
            j = 18/i;
            //we create exception
            if(j == 0) throw new Exception("Denominator is Greater then Numinetor");
        }catch(Exception e){
            System.out.println(e);
        }
    }
} 