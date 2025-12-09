package com.gymapp.ui;

import javax.swing.*;
import java.awt.*;

public class ClienteFrame extends JFrame {

    private JTable tablaClientes;
    private JScrollPane scrollPane;
    private JButton btnCerrar;

    public ClienteFrame() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Gestión de Clientes - GymApp");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tablaClientes = new JTable();
        scrollPane = new JScrollPane(tablaClientes);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnCerrar);

        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Llamamos al método (aunque aún no hace nada)
        cargarClientesEnTabla();
    }

    private void cargarClientesEnTabla() {
        // TODO: Aquí se cargará el CRUD más adelante
        System.out.println("Cargar clientes (CRUD pendiente)");
    }
}
