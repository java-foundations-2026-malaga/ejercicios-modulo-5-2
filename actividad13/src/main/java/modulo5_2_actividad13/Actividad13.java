package modulo5_2_actividad13;

public class Actividad13 {
    public static void main(String[] args) {
        boolean hasAccount = true;
        double cartTotal = 45.0;
        boolean shippingBlocked = false;
        // TODO: valida la compra.
        //Una compra está permitida si el usuario tiene cuenta (hasAccount), el total del carrito (cartTotal) 
        //es de al menos 20.0 y el envío no está bloqueado (shippingBlocked). 
        //Combina las tres condiciones con && y ! en una variable boolean e imprime Compra permitida: <valor>.
        boolean compraPermitida = hasAccount && cartTotal >=20 && !shippingBlocked;
        System.out.println("Compra permitida: " + compraPermitida);
        
    }
}
