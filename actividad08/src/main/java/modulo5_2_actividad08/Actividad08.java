package modulo5_2_actividad08;

public class Actividad08 {
    public static void main(String[] args) {
        int grade = 70;
        int numberDaysAbsent = 1;
        boolean madeFreeTutor = grade >= 88;
        // TODO: decide si recibe tutoría.
        boolean flag = !madeFreeTutor && numberDaysAbsent < 3;

        System.out.println("Free tutoring: " + flag);
    }
}
