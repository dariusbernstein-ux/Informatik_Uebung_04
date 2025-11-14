package h3;

public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat = 1;
        float fahrenheitFloat = 2;
        double celsiusDouble = 10;
        double fahrenheitDouble = 10;
        fahrenheitDouble = celsiusDouble * 1.8 + 32;
        fahrenheitFloat = celsiusFloat * 1.8f + 32;
        System.out.println("Fahrenheit: " + fahrenheitFloat);
        System.out.println("Fahrenheit: " + fahrenheitDouble);

    }

}
