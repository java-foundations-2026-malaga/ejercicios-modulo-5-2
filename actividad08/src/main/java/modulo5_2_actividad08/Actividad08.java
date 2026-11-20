package modulo5_2_actividad08;

public class Actividad08 {
    public static void main(String[] args) {
        int grade = 70;
        int numberDaysAbsent = 1;
        boolean madeFreeTutor = grade >= 88;
        // TODO: decide si recibe tutoría.
        //madeFreeTutor indica si la nota es alta (al menos 88). La tutoría gratuita es para quien no 
        //tiene nota alta y además tiene menos de 3 ausencias. Calcula el resultado en una variable 
        //boolean usando ! y &&, e imprímelo con el formato Free tutoring: <valor>
        boolean tutor = !madeFreeTutor && numberDaysAbsent < 3;
        if (tutor) System.out.println("Free tutoring: "+tutor);
    }
}
