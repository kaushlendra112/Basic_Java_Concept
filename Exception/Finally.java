public class Finally {
    public static void main(String[] args) {
        int i = 0;
        int j = 0;
        try{
            j = 18/i;
        }
        catch(Exception e){
            System.out.println("Something went wrong..");
        }
        finally{
            System.out.println("Bye");
        }
        /*
         * Finally Execute in case of Exception and in case of Non-Exception as well
         * it can be used, without using "catch"
         * use where we want to close the resource
         */
    }
}
