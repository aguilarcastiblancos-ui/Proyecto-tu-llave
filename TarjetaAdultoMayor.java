public class TarjetaAdultoMayor extends Tarjeta {
    public TarjetaAdultoMayor(double saldo) {
        super("Adulto Mayor", saldo);
    }
    @Override
    public int getTarifa() { return 2200; }
    @Override
    public String descripcion() {
        return super.descripcion() + " (beneficio +60 años)";
    }
}
