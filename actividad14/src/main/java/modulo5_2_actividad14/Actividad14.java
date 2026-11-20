package modulo5_2_actividad14;

public class Actividad14 {
    public static void main(String[] args) {
        double income = 35000;
        // TODO: calcula el impuesto.
        //Calcula el impuesto progresivo sobre income con if / else if / else: hasta 20000 no se paga nada; 
        //entre 20000 y 50000 se paga un 10 % de lo que supere 20000; por encima de 50000 se pagan 3000 más 
        //un 20 % de lo que supere 50000. Imprime Impuesto: <impuesto> (valor double).
        double impuesto = 0;
        if (income <= 20000) {
        	System.out.println("Impuesto: 0.0");
        } else if (income <= 50000) {
        	impuesto = (income - 20000)*0.10;
        	System.out.println("Impuesto: " + impuesto);
        } else {
        	impuesto = 3000+((income - 50000)*0.20);
        	System.out.println("Impuesto: " + impuesto);
        }
    }
}
