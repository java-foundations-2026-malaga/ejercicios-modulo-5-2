package modulo5_2_actividad09;

public class Actividad09 {
    public static void main(String[] args) {
        double price = 12.0;
        int rating = 5;
        // TODO: decide si interesa.
        //Te interesa una película si el precio (price) es como máximo 15.0 y su valoración (rating) 
        //es de al menos 4. Comprueba ambas condiciones con &&: imprime Me interesa ver la película o, 
        //en caso contrario, No me interesa ver la película.
        if(price <= 15.0 && rating >= 4) {
        	System.out.println("Me interesa ver la película");
        } else {
        	System.out.println("No me interesa ver la película");
        }
    }
}
