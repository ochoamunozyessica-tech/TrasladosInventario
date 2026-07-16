package vista;

import dao.AlmacenDAO;
import modelo.Almacen;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmAlmacenes extends javax.swing.JFrame {

    private final AlmacenDAO almacenDAO;
    private DefaultTableModel modeloTabla;

    // Componentes de la interfaz
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtUbicacion;
    
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    
    private JTable tblAlmacenes;

    public FrmAlmacenes() {
        almacenDAO = new AlmacenDAO();
        initComponents();
        txtId.setVisible(false); 
        inicializarTabla();
        listarAlmacenesEnTabla();
        
        setTitle("Gestión de Almacenes");
        setSize(800, 380);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar pantalla
    }

    private void inicializarTabla() {
        String[] columnas = {"ID", "Nombre", "Ubicación"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Desactiva edición manual sobre las celdas
            }
        };
        tblAlmacenes.setModel(modeloTabla);
    }

    private void listarAlmacenesEnTabla() {
        modeloTabla.setRowCount(0);
        List<Almacen> lista = almacenDAO.listar();
        for (Almacen a : lista) {
            Object[] fila = {
                a.getId(),
                a.getNombre(),
                a.getUbicacion()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtUbicacion.setText("");
    }

    private void initComponents() {
        // Inicializar Campos
        txtId = new JTextField();
        txtNombre = new JTextField(15);
        txtUbicacion = new JTextField(15);

        // Inicializar Botones
        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        // Inicializar Tabla
        tblAlmacenes = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblAlmacenes);

        // --- DISTRIBUCIÓN GRÁFICA ---
        this.setLayout(new BorderLayout(15, 15));
        
        // Panel Lateral Izquierdo (Formulario)
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        // ID Oculto
        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(new JLabel(""), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtId, gbc);

        // Nombre
        gbc.gridx = 0; gbc.gridy = 1;
        panelFormulario.add(new JLabel("Nombre Almacén:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtNombre, gbc);

        // Ubicación
        gbc.gridx = 0; gbc.gridy = 2;
        panelFormulario.add(new JLabel("Ubicación:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(txtUbicacion, gbc);

        // Botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 8, 8));
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panelFormulario.add(panelBotones, gbc);

        // Ensamblar en el Frame principal
        this.add(panelFormulario, BorderLayout.WEST);
        this.add(scrollPane, BorderLayout.CENTER);

        // --- ASOCIACIÓN DE EVENTOS ---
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

        tblAlmacenes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAlmacenesMouseClicked(evt);
            }
        });
    }

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        if (txtNombre.getText().trim().isEmpty() || txtUbicacion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Almacen a = new Almacen();
        a.setNombre(txtNombre.getText().trim());
        a.setUbicacion(txtUbicacion.getText().trim());

        if (almacenDAO.registrar(a)) {
            JOptionPane.showMessageDialog(this, "¡Almacén registrado con éxito!");
            limpiarCampos();
            listarAlmacenesEnTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar el almacén.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                          

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {                                              
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un almacén de la tabla para modificar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (txtNombre.getText().trim().isEmpty() || txtUbicacion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Los campos no pueden estar vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Almacen a = new Almacen();
        a.setId(Integer.parseInt(txtId.getText()));
        a.setNombre(txtNombre.getText().trim());
        a.setUbicacion(txtUbicacion.getText().trim());

        if (almacenDAO.actualizar(a)) {
            JOptionPane.showMessageDialog(this, "Almacén actualizado correctamente.");
            limpiarCampos();
            listarAlmacenesEnTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar el almacén.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                             

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {                                            
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un almacén de la tabla para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmar = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este almacén?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText());
            if (almacenDAO.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Almacén eliminado correctamente.");
                limpiarCampos();
                listarAlmacenesEnTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el almacén.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }                                           

    private void tblAlmacenesMouseClicked(java.awt.event.MouseEvent evt) {                                          
        int filaSeleccionada = tblAlmacenes.getSelectedRow();
        if (filaSeleccionada >= 0) {
            txtId.setText(modeloTabla.getValueAt(filaSeleccionada, 0).toString());
            txtNombre.setText(modeloTabla.getValueAt(filaSeleccionada, 1).toString());
            txtUbicacion.setText(modeloTabla.getValueAt(filaSeleccionada, 2).toString());
        }
    }                                         

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        limpiarCampos();
    }                                          

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmAlmacenes().setVisible(true);
            }
        });
    }
}