abstract class MetodoDePago implements Pago {

    protected double saldoDisponible;


    public MetodoDePago(double saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }

    @Override
    public void reembolsarPago(double monto) {
        saldoDisponible += monto;
        System.out.println("Tu reembolso es: " + saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {

    }
}
