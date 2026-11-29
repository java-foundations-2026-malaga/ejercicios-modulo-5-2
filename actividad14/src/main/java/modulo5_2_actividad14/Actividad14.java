package modulo5_2_actividad14;

public class Actividad14 {
	public static void main(String[] args) {

        double income = 35000;
        double impuesto;

        if (income <= 20000) {
            impuesto = 0;
        } else if (income <= 50000) {
            impuesto = (income - 20000) * 0.10;
        } else {
            impuesto = 3000 + (income - 50000) * 0.20;
        }

        System.out.println("Impuesto: " + impuesto);
    }
}