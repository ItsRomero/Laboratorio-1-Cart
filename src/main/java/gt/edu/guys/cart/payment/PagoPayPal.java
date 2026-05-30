package gt.edu.guys.cart.payment;

public class PagoPayPal implements MetodoPago {

    private String correo;

    public PagoPayPal(String correo) {
        this.correo = correo;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando Q" + monto + " con PayPal: " + correo);
    }
}