package lab1;
public class TemperatureTest {
    public static void main(String[] args) {

        Temperature temp1 = new Temperature();
        System.out.println("temp1 (default):");
        System.out.println("Celsius: " + temp1.getCelsius());
        System.out.println("Fahrenheit: " + temp1.getFahrenheit());
        System.out.println("Scale: " + temp1.getScale());
        System.out.println();


        Temperature temp2 = new Temperature(25);
        System.out.println("temp2 (25°C):");
        System.out.println("Celsius: " + temp2.getCelsius());
        System.out.println("Fahrenheit: " + temp2.getFahrenheit());
        System.out.println("Scale: " + temp2.getScale());
        System.out.println();


        Temperature temp3 = new Temperature(77, 'F');
        System.out.println("temp3 (77°F):");
        System.out.println("Celsius: " + temp3.getCelsius());
        System.out.println("Fahrenheit: " + temp3.getFahrenheit());
        System.out.println("Scale: " + temp3.getScale());
        System.out.println();

        temp3.setTemperature(100, 'C');
        System.out.println("temp3 (после изменения на 100°C):");
        System.out.println("Celsius: " + temp3.getCelsius());
        System.out.println("Fahrenheit: " + temp3.getFahrenheit());
        System.out.println("Scale: " + temp3.getScale());
        System.out.println();


        temp3.setTemperatureValue(50);
        temp3.setScale('F');
        System.out.println("temp3 (после изменения на 50°F):");
        System.out.println("Celsius: " + temp3.getCelsius());
        System.out.println("Fahrenheit: " + temp3.getFahrenheit());
        System.out.println("Scale: " + temp3.getScale());
    }
}
