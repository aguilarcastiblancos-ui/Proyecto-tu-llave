public class TarjetaEstudiante extends Tarjeta {
    public TarjetaEstudiante(double saldo) {
        super("Estudiante", saldo);
    }
    @Override
    public int getTarifa() { return 2975; }
    @Override
    public String descripcion() {
        return super.descripcion() + " (ed. basica y media)";
    }
}
