
package vista;

public class frmPrincipal extends javax.swing.JFrame {

    public frmPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        panel = new javax.swing.JPanel();
        btnAgregarZona = new javax.swing.JButton();
        btnGenerarEntradas = new javax.swing.JButton();
        btnMostrar = new javax.swing.JButton();
        btnVender = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Venta de Entradas");
        getContentPane().setLayout(new java.awt.BorderLayout());

        panel.setLayout(new java.awt.FlowLayout());

        btnAgregarZona.setText("Agregar Zona");
        panel.add(btnAgregarZona);

        btnGenerarEntradas.setText("Generar Entradas");
        panel.add(btnGenerarEntradas);

        btnMostrar.setText("Mostrar Entradas");
        panel.add(btnMostrar);

        btnVender.setText("Vender Entrada");
        panel.add(btnVender);

        btnSalir.setText("Salir");
        panel.add(btnSalir);

        getContentPane().add(panel, java.awt.BorderLayout.PAGE_START);

        txtArea.setColumns(40);
        txtArea.setRows(15);
        txtArea.setEditable(false);
        jScrollPane1.setViewportView(txtArea);

        getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pack();
    }

    public javax.swing.JButton getBtnAgregarZona(){ return btnAgregarZona; }
    public javax.swing.JButton getBtnGenerarEntradas(){ return btnGenerarEntradas; }
    public javax.swing.JButton getBtnMostrar(){ return btnMostrar; }
    public javax.swing.JButton getBtnVender(){ return btnVender; }
    public javax.swing.JButton getBtnSalir(){ return btnSalir; }
    public javax.swing.JTextArea getTxtArea(){ return txtArea; }

    private javax.swing.JButton btnAgregarZona;
    private javax.swing.JButton btnGenerarEntradas;
    private javax.swing.JButton btnMostrar;
    private javax.swing.JButton btnVender;
    private javax.swing.JButton btnSalir;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panel;
    private javax.swing.JTextArea txtArea;
}
