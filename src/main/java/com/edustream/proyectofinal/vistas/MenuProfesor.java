
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class MenuProfesor extends JFrame {

    public MenuProfesor() {

        setTitle("Panel del Profesor");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Panel del Profesor");
        titulo.setBounds(130, 30, 200, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo);

        JButton btnEstudiantes = new JButton("Consultar estudiantes");
        btnEstudiantes.setBounds(110, 100, 220, 40);
        panel.add(btnEstudiantes);

        JButton btnCursos = new JButton("Gestionar cursos");
        btnCursos.setBounds(110, 160, 220, 40);
        panel.add(btnCursos);

        JButton btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.setBounds(110, 230, 220, 40);
        panel.add(btnCerrar);

       btnEstudiantes.addActionListener(new java.awt.event.ActionListener() {
    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {

        EstudiantesProfesor ventana = new EstudiantesProfesor();
        ventana.setVisible(true);
        dispose();

    }
});

        btnCursos.addActionListener(new java.awt.event.ActionListener() {
    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {

        GestionCursosProfesor ventana = new GestionCursosProfesor();
        ventana.setVisible(true);
        dispose();

    }
});

        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                Login ventana = new Login();
                ventana.setVisible(true);
                dispose();
            }
        });

        add(panel);
    }
}

