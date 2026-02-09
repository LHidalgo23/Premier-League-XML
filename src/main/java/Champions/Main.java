package Champions;

import Champions.presentation.MVC_Principal.*;

import javax.swing.*;

public class Main {

    private static VistaPrincipal VistaPrincipal;

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            VistaPrincipal = new VistaPrincipal();
            new ControllerPrincipal(VistaPrincipal);

            JFrame frame = new JFrame("Premier League");
            frame.setContentPane(VistaPrincipal.getPanelPrincipal());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}


