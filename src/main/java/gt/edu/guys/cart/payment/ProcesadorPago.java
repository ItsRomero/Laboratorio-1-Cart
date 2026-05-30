package gt.edu.guys.cart.payment;

public class ProcesadorPago {

    private MetodoPago metodo;

    public void setMetodo(MetodoPago metodo) {
        this.metodo = metodo;
    }

    public void procesarPago(double monto) {

        if (metodo == null) {
            throw new RuntimeException("Debe seleccionar un método de pago");
        }

        metodo.pagar(monto);
    }
}