package modulo5_2_actividad11;

public class Actividad11 {
    public static void main(String[] args) {
        int age = 35;
        // TODO: calcula la tarifa.
        //Calcula la tarifa según la edad (age) con if / else if / else: los menores de 12 años 
        //pagan 3; de 12 a 64 años, 5; de 65 años en adelante, 2. Imprime Tarifa: <tarifa>.
        if ( age < 12) {
        	System.out.println("Tarifa: 3");
        } else if (age < 64){
        	System.out.println("Tarifa: 5");
        } else {
        	System.out.println("Tarifa: 2");
        }
    }
}
