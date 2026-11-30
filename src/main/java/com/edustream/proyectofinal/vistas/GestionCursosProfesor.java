
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class GestionCursosProfesor extends JFrame {

    // Lista donde se guardan los cursos
    DefaultListModel<String> modeloCursos = new DefaultListModel<>();

    public GestionCursosProfesor() {

        setTitle("Gestionar cursos");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Gestionar cursos");
        titulo.setBounds(130, 20, 250, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo);

        // Agregamos los cursos iniciales
        modeloCursos.addElement("Programacion I");
        modeloCursos.addElement("Base de Datos");
        modeloCursos.addElement("Programacion II");

        JList<String> listaCursos = new JList<>(modeloCursos);

        JScrollPane desplazamiento = new JScrollPane(listaCursos);
        desplazamiento.setBounds(90, 70, 260, 130);
        panel.add(desplazamiento);

        JButton btnAgregar = new JButton("Agregar curso");
        btnAgregar.setBounds(70, 225, 140, 35);
        panel.add(btnAgregar);

        JButton btnEliminar = new JButton("Eliminar curso");
        btnEliminar.setBounds(230, 225, 140, 35);
        panel.add(btnEliminar);

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(150, 290, 130, 35);
        panel.add(btnRegresar);

        // Acción para agregar cursos
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                String curso = JOptionPane.showInputDialog(
                        null, "Ingrese el nombre del curso:");

                if (curso != null && !curso.trim().isEmpty()) {
                    modeloCursos.addElement(curso);
                }

            }
        });

        // Acción para eliminar cursos
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                int seleccionado = listaCursos.getSelectedIndex();

                if (seleccionado != -1) {
                    modeloCursos.remove(seleccionado);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Seleccione un curso para eliminar.");
                }

            }
        });

        // Acción para regresar
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                MenuProfesor ventana = new MenuProfesor();
                ventana.setVisible(true);
                dispose();

            }
        });

        add(panel);
    }
}

