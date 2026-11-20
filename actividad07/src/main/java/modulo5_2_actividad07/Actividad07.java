package modulo5_2_actividad07;

public class Actividad07 {
    public static void main(String[] args) {
        int grade = 65;
        int numberDaysAbsent = 2;
        // TODO: comprueba los requisitos.
        //Un estudiante entra en el equipo deportivo si su nota (grade) es de al menos 70 
        //o tiene menos de 3 ausencias (numberDaysAbsent). Usa || en un if: imprime You qualify 
        //for a sports team o, en caso contrario, You do not qualify for a sports team.
        if (grade > 69 || numberDaysAbsent < 3) {
        	System.out.println("You qualify for a sports team");
        } else {
        	System.out.println("You do not qualify for a sports team");
        }
        
    }
}
