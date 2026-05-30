package gt.edu.guys.cart.payment;

public class PagoTarjeta implements MetodoPago {

    private String numeroTarjeta;

    public PagoTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando Q" + monto + " con tarjeta: " + numeroTarjeta);
    }
}