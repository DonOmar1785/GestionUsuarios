package vista;

import java.awt.CardLayout;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class FrmEvidencias extends javax.swing.JFrame {

    DefaultTableModel modelo;
    DefaultTableModel modeloRevision;
    DefaultTableModel modeloObservacion;

    int consecutivo = 1;
    int consecutivoEvidencia = 1;

    String rutaArchivo = "";

    CardLayout cardLayout;

    int filaSeleccionada = -1;

    public FrmEvidencias() {

        initComponents();

        setLocationRelativeTo(null);

        iniciarTabla();
        iniciarTablaRevision();
        iniciarTablaObservacion();

        cargarFecha();
        cargarId();
    }

    private void iniciarTabla() {

        modelo = new DefaultTableModel();

        modelo.addColumn("ID Estudiante");
        modelo.addColumn("Nombre Completo");
        modelo.addColumn("ID Evidencia");
        modelo.addColumn("Nombre Evidencia");
        modelo.addColumn("Fecha Carga");
        modelo.addColumn("Descripción");
        modelo.addColumn("Path Archivo");
        modelo.addColumn("Estado");
        modelo.addColumn("Calificación");
        modelo.addColumn("Profesor");
        modelo.addColumn("Fecha Calificación");

        tblEvidencias.setModel(modelo);

        tblEvidencias.setDefaultEditor(
                Object.class,
                null
        );

        tblEvidencias.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()
                            && tblEvidencias.getSelectedRow() != -1) {

                        cargarFila();
                    }
                });

        tblEvidencias.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int col = tblEvidencias.columnAtPoint(e.getPoint());
                int row = tblEvidencias.rowAtPoint(e.getPoint());
                // columna "Path Archivo" es índice 6
                if (col == 6 && row >= 0) {
                    Object val = modelo.getValueAt(row, 6);
                    if (val != null && !val.toString().trim().isEmpty()) {
                        abrirArchivoExterno(val.toString().trim());
                    }
                }
            }
        });
    tblEvidencias.getColumnModel().getColumn(0).setPreferredWidth(70);
    tblEvidencias.getColumnModel().getColumn(1).setPreferredWidth(220);
    tblEvidencias.getColumnModel().getColumn(2).setPreferredWidth(120);
    tblEvidencias.getColumnModel().getColumn(3).setPreferredWidth(180);
    tblEvidencias.getColumnModel().getColumn(4).setPreferredWidth(120);
    tblEvidencias.getColumnModel().getColumn(5).setPreferredWidth(250);
    tblEvidencias.getColumnModel().getColumn(6).setPreferredWidth(300);
    tblEvidencias.getColumnModel().getColumn(7).setPreferredWidth(120);
    tblEvidencias.getColumnModel().getColumn(8).setPreferredWidth(100);
    tblEvidencias.getColumnModel().getColumn(9).setPreferredWidth(180);
    tblEvidencias.getColumnModel().getColumn(10).setPreferredWidth(160);
    }

    private void iniciarTablaRevision() {

        modeloRevision = new DefaultTableModel();

        modeloRevision.addColumn("ID Estudiante");
        modeloRevision.addColumn("Nombre Estudiante");
        modeloRevision.addColumn("Path Archivo");
        modeloRevision.addColumn("Nota");
        modeloRevision.addColumn("Estado");
        modeloRevision.addColumn("Fecha Calificación");
        modeloRevision.addColumn("Observaciones");

        tblRevision.setModel(modeloRevision);

        tblRevision.setDefaultEditor(
                Object.class,
                null
        );

        tblRevision.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int col = tblRevision.columnAtPoint(e.getPoint());
                int row = tblRevision.rowAtPoint(e.getPoint());
                // columna "Path Archivo" ahora es índice 2
                if (col == 2 && row >= 0) {
                    Object val = modeloRevision.getValueAt(row, 2);
                    if (val != null && !val.toString().trim().isEmpty()) {
                        abrirArchivoExterno(val.toString().trim());
                    }
                }
            }
        });
    }
    
    private void iniciarTablaObservacion() {

    modeloObservacion =
            new DefaultTableModel();

    modeloObservacion.addColumn(
            "ID Estudiante"
    );

    modeloObservacion.addColumn(
            "Nombre Estudiante"
    );

    modeloObservacion.addColumn(
            "Observación"
    );

    tblObservacion.setModel(
            modeloObservacion
    );

    tblObservacion.setDefaultEditor(
            Object.class,
            null
    );
}
    
    private void cargarFecha() {

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        txtFecha.setText(
                sdf.format(new Date())
        );
    }

    private void cargarId() {

        txtId.setText(
                String.valueOf(consecutivo)
        );
    }

    private void limpiar() {

        txtNombreEstudiante.setText("");
        txtNombreEvidencia.setText("");
        txtDescripcion.setText("");
        txtArchivo.setText("");

        rutaArchivo = "";
        filaSeleccionada = -1;

        tblEvidencias.clearSelection();

        cargarFecha();
        cargarId();
    }

    private void cargarFila() {

        filaSeleccionada =
                tblEvidencias.getSelectedRow();

        txtId.setText(
                modelo.getValueAt(
                        filaSeleccionada,
                        0
                ).toString()
        );

        txtNombreEstudiante.setText(
                modelo.getValueAt(
                        filaSeleccionada,
                        1
                ).toString()
        );

        txtNombreEvidencia.setText(
                modelo.getValueAt(
                        filaSeleccionada,
                        3
                ).toString()
        );

        txtFecha.setText(
                modelo.getValueAt(
                        filaSeleccionada,
                        4
                ).toString()
        );

        txtDescripcion.setText(
                modelo.getValueAt(
                        filaSeleccionada,
                        5
                ).toString()
        );

        rutaArchivo =
                modelo.getValueAt(
                        filaSeleccionada,
                        6
                ).toString();

        txtArchivo.setText(
                rutaArchivo
        );
    }

    private void cargarArchivo() {

        JFileChooser jf =
                new JFileChooser();

        FileNameExtensionFilter filtro =
                new FileNameExtensionFilter(
                        "Archivos permitidos",
                        "pdf",
                        "doc",
                        "docx",
                        "xls",
                        "xlsx"
                );

        jf.setFileFilter(filtro);

        int opcion =
                jf.showOpenDialog(this);

        if (opcion
                == JFileChooser.APPROVE_OPTION) {

            File archivo =
                    jf.getSelectedFile();

            rutaArchivo =
                    archivo.getAbsolutePath();

            txtArchivo.setText(
                    rutaArchivo
            );
        }
    }

    private void guardar() {

        String estudiante =
                txtNombreEstudiante
                        .getText()
                        .trim();

        if (estudiante.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el nombre del estudiante"
            );

            return;
        }

        if (txtNombreEvidencia
                .getText()
                .trim()
                .isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese el nombre de la evidencia"
            );

            return;
        }

        if (txtDescripcion
                .getText()
                .trim()
                .isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese una descripción"
            );

            return;
        }

        if (rutaArchivo
                .trim()
                .isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe cargar una evidencia"
            );

            return;
        }

        if (filaSeleccionada != -1) {

            int opcion =
                    JOptionPane.showConfirmDialog(
                            this,
                            "¿Desea modificar los datos?",
                            "Confirmar",
                            JOptionPane.YES_NO_OPTION
                    );

            if (opcion
                    == JOptionPane.YES_OPTION) {

                modelo.setValueAt(
                        txtNombreEstudiante.getText(),
                        filaSeleccionada,
                        1
                );

                modelo.setValueAt(
                        txtNombreEvidencia.getText(),
                        filaSeleccionada,
                        3
                );

                modelo.setValueAt(
                        txtFecha.getText(),
                        filaSeleccionada,
                        4
                );

                modelo.setValueAt(
                        txtDescripcion.getText(),
                        filaSeleccionada,
                        5
                );

                modelo.setValueAt(
                        rutaArchivo,
                        filaSeleccionada,
                        6
                );

                modeloRevision.setValueAt(
                        txtNombreEstudiante.getText(),
                        filaSeleccionada,
                        1
                );

                modeloRevision.setValueAt(
                        rutaArchivo,
                        filaSeleccionada,
                        2
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Datos modificados"
                );

                limpiar();
            }

            return;
        }

        for (int i = 0;
             i < modelo.getRowCount();
             i++) {

            String nombreExistente =
                    modelo.getValueAt(i, 1)
                            .toString()
                            .trim();

            if (nombreExistente
                    .equalsIgnoreCase(
                            estudiante
                    )) {

                JOptionPane.showMessageDialog(
                        this,
                        "El estudiante ya subió una evidencia"
                );

                return;
            }
        }

        String idEvidencia =
                String.format(
                        "Evi-%03d",
                        consecutivoEvidencia
                );

        modelo.addRow(new Object[]{
                consecutivo,
                txtNombreEstudiante.getText(),
                idEvidencia,
                txtNombreEvidencia.getText(),
                txtFecha.getText(),
                txtDescripcion.getText(),
                rutaArchivo,
                "Sin Revisar",
                0,
                "Duvan Ramirez",
                ""
        });

        modeloRevision.addRow(new Object[]{
                consecutivo,
                txtNombreEstudiante.getText(),
                rutaArchivo,
                0,
                "Sin Revisar",
                "",
                ""
        });
        
        modeloObservacion.addRow(
        new Object[]{
                consecutivo,
                txtNombreEstudiante.getText(),
                ""
        }
        );

        consecutivo++;
        consecutivoEvidencia++;

        JOptionPane.showMessageDialog(
                this,
                "Evidencia registrada"
        );

        limpiar();
    }

    private void modificar() {

        guardar();
    }

    private void eliminar() {

        if (filaSeleccionada == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione una fila"
            );

            return;
        }

        int opcion =
                JOptionPane.showConfirmDialog(
                        this,
                        "¿Desea eliminar la evidencia?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION
                );

        if (opcion
                == JOptionPane.YES_OPTION) {

            modelo.removeRow(
            filaSeleccionada
            );

            modeloRevision.removeRow(
                    filaSeleccionada
            );

            modeloObservacion.removeRow(
                    filaSeleccionada
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Evidencia eliminada"
            );

            limpiar();
        }
    }

    private void initComponents() {

    panelMenu = new javax.swing.JPanel();

    btnEstudiantes = new javax.swing.JButton();
    btnGestionEvidencias = new javax.swing.JButton();

    btnTutores = new javax.swing.JButton();
    btnRevisarEvidencias = new javax.swing.JButton();
    
    btnAsesor = new javax.swing.JButton();
    btnObservaciones = new javax.swing.JButton();

    btnSalir = new javax.swing.JButton();

    panelDerecho = new JPanel();

    panelGestion = new JPanel();
    panelRevision = new JPanel();
    panelObservacion = new JPanel();
    
    lblId = new javax.swing.JLabel();
    lblNombreEstudiante = new javax.swing.JLabel();
    lblNombreEvidencia = new javax.swing.JLabel();
    lblDescripcion = new javax.swing.JLabel();
    lblFecha = new javax.swing.JLabel();

    txtId = new javax.swing.JTextField();
    txtNombreEstudiante = new javax.swing.JTextField();
    txtNombreEvidencia = new javax.swing.JTextField();
    txtDescripcion = new javax.swing.JTextField();
    txtFecha = new javax.swing.JTextField();
    txtArchivo = new javax.swing.JTextField();

    btnCargar = new javax.swing.JButton();
    btnNuevo = new javax.swing.JButton();
    btnAceptar = new javax.swing.JButton();
    btnEliminar = new javax.swing.JButton();
    btnModificar = new javax.swing.JButton();
    btnCancelar = new javax.swing.JButton();

    btnInformes = new javax.swing.JButton();

    scrollTabla = new javax.swing.JScrollPane();
    tblEvidencias = new javax.swing.JTable();

    scrollRevision = new javax.swing.JScrollPane();
    tblRevision = new javax.swing.JTable();
    
    scrollObservacion = new javax.swing.JScrollPane();
    tblObservacion = new javax.swing.JTable();
    btnModificarObservacion = new javax.swing.JButton();
    
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setTitle("Sistema Evidencias");
    setSize(1550, 780);

    getContentPane().setLayout(null);

    panelMenu.setBorder(
            javax.swing.BorderFactory
                    .createTitledBorder("Menú")
    );

    panelMenu.setLayout(null);

    btnEstudiantes.setText("Estudiantes");
    panelMenu.add(btnEstudiantes);
    btnEstudiantes.setBounds(20, 40, 140, 30);

    btnGestionEvidencias.setText("Gestión Evidencias");

    btnGestionEvidencias.addActionListener(e ->
            cardLayout.show(panelDerecho, "gestion"));

    panelMenu.add(btnGestionEvidencias);
    btnGestionEvidencias.setBounds(20, 80, 150, 35);

    btnTutores.setText("Tutores Académicos");
    panelMenu.add(btnTutores);
    btnTutores.setBounds(20, 160, 150, 35);

    btnRevisarEvidencias.setText("Revisar Evidencias");

    btnRevisarEvidencias.addActionListener(e ->
            cardLayout.show(panelDerecho, "revision"));

    panelMenu.add(btnRevisarEvidencias);
    btnRevisarEvidencias.setBounds(20, 200, 150, 35);
    
    btnAsesor.setText("Asesor Pedagógico");

    panelMenu.add(btnAsesor);

    btnAsesor.setBounds(20,290,150,30);

    btnObservaciones.setText("Observaciones");

    btnObservaciones.addActionListener(e -> cardLayout.show(panelDerecho,"observacion"));

    panelMenu.add(btnObservaciones);

    btnObservaciones.setBounds(20,330,150,30);
    
    btnSalir.setText("Salir");
    btnSalir.addActionListener(e -> salir());

    panelMenu.add(btnSalir);
    btnSalir.setBounds(35, 620, 100, 35);

    getContentPane().add(panelMenu);
    panelMenu.setBounds(10, 20, 180, 690);

    cardLayout = new CardLayout();
    panelDerecho.setLayout(cardLayout);

    panelGestion.setLayout(null);

    lblId.setText("ID:");
    panelGestion.add(lblId);
    lblId.setBounds(980, 50, 200, 20);

    txtId.setEditable(false);
    panelGestion.add(txtId);
    txtId.setBounds(980, 70, 260, 35);

    lblNombreEstudiante.setText("Nombre estudiante:");
    panelGestion.add(lblNombreEstudiante);
    lblNombreEstudiante.setBounds(980, 120, 200, 20);

    panelGestion.add(txtNombreEstudiante);
    txtNombreEstudiante.setBounds(980, 140, 260, 35);

    lblNombreEvidencia.setText("Nombre evidencia:");
    panelGestion.add(lblNombreEvidencia);
    lblNombreEvidencia.setBounds(980, 190, 200, 20);

    panelGestion.add(txtNombreEvidencia);
    txtNombreEvidencia.setBounds(980, 210, 260, 35);

    lblDescripcion.setText("Descripción:");
    panelGestion.add(lblDescripcion);
    lblDescripcion.setBounds(980, 260, 200, 20);

    panelGestion.add(txtDescripcion);
    txtDescripcion.setBounds(980, 280, 260, 35);

    lblFecha.setText("Fecha carga:");
    panelGestion.add(lblFecha);
    lblFecha.setBounds(980, 330, 200, 20);

    txtFecha.setEditable(false);
    panelGestion.add(txtFecha);
    txtFecha.setBounds(980, 350, 260, 35);

    btnCargar.setText("Cargar Evidencia");
    btnCargar.addActionListener(e -> cargarArchivo());

    panelGestion.add(btnCargar);
    btnCargar.setBounds(980, 410, 260, 35);

    txtArchivo.setEditable(false);
    panelGestion.add(txtArchivo);
    txtArchivo.setBounds(980, 460, 260, 35);

    scrollTabla.setViewportView(tblEvidencias);

    panelGestion.add(scrollTabla);
    scrollTabla.setBounds(20, 40, 920, 540);

    btnNuevo.setText("Limpiar");
    btnNuevo.addActionListener(e -> limpiar());

    panelGestion.add(btnNuevo);
    btnNuevo.setBounds(20, 610, 110, 35);

    btnModificar.setText("Modificar");
    btnModificar.addActionListener(e -> modificar());

    panelGestion.add(btnModificar);
    btnModificar.setBounds(150, 610, 110, 35);

    btnEliminar.setText("Eliminar");
    btnEliminar.addActionListener(e -> eliminar());

    panelGestion.add(btnEliminar);
    btnEliminar.setBounds(280, 610, 110, 35);

    btnCancelar.setText("Cancelar");
    btnCancelar.addActionListener(e -> limpiar());

    panelGestion.add(btnCancelar);
    btnCancelar.setBounds(410, 610, 110, 35);

    btnAceptar.setText("Aceptar");
    btnAceptar.addActionListener(e -> guardar());

    panelGestion.add(btnAceptar);
    btnAceptar.setBounds(1110, 610, 130, 40);

    panelRevision.setLayout(null);
    
    panelObservacion.setLayout(null);

    scrollObservacion.setViewportView(tblObservacion);

    panelObservacion.add(scrollObservacion);

    scrollObservacion.setBounds(20,40,850,400);

    btnModificarObservacion.setText("Modificar");
    btnModificarObservacion.addActionListener(e -> abrirObservacion());
    panelObservacion.add(btnModificarObservacion);
    btnModificarObservacion.setBounds(20, 460, 130, 35);
    scrollRevision.setViewportView(tblRevision);

    panelRevision.add(scrollRevision);
    scrollRevision.setBounds(20, 40, 1260, 540);

    btnInformes.setText("Informes");
    btnInformes.addActionListener(e -> abrirInforme());

    panelRevision.add(btnInformes);
    btnInformes.setBounds(20, 610, 130, 35);

    panelDerecho.add(panelGestion, "gestion");
    panelDerecho.add(panelRevision, "revision");
    panelDerecho.add(panelObservacion,"observacion");
    getContentPane().add(panelDerecho);
    panelDerecho.setBounds(200, 20, 1320, 690);

    cardLayout.show(panelDerecho, "gestion");
}

   private void abrirInforme() {

    int fila =
            tblRevision.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Seleccione una fila"
        );

        return;
    }

    FrmInformeRevision frm =
            new FrmInformeRevision(
                    this,
                    fila,
                    modeloRevision,
                    modelo
            );

    frm.setVisible(true);
}
   
   private void abrirObservacion() {

    int fila =
            tblObservacion
                    .getSelectedRow();

    if (fila == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Seleccione una fila"
        );
        return;
    }

    FrmObservacion frm =
            new FrmObservacion(
                    this,
                    fila,
                    modeloObservacion,
                    modeloRevision
            );

    frm.setVisible(true);
}

