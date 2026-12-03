
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class CursosEstudiante extends JFrame {

    // Atributos
    private JLabel lblTitulo;
    private JLabel lblBienvenida;
    private JLabel lblCurso1;
    private JLabel lblCurso2;
    private JLabel lblCurso3;

    private JButton btnRegresar;

    // Constructor
    public CursosEstudiante(String usuario) {

        setTitle("Cursos Disponibles");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Titulo
        lblTitulo = new JLabel("Cursos Disponibles");
        lblTitulo.setBounds(130, 25, 300, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        // Bienvenida
        lblBienvenida = new JLabel("Estudiante: " + usuario);
        lblBienvenida.setBounds(50, 75, 300, 25);

        // Lista de cursos
        lblCurso1 = new JLabel("1. Programacion I");
        lblCurso1.setBounds(70, 120, 250, 25);

        lblCurso2 = new JLabel("2. Base de Datos");
        lblCurso2.setBounds(70, 160, 250, 25);

        lblCurso3 = new JLabel("3. Programacion II");
        lblCurso3.setBounds(70, 200, 250, 25);

        // Boton regresar
        btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(170, 260, 140, 30);

        btnRegresar.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                MenuEstudiante ventana = new MenuEstudiante(usuario);
                ventana.setVisible(true);

                dispose();

            }
        });

        // Agregar componentes al panel
        panel.add(lblTitulo);
        panel.add(lblBienvenida);
        panel.add(lblCurso1);
        panel.add(lblCurso2);
        panel.add(lblCurso3);
        panel.add(btnRegresar);

        add(panel);
    }
}
