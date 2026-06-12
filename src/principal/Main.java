package principal;

import controlador.ControladorEvidencias;
import vista.FrmEvidencias;

public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {

            FrmEvidencias vista =
                    new FrmEvidencias();

            new ControladorEvidencias(vista);

            vista.setVisible(true);
        });
    }
}