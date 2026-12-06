package Contactos;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaPrincipal extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel lblNombre, lblNumero;
    private JTextField txtNombre, txtNumero;
    private JButton btnCreate, btnRead, btnUpdate, btnDelete, btnClear;
    private GestorContactos gestor;

    public VentanaPrincipal() {
        gestor = new GestorContactos();
        inicio();
        setTitle("Gestión de Contactos - CRUD");
        setSize(420, 210);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(25, 25, 80, 25);
        txtNombre = new JTextField();
        txtNombre.setBounds(110, 25, 270, 25);

        lblNumero = new JLabel("Número:");
        lblNumero.setBounds(25, 65, 80, 25);
        txtNumero = new JTextField();
        txtNumero.setBounds(110, 65, 270, 25);

        btnCreate = new JButton("Create");
        btnCreate.setBounds(20, 115, 85, 28);
        btnCreate.addActionListener(this);

        btnRead = new JButton("Read");
        btnRead.setBounds(115, 115, 85, 28);
        btnRead.addActionListener(this);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(210, 115, 85, 28);
        btnUpdate.addActionListener(this);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(305, 115, 85, 28);
        btnDelete.addActionListener(this);

        btnClear = new JButton("Limpiar campos");
        btnClear.setBounds(135, 150, 145, 23);
        btnClear.addActionListener(this);

        contenedor.add(lblNombre);
        contenedor.add(txtNombre);
        contenedor.add(lblNumero);
        contenedor.add(txtNumero);
        contenedor.add(btnCreate);
        contenedor.add(btnRead);
        contenedor.add(btnUpdate);
        contenedor.add(btnDelete);
        contenedor.add(btnClear);
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtNumero.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == btnCreate) {
                String nombre = txtNombre.getText().trim();
                long numero = Long.parseLong(txtNumero.getText().trim());
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Ingrese un nombre válido.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String mensaje = gestor.crearContacto(nombre, numero);
                JOptionPane.showMessageDialog(this, mensaje, "Create", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
            }

            if (e.getSource() == btnRead) {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Ingrese el nombre a buscar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Contacto c = gestor.leerContacto(nombre);
                if (c != null) {
                    txtNombre.setText(c.getNombre());
                    txtNumero.setText(String.valueOf(c.getNumero()));
                    JOptionPane.showMessageDialog(this, "Contacto encontrado.", "Read", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "El contacto no fue encontrado.", "Read", JOptionPane.INFORMATION_MESSAGE);
                }
            }

            if (e.getSource() == btnUpdate) {
                String nombre = txtNombre.getText().trim();
                long numero = Long.parseLong(txtNumero.getText().trim());
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Ingrese el nombre del contacto a actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String mensaje = gestor.actualizarContacto(nombre, numero);
                JOptionPane.showMessageDialog(this, mensaje, "Update", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
            }

            if (e.getSource() == btnDelete) {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Ingrese el nombre del contacto a eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String mensaje = gestor.eliminarContacto(nombre);
                JOptionPane.showMessageDialog(this, mensaje, "Delete", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
            }

            if (e.getSource() == btnClear) {
                limpiarCampos();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Número debe ser numérico.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
