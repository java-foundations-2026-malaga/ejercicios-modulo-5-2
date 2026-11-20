package modulo5_2_actividad06;

public class Actividad06 {
    public static void main(String[] args) {
        int grade = 92;
        int numberDaysAbsent = 0;
        // TODO: comprueba la beca.
        //Un estudiante obtiene la beca si su nota (grade) es de al menos 88 
        //y no tiene ninguna ausencia (numberDaysAbsent). Usa && en un if: imprime 
        //You qualify for the scholarship o, en caso contrario, You do not qualify for the scholarship.
        if (grade > 87 && numberDaysAbsent == 0) {
        	System.out.println("You qualify for the scholarship");
        } else {
        	System.out.println("You do not qualify for the scholarship");
        }
    }
}
