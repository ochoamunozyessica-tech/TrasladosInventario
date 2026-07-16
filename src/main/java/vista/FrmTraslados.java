package vista;

import dao.TrasladoDAO;
import modelo.Traslado;
import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class FrmTraslados extends javax.swing.JFrame {

    private final TrasladoDAO trasladoDAO;

    // Componentes de la interfaz
    private JTextField txtProductoId;
    private JTextField txtOrigenId;
    private JTextField txtDestinoId;
    private JTextField txtCantidad;
    private JButton btnProcesar;
    private JButton btnLimpiar;

    public FrmTraslados() {
        trasladoDAO = new TrasladoDAO();
        initComponents();
        
        setTitle("Registrar Traslado de Inventario");
        setSize(450, 320);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
    }

    private void initComponents() {
        // Inicializar campos de entrada
        txtProductoId = new JTextField(10);
        txtOrigenId = new JTextField(10);
        txtDestinoId = new JTextField(10);
        txtCantidad = new JTextField(10);

        // Inicializar botones
        btnProcesar = new JButton("🔄 Procesar Traslado");
        btnLimpiar = new JButton("Limpiar");

        
        this.setLayout(new BorderLayout());
        
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Movimiento"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        // Fila 1: ID Producto
        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(new JLabel("ID Producto:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtProductoId, gbc);

        // Fila 2: Almacén Origen
        gbc.gridx = 0; gbc.gridy = 1;
        panelFormulario.add(new JLabel("ID Almacén Origen:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtOrigenId, gbc);

        // Fila 3: Almacén Destino
        gbc.gridx = 0; gbc.gridy = 2;
        panelFormulario.add(new JLabel("ID Almacén Destino:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtDestinoId, gbc);

        // Fila 4: Cantidad
        gbc.gridx = 0; gbc.gridy = 3;
        panelFormulario.add(new JLabel("Cantidad a Mover:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtCantidad, gbc);

        // Fila 5: Panel de Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelBotones.add(btnProcesar);
        panelBotones.add(btnLimpiar);

        this.add(panelFormulario, BorderLayout.CENTER);
        this.add(panelBotones, BorderLayout.SOUTH);

        // --- ASOCIACIÓN DE EVENTOS ---
        btnProcesar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProcesarActionPerformed(evt);
            }
        });

        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
    }

    private void btnProcesarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            // Validar campos vacíos
            if (txtProductoId.getText().trim().isEmpty() || 
                txtOrigenId.getText().trim().isEmpty() || 
                txtDestinoId.getText().trim().isEmpty() || 
                txtCantidad.getText().trim().isEmpty()) {
                
                JOptionPane.showMessageDialog(this, "Por favor complete todos los campos.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int productoId = Integer.parseInt(txtProductoId.getText().trim());
            int origenId = Integer.parseInt(txtOrigenId.getText().trim());
            int destinoId = Integer.parseInt(txtDestinoId.getText().trim());
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());

            if (origenId == destinoId) {
                JOptionPane.showMessageDialog(this, "El almacén de origen y destino no pueden ser el mismo.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad a trasladar debe ser mayor a cero.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Crear objeto Traslado con la fecha de hoy
            Traslado t = new Traslado();
            t.setProductoId(productoId);
            t.setAlmacenesOrigen(origenId);
            t.setAlmacenesDestino(destinoId);
            t.setCantidad(cantidad);
            t.setFecha(new Date(System.currentTimeMillis())); // Fecha actual del sistema

            // Registrar en base de datos
            if (trasladoDAO.registrar(t)) {
                JOptionPane.showMessageDialog(this, "¡Traslado procesado y registrado con éxito!");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al procesar el traslado en la Base de Datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben contener valores numéricos enteros.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtProductoId.setText("");
        txtOrigenId.setText("");
        txtDestinoId.setText("");
        txtCantidad.setText("");
    }

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {
        limpiarCampos();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmTraslados().setVisible(true);
            }
        });
    }
}
