package modulo5_2_actividad12;

public class Actividad12 {
    public static void main(String[] args) {
        int grade = 82;
        // TODO: clasifica la nota.
        if (grade >= 90) {
            System.out.println("Excellent");
        } else if (grade >= 80) {
            System.out.println("Good");
        } else if (grade >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}
