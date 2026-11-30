package modulo5_2_actividad14;

public class Actividad14 {
    public static void main(String[] args) {
        double income = 35000;
        // TODO: calcula el impuesto.
        double tax = 0.0;
        double extra = 0.0;
        if (income <= 20000) {
            tax = 0.0;
        } else if (income <= 50000) {
            income -= 20000;
            tax = 0.1;
        } else if (income > 50000) {
            income -= 50000;
            extra = 3000;
            tax = 0.2;
        }

        System.out.println("Impuesto: " + ((income * tax )+ extra));
    }
}
