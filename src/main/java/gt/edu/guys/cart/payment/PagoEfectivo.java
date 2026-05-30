package gt.edu.guys.cart.payment;

public class PagoEfectivo implements MetodoPago {

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando Q" + monto + " en efectivo");
    }
}