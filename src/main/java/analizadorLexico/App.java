package analizadorLexico;

import javax.swing.JFrame;

public class App {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Analizador Léxico J-Ceceñal");

        VentanaPrincipal ventana = new VentanaPrincipal();

        frame.setContentPane(ventana.getPanelPrincipal());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

