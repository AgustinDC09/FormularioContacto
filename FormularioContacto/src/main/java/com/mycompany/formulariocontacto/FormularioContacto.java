/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.formulariocontacto;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author Agustin Diaz
 */
public class FormularioContacto extends JFrame {
    // Componentes del formulario
    private JTextField txtNombre, txtApellido, txtDni, txtPasaporte, txtTel, txtCp, txtDomicilio;
    private JButton btnValidar, btnLimpiar, btnCerrar;

    public FormularioContacto() {
        // Configuración básica de la ventana [6, 7]
        super("Carga de contacto");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Para control manual del cierre [1]
        setLocationRelativeTo(null); // Centrar ventana (Mejora personal)

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout(10, 10));

        // Panel Central para los campos (GridLayout para simular el esquema) [8, 9]
        JPanel panelCampos = new JPanel(new GridLayout(7, 2, 5, 10));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Inicialización de campos con sus respectivas validaciones
        txtNombre = crearCampoAlfabetico(20);
        txtApellido = crearCampoAlfabetico(20);
        txtDni = crearCampoNumerico(8);
        txtPasaporte = new JTextField(9);
        txtTel = new JTextField();
        txtCp = crearCampoNumerico(4);
        txtDomicilio = new JTextField(50);

        // Agregado de componentes al panel [10]
        panelCampos.add(new JLabel("Nombre:")); panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Apellido:")); panelCampos.add(txtApellido);
        panelCampos.add(new JLabel("DNI:")); panelCampos.add(txtDni);
        panelCampos.add(new JLabel("Pasaporte:")); panelCampos.add(txtPasaporte);
        panelCampos.add(new JLabel("Teléfono:")); panelCampos.add(txtTel);
        panelCampos.add(new JLabel("Código Postal:")); panelCampos.add(txtCp);
        panelCampos.add(new JLabel("Domicilio:")); panelCampos.add(txtDomicilio);

        // Panel de Botones [9]
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnValidar = new JButton("Validar");
        btnLimpiar = new JButton("Limpiar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnValidar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        cp.add(panelCampos, BorderLayout.CENTER);
        cp.add(panelBotones, BorderLayout.SOUTH);

        configurarEventos();
    }

    // --- MÉTODOS DE VALIDACIÓN Y EVENTOS ---

    private void configurarEventos() {

        // 1. Validación de caracteres para Teléfono [11, 12]
        txtTel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!(Character.isDigit(c) || "+()- ".contains(String.valueOf(c)))) {
                    e.consume();
                }
            }
        });

        // 2. Acción del botón Validar [13, 14]
        btnValidar.addActionListener(e -> validarFormulario());

        // 3. Acción de Limpiar
        btnLimpiar.addActionListener(e -> {
            txtNombre.setText(""); txtApellido.setText(""); txtDni.setText("");
            txtPasaporte.setText(""); txtTel.setText(""); txtCp.setText(""); txtDomicilio.setText("");
        });

        // 4. Acción de Cerrar con confirmación [1]
        btnCerrar.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "¿Está seguro que desea salir?", "AVISO", JOptionPane.YES_NO_OPTION) == 0) {
                System.exit(0);
            }
        });
    }

    private JTextField crearCampoAlfabetico(int max) {
        JTextField tf = new JTextField();
        tf.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isLetter(e.getKeyChar()) || tf.getText().length() >= max) e.consume();
            }
        });
        return tf;
    }

    private JTextField crearCampoNumerico(int max) {
        JTextField tf = new JTextField();
        tf.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar()) || tf.getText().length() >= max) e.consume();
            }
        });
        return tf;
    }

    private void validarFormulario() {
     try {
         // Exclusión: no se pueden cargar ambos
         if (!txtDni.getText().isEmpty() && !txtPasaporte.getText().isEmpty()) {
             throw new Exception("Debe ingresar DNI o Pasaporte, no ambos.");
         }

         // Validación DNI
         if (!txtDni.getText().isEmpty()) {
             int dni = Integer.parseInt(txtDni.getText());
             if (dni < 10000000 || dni > 60000000) {
                 throw new Exception("DNI fuera de rango (10M - 60M).");
             }
         }

         // Validación Pasaporte
         if (!txtPasaporte.getText().isEmpty()) {
             String p = txtPasaporte.getText();
             if (!Character.isLetter(p.charAt(0)) || p.length() != 9) {
                 throw new Exception("Pasaporte inválido. Formato: Letra + 8 dígitos.");
             }
             int numP = Integer.parseInt(p.substring(1));
             if (numP < 10000000 || numP > 60000000) {
                 throw new Exception("Número de pasaporte fuera de rango.");
             }
         }

         // Validación Teléfono
         long digitosTel = txtTel.getText().chars().filter(Character::isDigit).count();
         if (digitosTel <= 6) throw new Exception("Teléfono debe tener más de 6 dígitos.");

         JOptionPane.showMessageDialog(this, "Carga realizada con éxito."); 
     } catch (Exception ex) {
         JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Validación", JOptionPane.ERROR_MESSAGE);
     }
    }


    public static void main(String[] args) {
        new FormularioContacto().setVisible(true);
    }
}
