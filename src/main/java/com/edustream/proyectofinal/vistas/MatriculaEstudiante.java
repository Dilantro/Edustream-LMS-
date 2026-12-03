
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class MatriculaEstudiante extends JFrame {

    // Atributos
    private JLabel lblTitulo;
    private JLabel lblEstudiante;
    private JLabel lblCurso;

    private JComboBox<String> cmbCursos;

    private JButton btnMatricular;
    private JButton btnRegresar;

    // Constructor
    public MatriculaEstudiante(String usuario) {

        setTitle("Matricula de Cursos");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Titulo
        lblTitulo = new JLabel("Matricula de Cursos");
        lblTitulo.setBounds(130, 25, 300, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        // Estudiante
        lblEstudiante = new JLabel("Estudiante: " + usuario);
        lblEstudiante.setBounds(60, 85, 300, 25);

        // Texto del curso
        lblCurso = new JLabel("Seleccione un curso:");
        lblCurso.setBounds(60, 130, 180, 25);

        // Lista de cursos
        String cursos[] = {
            "Programacion I",
            "Base de Datos",
            "Programacion II"
        };

        cmbCursos = new JComboBox<>(cursos);
        cmbCursos.setBounds(210, 130, 200, 25);

        // Boton matricular
        btnMatricular = new JButton("Matricular");
        btnMatricular.setBounds(80, 210, 150, 35);

        btnMatricular.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                String curso = cmbCursos.getSelectedItem().toString();

                JOptionPane.showMessageDialog(null,
                        "Matricula realizada en: " + curso);

            }
        });

        // Boton regresar
        btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(260, 210, 150, 35);

        btnRegresar.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                MenuEstudiante ventana = new MenuEstudiante(usuario);
                ventana.setVisible(true);

                dispose();

            }
        });

        // Agregar componentes
        panel.add(lblTitulo);
        panel.add(lblEstudiante);
        panel.add(lblCurso);
        panel.add(cmbCursos);
        panel.add(btnMatricular);
        panel.add(btnRegresar);

        add(panel);
    }
}
