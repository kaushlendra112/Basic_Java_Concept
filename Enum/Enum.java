enum Laptop{
    Mackbook(2000), XPS(2200), Surface /*Constant*/, ThinkPad(1800);  //these are object 
    private int price;

    //because we create obj in same class hence constructor are private
    
    private Laptop(){ //for Surface
        price = 1500;
    }

    private Laptop(int price){
        this.price = price;
        System.out.println("in Laptop" + this.name());
    }

    //constructor are private => we need getter & setter
    public int getPrice(){
        return price;
    }

    public void setPrice(int price){
        this.price = price;
    }

}


public class Enum {
    public static void main(String[] args) {

        // Laptop lap = Laptop.Mackbook;
        // System.out.println(lap + " " + lap.getPrice());
        
        for(Laptop lap : Laptop.values()){
            System.out.println(lap + " : " + lap.getPrice());
        }
    }
}
