package vista;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmObservacion extends javax.swing.JFrame {

    private int fila;
    private DefaultTableModel modeloObservacion;
    private DefaultTableModel modeloRevision;

    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblObservacion;

    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;

    private javax.swing.JTextArea txtObservacion;
    private javax.swing.JScrollPane scrollObservacion;

    private javax.swing.JButton btnAceptar;
    private javax.swing.JButton btnCancelar;

    public FrmObservacion(
            java.awt.Frame parent,
            int fila,
            DefaultTableModel modeloObservacion,
            DefaultTableModel modeloRevision
    ) {

        this.fila = fila;
        this.modeloObservacion = modeloObservacion;
        this.modeloRevision = modeloRevision;

        initComponents();
        cargarDatos();

        setLocationRelativeTo(parent);
    }

    private void initComponents() {

        setTitle("Observación Pedagógica");
        setSize(600, 450);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        lblId =
                new javax.swing.JLabel(
                        "ID estudiante:"
                );

        lblNombre =
                new javax.swing.JLabel(
                        "Nombre estudiante:"
                );

        lblObservacion =
                new javax.swing.JLabel(
                        "Observaciones:"
                );

        txtId =
                new javax.swing.JTextField();

        txtNombre =
                new javax.swing.JTextField();

        txtObservacion =
                new javax.swing.JTextArea();

        scrollObservacion =
                new javax.swing.JScrollPane(
                        txtObservacion
                );

        btnAceptar =
                new javax.swing.JButton(
                        "Aceptar"
                );

        btnCancelar =
                new javax.swing.JButton(
                        "Cancelar"
                );

        add(lblId);
        lblId.setBounds(
                40,
                40,
                150,
                30
        );

        add(txtId);
        txtId.setBounds(
                220,
                40,
                250,
                30
        );

        add(lblNombre);
        lblNombre.setBounds(
                40,
                90,
                150,
                30
        );

        add(txtNombre);
        txtNombre.setBounds(
                220,
                90,
                250,
                30
        );

        add(lblObservacion);
        lblObservacion.setBounds(
                40,
                140,
                150,
                30
        );

        add(scrollObservacion);
        scrollObservacion.setBounds(
                220,
                140,
                300,
                140
        );

        add(btnCancelar);
        btnCancelar.setBounds(
                180,
                330,
                120,
                35
        );

        add(btnAceptar);
        btnAceptar.setBounds(
                320,
                330,
                120,
                35
        );

        txtId.setEditable(false);
        txtNombre.setEditable(false);

        btnCancelar.addActionListener(
                e -> dispose()
        );

        btnAceptar.addActionListener(
                e -> guardarObservacion()
        );
    }

    private void cargarDatos() {

        txtId.setText(
                modeloObservacion
                        .getValueAt(
                                fila,
                                0
                        )
                        .toString()
        );

        txtNombre.setText(
                modeloObservacion
                        .getValueAt(
                                fila,
                                1
                        )
                        .toString()
        );

        txtObservacion.setText(
                modeloObservacion
                        .getValueAt(
                                fila,
                                2
                        )
                        .toString()
        );
    }

    private void guardarObservacion() {

        String observacion =
                txtObservacion
                        .getText()
                        .trim();

        if (observacion.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese una observación"
            );

            return;
        }

        int opcion =
                JOptionPane.showConfirmDialog(
                        this,
                        "¿Desea guardar la observación?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION
                );

        if (opcion
                == JOptionPane.YES_OPTION) {

            modeloObservacion.setValueAt(
                    observacion,
                    fila,
                    2
            );

            // Sincronizar con la columna Observaciones de modeloRevision (índice 6)
            if (modeloRevision != null
                    && fila < modeloRevision.getRowCount()) {
                modeloRevision.setValueAt(
                        observacion,
                        fila,
                        6
                );
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Observación guardada"
            );

            dispose();
        }
    }
}