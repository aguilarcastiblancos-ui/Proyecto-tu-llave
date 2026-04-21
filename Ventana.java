import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Ventana extends JFrame {

    private JComboBox<String> combTipo;
    private JTextField        txtSaldo;
    private JTextField        txtRecarga;
    private JLabel            lblSaldoFinal;
    private JLabel            lblViajes;
    private JLabel            lblDescripcion;

    public Ventana() {
        setTitle("Simulador Tu Llave - Bogota");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(430, 320);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 8, 8));
        getRootPane().setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        add(new JLabel("Tipo de tarjeta:"));
        combTipo = new JComboBox<>(new String[]{
            "Adulto", "Adulto Mayor", "Estudiante", "Discapacidad"
        });
        add(combTipo);

        add(new JLabel("Saldo actual ($):"));
        txtSaldo = new JTextField("2000");
        add(txtSaldo);

        add(new JLabel("Monto a recargar ($):"));
        txtRecarga = new JTextField();
        add(txtRecarga);

        add(new JLabel(""));
        JButton btnRecargar = new JButton("Recargar");
        add(btnRecargar);

        add(new JLabel("Saldo final:"));
        lblSaldoFinal = new JLabel("-");
        add(lblSaldoFinal);

        add(new JLabel("Viajes posibles:"));
        lblViajes = new JLabel("-");
        add(lblViajes);

        add(new JLabel("Descripcion:"));
        lblDescripcion = new JLabel("-");
        add(lblDescripcion);

        btnRecargar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcular();
            }
        });

        setVisible(true);
    }

    private void calcular() {
        double saldoInicial;
        double montoRecarga;

        try {
            saldoInicial = Double.parseDouble(txtSaldo.getText().trim());
            montoRecarga = Double.parseDouble(txtRecarga.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa valores numericos validos.");
            return;
        }

        // Instancia del objeto segun el tipo elegido (polimorfismo)
        Tarjeta tarjeta;
        switch (combTipo.getSelectedIndex()) {
            case 0: tarjeta = new TarjetaAdulto(saldoInicial);       break;
            case 1: tarjeta = new TarjetaAdultoMayor(saldoInicial);  break;
            case 2: tarjeta = new TarjetaEstudiante(saldoInicial);   break;
            case 3: tarjeta = new TarjetaDiscapacidad(saldoInicial); break;
            default: return;
        }

        try {
            tarjeta.recargar(montoRecarga);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return;
        }

        lblSaldoFinal.setText("$" + (int) tarjeta.getSaldo());
        lblViajes.setText(tarjeta.viajesPosibles() + " viajes");
        lblDescripcion.setText(tarjeta.descripcion());
    }
}
