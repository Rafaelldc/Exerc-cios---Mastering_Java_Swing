package atividade;

import javax.swing.*;

public class Desafio05 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Catalogo de Cursos");
        JPanel panel = new JPanel();
        
        String[] cursos = {"Ciencia da Computação", "Engenharia", "Medicina"};
        JList<String> listaCursos = new JList<>(cursos);
        listaCursos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JButton btnMatricular = new JButton("Matricular");
        
        btnMatricular.addActionListener(e -> {
            String curso = listaCursos.getSelectedValue();
            if (curso != null) {
                JOptionPane.showMessageDialog(frame, "Matricula em: " + curso);
            }
        });
        
        panel.add(new JScrollPane(listaCursos));
        panel.add(btnMatricular);
        
        frame.add(panel);
        frame.setSize(250, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
