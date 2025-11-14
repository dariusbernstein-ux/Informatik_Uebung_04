package h1;

public class H1_main {
    public static void main(String[] args) {
        System.out.println("Hallo, dies ist die main-Methode in Package h1!");
        int zone = 20;
        double price = 4;
        switch (zone) {
            case 1:
                price = 2;
                break;
            case 2:
                price = 2.35;
                break;
            case 3:
                price = 2.85;
                break;
            case 4:
                price = 2.85;
                break;
            case 5:
                price = 3.55;
                break;
            case 6:
                price = 4.00;
                break;
            default:
                price = 4.00;
        }
        System.out.println("Zone: " + zone + ", Preis: " + price + " €");

    }
}
