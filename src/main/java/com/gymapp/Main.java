package com.gymapp;

import com.gymapp.service.RegisterService;
import com.gymapp.service.LoginService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    public static void main(String[] args) {
        // Crear ventana principal
        JFrame frame = new JFrame("Gestión de Clientes - GymApp");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Centrar ventana
        frame.setLayout(null);

        // Servicios
        RegisterService registerService = new RegisterService();
        LoginService loginService = new LoginService();

        // Labels y campos
        JLabel lblUsername = new JLabel("Usuario:");
        lblUsername.setBounds(50, 30, 100, 25);
        frame.add(lblUsername);

        JTextField txtUsername = new JTextField();
        txtUsername.setBounds(150, 30, 180, 25);
        frame.add(txtUsername);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(50, 70, 100, 25);
        frame.add(lblCorreo);

        JTextField txtCorreo = new JTextField();
        txtCorreo.setBounds(150, 70, 180, 25);
        frame.add(txtCorreo);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(50, 110, 100, 25);
        frame.add(lblPassword);

        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 110, 180, 25);
        frame.add(txtPassword);

        // Botones
        JButton btnRegister = new JButton("Registrar");
        btnRegister.setBounds(50, 160, 120, 30);
        frame.add(btnRegister);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(210, 160, 120, 30);
        frame.add(btnLogin);

        // Acción botón Registrar
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText().trim();
                String correo = txtCorreo.getText().trim();
                String password = new String(txtPassword.getPassword()).trim();

                String resultado = registerService.register(username, correo, password);
                JOptionPane.showMessageDialog(frame, resultado);
            }
        });

        // Acción botón Login
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText().trim();
                String password = new String(txtPassword.getPassword()).trim();

                String resultado = loginService.login(username, password);

                // Mostrar mensaje correcto según resultado
                JOptionPane.showMessageDialog(frame, resultado);
            }
        });

        // Mostrar ventana
        frame.setVisible(true);
    }
}
