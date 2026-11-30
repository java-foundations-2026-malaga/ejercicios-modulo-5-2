package modulo5_2_actividad11;

public class Actividad11 {
    public static void main(String[] args) {
        int age = 35;
        // TODO: calcula la tarifa.
        int tarifa;

        if (age < 12) {
            tarifa = 3;
        } else if (age < 65) {
            tarifa = 5;
        } else {
            tarifa = 2;
        }

        System.out.println("Tarifa: " + tarifa);
    }
}
