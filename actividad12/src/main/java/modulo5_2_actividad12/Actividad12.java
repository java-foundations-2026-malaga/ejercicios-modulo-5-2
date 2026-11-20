package modulo5_2_actividad12;

public class Actividad12 {
    public static void main(String[] args) {
        int grade = 82;
        // TODO: clasifica la nota.
        //Clasifica la nota (grade) con if / else if / else en cuatro intervalos: 90 o más → Excellent; 
        //de 80 a 89 → Good; de 60 a 79 → Pass; menos de 60 → Fail.
        if (grade >= 90) {
        	System.out.println("Excellent");
        } else if (grade > 80) {
        	System.out.println("Good");
        } else if (grade > 60) {
        	System.out.println("Pass");
        } else {
        	System.out.println("Fail");
        }
    }
}
