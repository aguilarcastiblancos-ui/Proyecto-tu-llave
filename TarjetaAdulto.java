public class TarjetaAdulto extends Tarjeta {
    public TarjetaAdulto(double saldo) {
        super("Adulto", saldo);
    }
    @Override
    public int getTarifa() { return 3550; }
}
