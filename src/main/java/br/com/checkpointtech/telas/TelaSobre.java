package br.com.checkpointtech.telas;

import javax.swing.*;

public class TelaSobre extends JInternalFrame {

    public TelaSobre() {

        super("Sobre", false, true, false, false);
        setSize(400, 200);
        setLocation(100, 100);

        // Painel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Labels
        JLabel lblTitulo = new JLabel("Sistema para controle de Ordem de Serviços");
        JLabel lblVersao = new JLabel("Versão 1.0");
        JLabel lblAutor = new JLabel("Desenvolvido por Ryan Lima");

        // Centralizar texto
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);
        lblVersao.setAlignmentX(CENTER_ALIGNMENT);
        lblAutor.setAlignmentX(CENTER_ALIGNMENT);

        // Adiciona ao painel
        panel.add(Box.createVerticalStrut(20)); // espaço
        panel.add(lblTitulo);
        panel.add(lblVersao);
        panel.add(lblAutor);

        // Adiciona painel ao frame
        add(panel);

        // Exibir
        setVisible(true);
    }
}