package vista;

import java.awt.Desktop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmInformeRevision extends javax.swing.JFrame {

    private int fila;
    private DefaultTableModel modeloRevision;
    private DefaultTableModel modeloPrincipal;

    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblEvidencia;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblNota;
    private javax.swing.JLabel lblFecha;

    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtEvidencia;
    private javax.swing.JTextField txtNota;
    private javax.swing.JTextField txtFecha;

    private javax.swing.JComboBox<String> cboEstado;

    private javax.swing.JButton btnVerEvidencia;
    private javax.swing.JButton btnAceptar;
    private javax.swing.JButton btnCancelar;

    public FrmInformeRevision(
            java.awt.Frame parent,
            int fila,
            DefaultTableModel modeloRevision,
            DefaultTableModel modeloPrincipal
    ) {

        this.fila = fila;
        this.modeloRevision = modeloRevision;
        this.modeloPrincipal = modeloPrincipal;

        initComponents();
        cargarDatos();

        setLocationRelativeTo(parent);
    }

    private void initComponents() {

        setTitle("Informe Revisión");
        setSize(600, 450);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        lblId = new javax.swing.JLabel("ID estudiante:");
        lblNombre =
                new javax.swing.JLabel(
                        "Nombre estudiante:"
                );

        lblEvidencia =
                new javax.swing.JLabel(
                        "Evidencia (Path):"
                );

        lblEstado =
                new javax.swing.JLabel(
                        "Estado:"
                );

        lblNota =
                new javax.swing.JLabel(
                        "Nota:"
                );

        lblFecha =
                new javax.swing.JLabel(
                        "Fecha calificación:"
                );

        txtId =
                new javax.swing.JTextField();

        txtNombre =
                new javax.swing.JTextField();

        txtEvidencia =
                new javax.swing.JTextField();

        txtNota =
                new javax.swing.JTextField();

        txtFecha =
                new javax.swing.JTextField();

        cboEstado =
                new javax.swing.JComboBox<>();

        btnVerEvidencia =
                new javax.swing.JButton(
                        "Ver Evidencia"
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
        lblId.setBounds(40, 40, 150, 30);

        add(txtId);
        txtId.setBounds(220, 40, 250, 30);

        add(lblNombre);
        lblNombre.setBounds(40, 90, 150, 30);

        add(txtNombre);
        txtNombre.setBounds(220, 90, 250, 30);

        add(lblEvidencia);
        lblEvidencia.setBounds(
                40,
                140,
                150,
                30
        );

        add(txtEvidencia);
        txtEvidencia.setBounds(
                220,
                140,
                250,
                30
        );

        add(btnVerEvidencia);
        btnVerEvidencia.setBounds(
                220,
                180,
                160,
                30
        );

        add(lblEstado);
        lblEstado.setBounds(
                40,
                230,
                150,
                30
        );

        cboEstado.addItem(
                "Sin Revisar"
        );

        cboEstado.addItem(
                "Revisado"
        );

        add(cboEstado);
        cboEstado.setBounds(
                220,
                230,
                250,
                30
        );

        add(lblNota);
        lblNota.setBounds(
                40,
                280,
                150,
                30
        );

        add(txtNota);
        txtNota.setBounds(
                220,
                280,
                80,
                30
        );

        add(lblFecha);
        lblFecha.setBounds(
                40,
                330,
                150,
                30
        );

        add(txtFecha);
        txtFecha.setBounds(
                220,
                330,
                250,
                30
        );

        add(btnCancelar);
        btnCancelar.setBounds(
                180,
                370,
                120,
                30
        );

        add(btnAceptar);
        btnAceptar.setBounds(
                320,
                370,
                120,
                30
        );

        txtId.setEditable(false);
        txtNombre.setEditable(false);
        txtEvidencia.setEditable(false);
        txtFecha.setEditable(false);

        btnCancelar.addActionListener(
                e -> dispose()
        );

        btnVerEvidencia.addActionListener(
                e -> abrirEvidencia()
        );

        btnAceptar.addActionListener(
                e -> guardarRevision()
        );

        txtNota.addKeyListener(
                new java.awt.event.KeyAdapter() {

                    @Override
                    public void keyTyped(
                            java.awt.event.KeyEvent evt
                    ) {

                        char c =
                                evt.getKeyChar();

                        if (!Character.isDigit(c)) {
                            evt.consume();
                        }

                        if (txtNota.getText()
                                .length() >= 1) {

                            evt.consume();
                        }
                    }
                }
        );
    }

    private void cargarDatos() {

        txtId.setText(
                modeloRevision
                        .getValueAt(
                                fila,
                                0   // ID Estudiante
                        )
                        .toString()
        );

        txtNombre.setText(
                modeloRevision
                        .getValueAt(
                                fila,
                                1   // Nombre Estudiante
                        )
                        .toString()
        );

        txtEvidencia.setText(
                modeloRevision
                        .getValueAt(
                                fila,
                                2   // Path Archivo
                        )
                        .toString()
        );

        txtNota.setText(
                modeloRevision
                        .getValueAt(
                                fila,
                                3   // Nota
                        )
                        .toString()
        );

        cboEstado.setSelectedItem(
                modeloRevision
                        .getValueAt(
                                fila,
                                4   // Estado
                        )
                        .toString()
        );

        txtFecha.setText(
                modeloRevision
                        .getValueAt(
                                fila,
                                5   // Fecha Calificación
                        )
                        .toString()
        );
    }

    private void abrirEvidencia() {

        try {

            File archivo =
                    new File(
                            txtEvidencia
                                    .getText()
                    );

            if (archivo.exists()) {

                Desktop.getDesktop()
                        .open(archivo);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Archivo no encontrado"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al abrir evidencia"
            );
        }
    }

    private void guardarRevision() {

        if (txtNota.getText()
                .trim()
                .isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese una nota"
            );

            return;
        }

        int nota =
                Integer.parseInt(
                        txtNota.getText()
                );

        if (nota < 0 || nota > 5) {

            JOptionPane.showMessageDialog(
                    this,
                    "La nota debe estar entre 0 y 5"
            );

            return;
        }

        String fecha =
                new SimpleDateFormat(
                        "dd/MM/yyyy"
                ).format(new Date());

        modeloRevision.setValueAt(
                nota,
                fila,
                3   // Nota
        );

        modeloRevision.setValueAt(
                "Revisado",
                fila,
                4   // Estado
        );

        modeloRevision.setValueAt(
                fecha,
                fila,
                5   // Fecha Calificación
        );

        modeloPrincipal.setValueAt(
                "Revisado",
                fila,
                7
        );

        modeloPrincipal.setValueAt(
                nota,
                fila,
                8
        );

        modeloPrincipal.setValueAt(
                fecha,
                fila,
                10
        );

        JOptionPane.showMessageDialog(
                this,
                "Revisión actualizada"
        );

        dispose();
    }
}