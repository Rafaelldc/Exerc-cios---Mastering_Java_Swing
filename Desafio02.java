package atividade;

import javax.swing.*;

public class Desafio02 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("App Principal");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JDialog dialog = new JDialog(frame, "Acesso Restrito", true);
        JPanel panel = new JPanel();
        JPasswordField txtSenha = new JPasswordField(10);
        JButton btnEntrar = new JButton("Entrar");

        btnEntrar.addActionListener(e -> {
            String senha = new String(txtSenha.getPassword());
            if (senha.equals("univasf")) {
                dialog.dispose();//fecha o modal
                frame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(dialog, "Senha Incorreta!");
            }
        });

        panel.add(new JLabel("Senha:"));
        panel.add(txtSenha);
        panel.add(btnEntrar);
        dialog.add(panel);
        dialog.setSize(25, 100);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);// trava aqui ate fechar
    }
}
