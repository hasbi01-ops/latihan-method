public class suhu {
    static void konversi(double celsius) {
    double fahrenheit = (celsius * 9 / 5) + 32;
    double kelvin = celsius + 273.15;
    double reamur = celsius * 4 / 5;

    System.out.println("Fahrenheit: " + fahrenheit);
    System.out.println("Kelvin: " + kelvin);
    System.out.println("Reamur: " + reamur);
}
public static void main(String[] args) {
    konversi(25);
}
}
