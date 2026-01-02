public class Switch {
    public static void main(String[] args) {
        int n = 5;
        // switch(n){
        //     case 1 : System.out.println("Sunday");
        //             break;
        //     case 2 : System.out.println("Monday");
        //             break;
        //     case 3 : System.out.println("Tuesday");
        //             break;
        //     case 4 : System.out.println("Wednesday");
        //             break;
        //     case 5 : System.out.println("Thrusday");
        //             break;
        //     case 6 : System.out.println("Friday");
        //             break;
        //     case 7 : System.out.println("Saturday");
        // }

        switch(n){
            case 1 -> System.out.println("Sunday");
            case 2 -> System.out.println("Monday");
            case 3 -> System.out.println("Tuesday");
            case 4 -> System.out.println("Wednesday");
            case 5 -> System.out.println("Thrusday");
            case 6 -> System.out.println("Friday");
            case 7 -> System.out.println("Saturday");
        }

        //we can also Switch "String" in java by compiler version 1.8 not below 1.8

        String s = "Mon";
        switch(s){
            case "Mon" -> System.out.println("Monday");
            case "sun" -> System.out.println("Sunday");
        }
    }
}
