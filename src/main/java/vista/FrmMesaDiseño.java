
package vista;

import controlador.ControladorRestaurante;
import modelo.Mesa;
import modelo.Producto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 *
 * @author Oblivion
 */
public class FrmMesaDiseño extends javax.swing.JFrame {

    private final ControladorRestaurante controlador;
    private DefaultTableModel tablaModelo;

    public FrmMesaDiseño() {
        this.controlador = null;
        initComponents();
        configurarTabla();
    }

    public FrmMesaDiseño(ControladorRestaurante controlador) {
        this.controlador = controlador;
        initComponents();
        configurarTabla();
        setTitle("Sistema de Mesas - Restaurante (Diseño)");
        setSize(950, 700);
        setLocationRelativeTo(null);
        if (controlador != null) {
            cargarProductos();
            actualizarTabla();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        panelMesa = new javax.swing.JPanel();
        lblNumeroMesa = new javax.swing.JLabel();
        txtNumeroMesa = new javax.swing.JTextField();
        lblCapacidad = new javax.swing.JLabel();
        txtCapacidad = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnModificarCapacidad = new javax.swing.JButton();
        btnLiberar = new javax.swing.JButton();
        btnEliminarMesa = new javax.swing.JButton();
        lblNota = new javax.swing.JLabel();
        panelPedido = new javax.swing.JPanel();
        lblMesaPedido = new javax.swing.JLabel();
        txtMesaPedido = new javax.swing.JTextField();
        lblProducto = new javax.swing.JLabel();
        cmbProducto = new javax.swing.JComboBox();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnAsignar = new javax.swing.JButton();
        panelProductos = new javax.swing.JPanel();
        btnAgregarProducto = new javax.swing.JButton();
        btnModificarProducto = new javax.swing.JButton();
        btnEliminarProducto = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        lblEstado = new javax.swing.JLabel();
        btnActualizar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Mesas - Restaurante (Diseño)");
        setMinimumSize(new java.awt.Dimension(950, 700));
        getContentPane().setLayout(null);

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("SISTEMA DE GESTIÓN DE MESAS");
        getContentPane().add(lblTitulo);
        lblTitulo.setBounds(0, 10, 950, 30);

        panelMesa.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Mesa", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("SansSerif", 1, 12))); // NOI18N
        panelMesa.setLayout(null);

        lblNumeroMesa.setText("Número de mesa:");
        panelMesa.add(lblNumeroMesa);
        lblNumeroMesa.setBounds(15, 30, 120, 25);
        panelMesa.add(txtNumeroMesa);
        txtNumeroMesa.setBounds(140, 30, 200, 25);

        lblCapacidad.setText("Capacidad:");
        panelMesa.add(lblCapacidad);
        lblCapacidad.setBounds(15, 65, 120, 25);
        panelMesa.add(txtCapacidad);
        txtCapacidad.setBounds(140, 65, 200, 25);

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        panelMesa.add(btnRegistrar);
        btnRegistrar.setBounds(15, 105, 100, 30);

        btnModificarCapacidad.setText("Modificar capacidad");
        btnModificarCapacidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarCapacidadActionPerformed(evt);
            }
        });
        panelMesa.add(btnModificarCapacidad);
        btnModificarCapacidad.setBounds(120, 105, 160, 30);

        btnLiberar.setText("Liberar");
        btnLiberar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLiberarActionPerformed(evt);
            }
        });
        panelMesa.add(btnLiberar);
        btnLiberar.setBounds(285, 105, 80, 30);

        btnEliminarMesa.setText("Eliminar");
        btnEliminarMesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarMesaActionPerformed(evt);
            }
        });
        panelMesa.add(btnEliminarMesa);
        btnEliminarMesa.setBounds(370, 105, 80, 30);

        lblNota.setFont(new java.awt.Font("SansSerif", 2, 11)); // NOI18N
        lblNota.setText("Pedido inicial opcional: usa Producto y Cantidad.");
        panelMesa.add(lblNota);
        lblNota.setBounds(15, 150, 430, 25);

        getContentPane().add(panelMesa);
        panelMesa.setBounds(10, 50, 460, 200);

        panelPedido.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Pedido", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("SansSerif", 1, 12))); // NOI18N
        panelPedido.setLayout(null);

        lblMesaPedido.setText("Mesa:");
        panelPedido.add(lblMesaPedido);
        lblMesaPedido.setBounds(15, 30, 80, 25);
        panelPedido.add(txtMesaPedido);
        txtMesaPedido.setBounds(100, 30, 200, 25);

        lblProducto.setText("Producto:");
        panelPedido.add(lblProducto);
        lblProducto.setBounds(15, 65, 80, 25);
        panelPedido.add(cmbProducto);
        cmbProducto.setBounds(100, 65, 300, 25);

        lblCantidad.setText("Cantidad:");
        panelPedido.add(lblCantidad);
        lblCantidad.setBounds(15, 100, 80, 25);
        panelPedido.add(txtCantidad);
        txtCantidad.setBounds(100, 100, 200, 25);

        btnAsignar.setText("Asignar pedido");
        btnAsignar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignarActionPerformed(evt);
            }
        });
        panelPedido.add(btnAsignar);
        btnAsignar.setBounds(15, 140, 130, 30);

        getContentPane().add(panelPedido);
        panelPedido.setBounds(480, 50, 460, 200);

        panelProductos.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Productos", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("SansSerif", 1, 12))); // NOI18N
        panelProductos.setLayout(null);

        btnAgregarProducto.setText("Agregar");
        btnAgregarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarProductoActionPerformed(evt);
            }
        });
        panelProductos.add(btnAgregarProducto);
        btnAgregarProducto.setBounds(15, 25, 90, 30);

        btnModificarProducto.setText("Modificar");
        btnModificarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarProductoActionPerformed(evt);
            }
        });
        panelProductos.add(btnModificarProducto);
        btnModificarProducto.setBounds(115, 25, 100, 30);

        btnEliminarProducto.setText("Eliminar");
        btnEliminarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarProductoActionPerformed(evt);
            }
        });
        panelProductos.add(btnEliminarProducto);
        btnEliminarProducto.setBounds(225, 25, 90, 30);

        getContentPane().add(panelProductos);
        panelProductos.setBounds(10, 260, 930, 70);

        scrollTabla.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Mesas registradas", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("SansSerif", 1, 12))); // NOI18N

        tabla.setRowHeight(22);
        scrollTabla.setViewportView(tabla);

        getContentPane().add(scrollTabla);
        scrollTabla.setBounds(10, 340, 930, 250);

        lblEstado.setText("Listo.");
        getContentPane().add(lblEstado);
        lblEstado.setBounds(10, 600, 600, 25);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(750, 600, 100, 30);

        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        getContentPane().add(btnSalir);
        btnSalir.setBounds(860, 600, 80, 30);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void configurarTabla() {
        tablaModelo = new DefaultTableModel(
                new String[]{"Número", "Capacidad", "Estado", "Consumo", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla.setModel(tablaModelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(22);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                int fila = tabla.getSelectedRow();
                int numero = (int) tablaModelo.getValueAt(fila, 0);
                int capacidad = (int) tablaModelo.getValueAt(fila, 1);
                txtNumeroMesa.setText(String.valueOf(numero));
                txtMesaPedido.setText(String.valueOf(numero));
                txtCapacidad.setText(String.valueOf(capacidad));
                lblEstado.setText("Mesa seleccionada: " + numero);
            }
        });
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int numero = Integer.parseInt(txtNumeroMesa.getText().trim());
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
            if (numero <= 0 || capacidad <= 0) {
                JOptionPane.showMessageDialog(this, "Número y capacidad deben ser mayores a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean ok = controlador.registrarMesa(numero, capacidad);
            if (ok) {
                String seleccion = (String) cmbProducto.getSelectedItem();
                String cantStr = txtCantidad.getText().trim();
                if (seleccion != null && !cantStr.isEmpty()) {
                    try {
                        int cantidad = Integer.parseInt(cantStr);
                        if (cantidad > 0) {
                            controlador.asignarPedido(numero, seleccion.split(" - ")[0], cantidad);
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
                actualizarTabla();
                limpiarMesa();
                lblEstado.setText("Mesa " + numero + " registrada correctamente.");
            } else {
                JOptionPane.showMessageDialog(this, "La mesa " + numero + " ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número y capacidad deben ser enteros.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnModificarCapacidadActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int numero = Integer.parseInt(txtNumeroMesa.getText().trim());
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
            if (capacidad <= 0) {
                JOptionPane.showMessageDialog(this, "La capacidad debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (controlador.modificarCapacidad(numero, capacidad)) {
                actualizarTabla();
                lblEstado.setText("Capacidad de la mesa " + numero + " actualizada.");
            } else {
                JOptionPane.showMessageDialog(this, "La mesa " + numero + " no existe.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número y capacidad deben ser enteros.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnLiberarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int numero = Integer.parseInt(txtNumeroMesa.getText().trim());
            if (controlador.liberarMesa(numero)) {
                actualizarTabla();
                lblEstado.setText("Mesa " + numero + " liberada.");
            } else {
                JOptionPane.showMessageDialog(this, "La mesa " + numero + " no existe.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número de mesa debe ser entero.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnEliminarMesaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int numero = Integer.parseInt(txtNumeroMesa.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar la mesa " + numero + " y sus pedidos?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;
            if (controlador.eliminarMesa(numero)) {
                actualizarTabla();
                limpiarMesa();
                lblEstado.setText("Mesa " + numero + " eliminada.");
            } else {
                JOptionPane.showMessageDialog(this, "La mesa " + numero + " no existe.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número de mesa debe ser entero.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnAsignarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int numeroMesa = Integer.parseInt(txtMesaPedido.getText().trim());
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String seleccion = (String) cmbProducto.getSelectedItem();
            if (seleccion == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un producto.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (controlador.asignarPedido(numeroMesa, seleccion.split(" - ")[0], cantidad)) {
                actualizarTabla();
                lblEstado.setText("Pedido asignado a la mesa " + numeroMesa + ".");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo asignar (la mesa no existe).", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Mesa y cantidad deben ser enteros.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnAgregarProductoActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = JOptionPane.showInputDialog(this, "Código del producto:");
            if (codigo == null || codigo.trim().isEmpty()) return;
            String nombre = JOptionPane.showInputDialog(this, "Nombre del producto:");
            if (nombre == null || nombre.trim().isEmpty()) return;
            String precioStr = JOptionPane.showInputDialog(this, "Precio:");
            if (precioStr == null || precioStr.trim().isEmpty()) return;
            double precio = Double.parseDouble(precioStr.trim());
            if (precio < 0) {
                JOptionPane.showMessageDialog(this, "El precio no puede ser negativo.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (controlador.registrarProducto(codigo.trim(), nombre.trim(), precio)) {
                cargarProductos();
                lblEstado.setText("Producto agregado: " + codigo);
            } else {
                JOptionPane.showMessageDialog(this, "El producto " + codigo + " ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El precio debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnModificarProductoActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String codigo = JOptionPane.showInputDialog(this, "Código del producto a modificar:");
            if (codigo == null || codigo.trim().isEmpty()) return;
            String nombre = JOptionPane.showInputDialog(this, "Nuevo nombre:");
            if (nombre == null || nombre.trim().isEmpty()) return;
            String precioStr = JOptionPane.showInputDialog(this, "Nuevo precio:");
            if (precioStr == null || precioStr.trim().isEmpty()) return;
            double precio = Double.parseDouble(precioStr.trim());
            if (controlador.modificarProducto(codigo.trim(), nombre.trim(), precio)) {
                cargarProductos();
                lblEstado.setText("Producto modificado: " + codigo);
            } else {
                JOptionPane.showMessageDialog(this, "El producto no existe.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El precio debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnEliminarProductoActionPerformed(java.awt.event.ActionEvent evt) {
        String codigo = JOptionPane.showInputDialog(this, "Código del producto a eliminar:");
        if (codigo == null || codigo.trim().isEmpty()) return;
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar el producto " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        if (controlador.eliminarProducto(codigo.trim())) {
            cargarProductos();
            lblEstado.setText("Producto eliminado: " + codigo);
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar (no existe o está en uso).", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        actualizarTabla();
        lblEstado.setText("Tabla actualizada.");
    }

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void cargarProductos() {
        cmbProducto.removeAllItems();
        for (Producto p : controlador.listarProductos()) {
            cmbProducto.addItem(p.getCodigo() + " - " + p.getNombre());
        }
    }

    private void actualizarTabla() {
        tablaModelo.setRowCount(0);
        for (Mesa m : controlador.listarMesas()) {
            String consumo = "Ninguno";
            String total = "-";
            if (!m.getPedidos().isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < m.getPedidos().size(); i++) {
                    if (i > 0) sb.append("; ");
                    sb.append(m.getPedidos().get(i).getProducto().getNombre())
                      .append(" x").append(m.getPedidos().get(i).getCantidad());
                }
                consumo = sb.toString();
                total = String.valueOf(m.calcularTotal());
            }
            tablaModelo.addRow(new Object[]{
                    m.getNumeroMesa(), m.getCapacidad(),
                    m.estaDisponible() ? "DISPONIBLE" : "OCUPADA",
                    consumo, total
            });
        }
    }

    private void limpiarMesa() {
        txtNumeroMesa.setText("");
        txtCapacidad.setText("");
        txtMesaPedido.setText("");
        txtCantidad.setText("");
        txtNumeroMesa.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregarProducto;
    private javax.swing.JButton btnAsignar;
    private javax.swing.JButton btnEliminarMesa;
    private javax.swing.JButton btnEliminarProducto;
    private javax.swing.JButton btnLiberar;
    private javax.swing.JButton btnModificarCapacidad;
    private javax.swing.JButton btnModificarProducto;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JComboBox cmbProducto;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCapacidad;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblMesaPedido;
    private javax.swing.JLabel lblNota;
    private javax.swing.JLabel lblNumeroMesa;
    private javax.swing.JLabel lblProducto;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelMesa;
    private javax.swing.JPanel panelPedido;
    private javax.swing.JPanel panelProductos;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCapacidad;
    private javax.swing.JTextField txtMesaPedido;
    private javax.swing.JTextField txtNumeroMesa;
    // End of variables declaration//GEN-END:variables
}
