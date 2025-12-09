package com.gymapp.ui;

import com.gymapp.service.LoginService;
import com.gymapp.service.RegisterService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {

    private JTextField tfUsername;
    private JPasswordField pfPassword;
    private JButton btnLogin, btnRegister;
    private LoginService loginService;
    private RegisterService registerService;

    public LoginFrame() {
        super("Login - GymApp");
        loginService = new LoginService();
        registerService = new RegisterService();

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);

        // Usuario
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Usuario:"), gbc);
        tfUsername = new JTextField(15);
        gbc.gridx = 1;
        add(tfUsername, gbc);

        // Contraseña
        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Contraseña:"), gbc);
        pfPassword = new JPasswordField(15);
        gbc.gridx = 1;
        add(pfPassword, gbc);

        // Botón Login
        btnLogin = new JButton("Login");
        gbc.gridx = 0; gbc.gridy = 2;
        add(btnLogin, gbc);

        // Botón Register
        btnRegister = new JButton("Registrar");
        gbc.gridx = 1;
        add(btnRegister, gbc);

        // Eventos
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = tfUsername.getText().trim();
                String password = new String(pfPassword.getPassword()).trim();

                // Login devuelve String, no boolean
                String resultado = loginService.login(usuario, password);
                JOptionPane.showMessageDialog(LoginFrame.this, resultado);
            }
        });

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = tfUsername.getText().trim();
                String password = new String(pfPassword.getPassword()).trim();
                String correo = JOptionPane.showInputDialog(LoginFrame.this, "Ingrese correo:");

                // Validar que el usuario ingresó correo
                if(correo == null || correo.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Correo vacío");
                    return;
                }

                String resultado = registerService.register(usuario, correo, password);
                JOptionPane.showMessageDialog(LoginFrame.this, resultado);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Para probar directamente
    public static void main(String[] args) {
        new LoginFrame();
    }
}
