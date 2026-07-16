package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPrincipal extends JFrame {

    private JLabel lblTitulo;
    private JButton btnProductos;
    private JButton btnAlmacenes;
    private JButton btnTraslados;
    private JButton btnSalir;
    private JPanel panelPrincipal;

    public MenuPrincipal() {
        initComponents();
        setTitle("Menú Principal - Sistema de Inventarios");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana en pantalla
    }

    private void initComponents() {
        panelPrincipal = new JPanel();
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        
        panelPrincipal.setLayout(new GridBagLayout());
        panelPrincipal.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0); // Espacio entre elementos
        gbc.gridx = 0;

        // 1. Título de la Aplicación
        lblTitulo = new JLabel("SISTEMA DE INVENTARIO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(30, 50, 90));
        gbc.gridy = 0;
        panelPrincipal.add(lblTitulo, gbc);

        // Separador visual
        JSeparator separador = new JSeparator();
        gbc.gridy = 1;
        panelPrincipal.add(separador, gbc);

        // Estilo común para los botones
        Font fuenteBotones = new Font("Tahoma", Font.BOLD, 14);
        Dimension dimensionBotones = new Dimension(250, 40);

       // 2. Botón Productos
        btnProductos = new JButton("Gestionar Productos");
        btnProductos.setFont(fuenteBotones);
        btnProductos.setPreferredSize(dimensionBotones);
        gbc.gridy = 2;
        panelPrincipal.add(btnProductos, gbc);

        // 3. Botón Almacenes
        btnAlmacenes = new JButton("Gestionar Almacenes");
        btnAlmacenes.setFont(fuenteBotones);
        btnAlmacenes.setPreferredSize(dimensionBotones);
        gbc.gridy = 3;
        panelPrincipal.add(btnAlmacenes, gbc);

        // 4. Botón Traslados
        btnTraslados = new JButton("Traslados de Inventario");
        btnTraslados.setFont(fuenteBotones);
        btnTraslados.setPreferredSize(dimensionBotones);
        gbc.gridy = 4;
        panelPrincipal.add(btnTraslados, gbc);

        // 5. Botón Salir
        btnSalir = new JButton("Cerrar Sesión");
        btnSalir.setFont(fuenteBotones);
        btnSalir.setPreferredSize(dimensionBotones);
        btnSalir.setForeground(Color.RED);
        gbc.gridy = 5;
        panelPrincipal.add(btnSalir, gbc);
        
     
        add(panelPrincipal);

      

        // Evento para abrir Productos
        btnProductos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirFormularioDinamico("vista.FrmProductos", "Productos");
            }
        });

        // Evento para abrir Almacenes
        btnAlmacenes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirFormularioDinamico("vista.FrmAlmacenes", "Almacenes");
            }
        });

        // Evento para abrir Traslados
        btnTraslados.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirFormularioDinamico("vista.FrmTraslados", "Traslados");
            }
        });

        // Evento para Cerrar Sesión (vuelve al Login)
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                Login login = new Login();
                login.setVisible(true);
                login.setLocationRelativeTo(null);
            }
        });
    }

    
    private void abrirFormularioDinamico(String rutaClase, String nombreModulo) {
        try {
            Class<?> claseForm = Class.forName(rutaClase);
            JFrame instanciaForm = (JFrame) claseForm.getDeclaredConstructor().newInstance();
            instanciaForm.setVisible(true);
            instanciaForm.setLocationRelativeTo(null);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, 
                "La pantalla de " + nombreModulo + " aún no está integrada o creada en el paquete 'vista'.", 
                "Módulo en Desarrollo", 
                JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error al abrir la pantalla de " + nombreModulo + ": " + ex.getMessage(), 
                "Error de Carga", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuPrincipal().setVisible(true);
            }
        });
    }
}