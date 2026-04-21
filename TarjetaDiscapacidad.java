public class TarjetaDiscapacidad extends Tarjeta {
    public TarjetaDiscapacidad(double saldo) {
        super("Discapacidad", saldo);
    }
    @Override
    public int getTarifa() { return 2000; }
    @Override
    public String descripcion() {
        return super.descripcion() + " (tarifa diferencial)";
    }
}
