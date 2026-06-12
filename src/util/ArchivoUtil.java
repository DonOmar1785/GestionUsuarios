package util;

import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JFrame;

public class ArchivoUtil {

    public static String seleccionarArchivo(JFrame ventana) {

        JFileChooser jf = new JFileChooser();

        int opcion = jf.showOpenDialog(ventana);

        if (opcion == JFileChooser.APPROVE_OPTION) {

            File archivo = jf.getSelectedFile();

            return archivo.getAbsolutePath();
        }

        return "";
    }
}