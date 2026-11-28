
package modulo5_2_actividad12;

public class Actividad12 {
    public static void main(String[] args) {
        int grade = 82;

        String resultado;

        if (grade >= 90) {
            resultado = "Excellent";
        } else if (grade >= 80) {
            resultado = "Good";
        } else if (grade >= 60) {
            resultado = "Pass";
        } else {
            resultado = "Fail";
        }

        System.out.println(resultado);
    }
}