private void abrirArchivoExterno(String ruta) {
    try {
        java.io.File archivo = new java.io.File(ruta);
        if (!archivo.exists()) {
            JOptionPane.showMessageDialog(
                    this,
                    "El archivo no existe:\n" + ruta
            );
            return;
        }
        java.awt.Desktop.getDesktop().open(archivo);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(
                this,
                "No se pudo abrir el archivo:\n" + ex.getMessage()
        );
    }
}

private void salir() {

    int op =
            JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea salir del sistema?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION
            );

    if (op
            == JOptionPane.YES_OPTION) {

        dispose();
    }
}

    private javax.swing.JButton btnAceptar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCargar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnEstudiantes;
    private javax.swing.JButton btnGestionEvidencias;
    private javax.swing.JButton btnInformes;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRevisarEvidencias;
    private javax.swing.JButton btnSalir;
    private javax.swing.JButton btnTutores;

    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNombreEstudiante;
    private javax.swing.JLabel lblNombreEvidencia;

    private javax.swing.JPanel panelMenu;
    private javax.swing.JPanel panelGestion;
    private javax.swing.JPanel panelRevision;
    private javax.swing.JPanel panelDerecho;

    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JScrollPane scrollRevision;

    private javax.swing.JTable tblEvidencias;
    private javax.swing.JTable tblRevision;
    
    private javax.swing.JButton btnAsesor;
    private javax.swing.JButton btnObservaciones;
    private javax.swing.JButton btnModificarObservacion;

    private javax.swing.JPanel panelObservacion;

    private javax.swing.JScrollPane scrollObservacion;

    private javax.swing.JTable tblObservacion;

    private javax.swing.JTextField txtArchivo;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombreEstudiante;
    private javax.swing.JTextField txtNombreEvidencia;
}