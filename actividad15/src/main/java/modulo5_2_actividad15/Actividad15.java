package modulo5_2_actividad15;

public class Actividad15 {
    public static void main(String[] args) {
        String tvType = "color";
        int size = 14;
        // TODO: calcula el descuento.
        //Calcula el descuento con if anidados: si tvType es "color", el descuento es 12 cuando size es 30 o más 
        //y 8 en otro caso; si no es de color, el descuento es 5. Compara cadenas con equals y usa llaves para que 
        //cada else quede asociado al if correcto. Imprime Descuento: <descuento>.
        if (tvType.equals("color")) {
        	if (size >=30) {
        		System.out.println("Descuento: 12");
        	} else {
        		System.out.println("Descuento: 8");
        	}
        } else {
        	System.out.println("Descuento: 5");
        }
    }
}
