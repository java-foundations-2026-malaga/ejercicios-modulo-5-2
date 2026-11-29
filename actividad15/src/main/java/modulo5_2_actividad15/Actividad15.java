package modulo5_2_actividad15;

public class Actividad15 {
	public static void main(String[] args) {

        String tvType = "color";
        int size = 14;
        int descuento;

        if (tvType.equals("color")) {
            if (size >= 30) {
                descuento = 12;
            } else {
                descuento = 8;
            }
        } else {
            descuento = 5;
        }

        System.out.println("Descuento: " + descuento);
    }
}