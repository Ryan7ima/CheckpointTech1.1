package br.com.checkpointtech.telas;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TelaPrincipal extends JFrame {

    private JDesktopPane desktop;
    private JLabel lblUsuario;
    private JLabel lblData;
    private String perfil;

    public TelaPrincipal(String usuarioLogado, String perfil) {
        this.perfil = perfil;


        setTitle("Sistema CheckpointTech - Tela Principal");
        setSize(1050, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        desktop = new JDesktopPane();
        desktop.setBounds(0, 0, 750, 730);
        desktop.setBorder(BorderFactory.createEtchedBorder());
        add(desktop);

        // Criar painel lateral direito
        JPanel painelinfo = new JPanel();
        painelinfo.setLayout(new GridLayout(2, 1, 5, 5));
        painelinfo.setBounds(770, 30, 250, 60);

        // Label do usuário
        lblUsuario = new JLabel("Usuário: " + usuarioLogado);
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 14));

        // Label da data
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataAtual = LocalDate.now().format(dtf);

        lblData = new JLabel("Data: " + dataAtual);
        lblData.setFont(new Font("Arial", Font.BOLD, 14));

        painelinfo.add(lblUsuario);
        painelinfo.add(lblData);
        add(painelinfo);

        // Menus
        JMenuBar jMenuBar = new JMenuBar();

        JMenu menuCadastro = new JMenu("Cadastro");
        JMenu menuRelatorios = new JMenu("Relatórios");
        JMenu menuAjuda = new JMenu("Ajuda");
        JMenu menuOpcoes = new JMenu("Opções");

        JMenuItem itemCliente = new JMenuItem("Cliente");
        JMenuItem itemOS = new JMenuItem("OS");
        JMenuItem itemUsuario = new JMenuItem("Usuario");

        JMenuItem itemServico = new JMenuItem("Serviço");
        JMenuItem itemSobre = new JMenuItem("Sobre");
        JMenuItem itemSair = new JMenuItem("Sair");

        menuCadastro.add(itemCliente);
        menuCadastro.add(itemOS);
        menuCadastro.add(itemUsuario);

        menuRelatorios.add(itemServico);
        menuAjuda.add(itemSobre);
        menuOpcoes.add(itemSair);

        jMenuBar.add(menuCadastro);
        jMenuBar.add(menuRelatorios);
        jMenuBar.add(menuAjuda);
        jMenuBar.add(menuOpcoes);

        setJMenuBar(jMenuBar);

        //  Controle de acesso baseado no perfil
        if (!perfil.equalsIgnoreCase("admin")) {
            itemUsuario.setEnabled(false); // bloqueia menu de usuários
            itemServico.setEnabled(false);
        }

        // Eventos
        itemSobre.addActionListener(e -> {
            TelaSobre sobre = new TelaSobre();
            desktop.add(sobre);
            sobre.setVisible(true);
        });

        itemSair.addActionListener(e -> {
            Object[] options = {"Sim", "Não"};
            int resposta = JOptionPane.showOptionDialog(this,
                    "Tem certeza que deseja sair?",
                    "Confirmação",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );
            if (resposta == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }
}
