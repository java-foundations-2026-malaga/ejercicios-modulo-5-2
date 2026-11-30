package modulo5_2_actividad13;

public class Actividad13 {
    public static void main(String[] args) {
        boolean hasAccount = true;
        double cartTotal = 45.0;
        boolean shippingBlocked = false;
        // TODO: valida la compra.
        boolean valid = hasAccount && cartTotal >= 20 && !shippingBlocked;

        System.out.println("Compra permitida: " + valid);
    }
}
