// Clase abstracta base
public abstract class Tarjeta {

    private final String tipo;
    private double saldo;

    public Tarjeta(String tipo, double saldo) {
        this.tipo  = tipo;
        this.saldo = saldo;
    }

    public String getTipo()  { return tipo; }
    public double getSaldo() { return saldo; }

    public void recargar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("El monto debe ser mayor a cero.");
        this.saldo += monto;
    }

    public int viajesPosibles() {
        return (int)(saldo / getTarifa());
    }

    public abstract int getTarifa();

    public String descripcion() {
        return tipo + " - Tarifa: $" + getTarifa();
    }
}
