public class TarjetaCredito extends MetodoDePago{

    public TarjetaCredito(double saldoDisponible) {
        super(saldoDisponible);
    }


    @Override
    public void realizarPago(double monto) {
        if (saldoDisponible >= monto){
            saldoDisponible -= monto;
            System.out.println("Pago realizado con tarjeta. Nuevo saldo: " + saldoDisponible);
        } else {
            System.out.println("Error: Saldo insuficiente para pagar " + monto);
        }
    }




}