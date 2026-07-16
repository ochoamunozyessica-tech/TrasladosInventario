package vista;

import dao.ProductoDAO;
import modelo.Producto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmProductos extends javax.swing.JFrame {

    private final ProductoDAO productoDAO;
    private DefaultTableModel modeloTabla;

    // Componentes de la interfaz
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtDescripcion;
    private JTextField txtStock;
    
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    
    private JTable tblProductos;

    public FrmProductos() {
        productoDAO = new ProductoDAO();
        initComponents();
        txtId.setVisible(false); // El ID es autoincremental, se mantiene oculto
        inicializarTabla();
        listarProductosEnTabla();
        
        setTitle("Gestión de Productos - Inventario");
        setSize(850, 400);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar pantalla
    }

    private void inicializarTabla() {
        String[] columnas = {"ID", "Nombre", "Descripción", "Stock"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Bloquea edición directa en celdas
            }
        };
        tblProductos.setModel(modeloTabla);
    }

    private void listarProductosEnTabla() {
        modeloTabla.setRowCount(0);
        List<Producto> lista = productoDAO.listar();
        for (Producto p : lista) {
            Object[] fila = {
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getStock()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtStock.setText("");
    }

    private void initComponents() {
        // Inicializar Componentes de Texto
        txtId = new JTextField();
        txtNombre = new JTextField(15);
        txtDescripcion = new JTextField(15);
        txtStock = new JTextField(15);

        // Inicializar Botones
        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        // Inicializar Tabla
        tblProductos = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblProductos);

        // --- DISEÑO DE LA INTERFAZ ---
        this.setLayout(new BorderLayout(15, 15));
        
        // Panel Izquierdo (Formulario de entrada de datos)
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        // Fila 0: ID (Oculto)
        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(new JLabel(""), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtId, gbc);

        // Fila 1: Nombre
        gbc.gridx = 0; gbc.gridy = 1;
        panelFormulario.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtNombre, gbc);

        // Fila 2: Descripción
        gbc.gridx = 0; gbc.gridy = 2;
        panelFormulario.add(new JLabel("Descripción:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtDescripcion, gbc);

        // Fila 3: Stock
        gbc.gridx = 0; gbc.gridy = 3;
        panelFormulario.add(new JLabel("Stock:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtStock, gbc);

        // Fila 4: Panel de Botones de Control
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 8, 8));
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        panelFormulario.add(panelBotones, gbc);

        // Agregar paneles al Frame principal
        this.add(panelFormulario, BorderLayout.WEST);
        this.add(scrollPane, BorderLayout.CENTER);

        
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        tblProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductosMouseClicked(evt);
            }
        });
    }

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        try {
            if (txtNombre.getText().trim().isEmpty() || txtStock.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre y Stock son campos obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Producto p = new Producto();
            p.setNombre(txtNombre.getText().trim());
            p.setDescripcion(txtDescripcion.getText().trim());
            p.setStock(Integer.parseInt(txtStock.getText().trim()));

            if (productoDAO.registrar(p)) {
                JOptionPane.showMessageDialog(this, "¡Producto registrado correctamente!");
                limpiarCampos();
                listarProductosEnTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar el producto en la Base de Datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El campo Stock debe ser un número entero válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }                                          

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {                                              
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla para actualizar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (txtNombre.getText().trim().isEmpty() || txtStock.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre y Stock son campos requeridos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            int stock = Integer.parseInt(txtStock.getText().trim());

            Producto p = new Producto(id, nombre, descripcion, stock);

            if (productoDAO.actualizar(p)) {
                JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.");
                limpiarCampos();
                listarProductosEnTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar el producto.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El campo Stock debe ser un número entero válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }                                             

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {                                            
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmar = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este producto?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText());
            if (productoDAO.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");
                limpiarCampos();
                listarProductosEnTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el producto.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }                                           

    private void tblProductosMouseClicked(java.awt.event.MouseEvent evt) {                                          
        int filaSeleccionada = tblProductos.getSelectedRow();
        if (filaSeleccionada >= 0) {
            txtId.setText(modeloTabla.getValueAt(filaSeleccionada, 0).toString());
            txtNombre.setText(modeloTabla.getValueAt(filaSeleccionada, 1).toString());
            txtDescripcion.setText(modeloTabla.getValueAt(filaSeleccionada, 2).toString());
            txtStock.setText(modeloTabla.getValueAt(filaSeleccionada, 3).toString());
        }
    }                                         

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        limpiarCampos();
    }                                          

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmProductos().setVisible(true);
            }
        });
    }
}