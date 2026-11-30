package modulo5_2_actividad15;

public class Actividad15 {
    public static void main(String[] args) {
        String tvType = "color";
        int size = 14;
        int des = 0;
        // TODO: calcula el descuento.
        if (tvType.equals("color")) {
            if (size >= 30) {
                des = 12;
            } else {
                des = 8;
            }
        } else {
            des = 5;
        }

        System.out.println("Descuento: " + des);
    }
}
