import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private final JTextField txtMonto = new JTextField(10);
    private final JButton btnCalcular = new JButton("Calcular Descuento");
    private final JTextArea txtResultado = new JTextArea(10, 35);
    private final ReglaDescuento regla = new ReglaPorMonto();

    public VentanaPrincipal() {
        super("Descuentos Cafetería");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel arriba = new JPanel(new FlowLayout());
        arriba.add(new JLabel("Monto total ($):"));
        arriba.add(txtMonto);
        arriba.add(btnCalcular);

        txtResultado.setEditable(false);
        panel.add(arriba, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        add(panel);

        txtResultado.append(ConexionBD.probar() + "\n\n");

        btnCalcular.addActionListener(e -> {
            try {
                double monto = Double.parseDouble(txtMonto.getText().trim());
                double total = regla.aplicar(monto);
                txtResultado.append("Monto: $" + monto + "\nDescuento: $"
                        + String.format("%.2f", monto - total)
                        + "\nTotal final: $" + String.format("%.2f", total) + "\n\n");
            } catch (NumberFormatException ex) {
                txtResultado.append("Error: ingresa un número válido.\n\n");
            }
        });

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}