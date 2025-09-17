package br.com.checkpointtech.telas;
import javax.swing.*;
import java.sql.*;
import br.com.checkpointtech.dal.ModuloConexao;

public class TelaLogin {

    // Campos de texto
    private JTextField txtUsuario = new JTextField();
    private JPasswordField txtSenha = new JPasswordField();

    // Objetos para conexão com banco
    private Connection conexao = null;
    private PreparedStatement pst = null;
    private ResultSet rs = null;
    private JFrame jFrame;

    // Método de login
    public void logar() {
        String sql = "select * from tbusuarios where login=? and senha=?";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtUsuario.getText());
            pst.setString(2, new String(txtSenha.getPassword())); // mais seguro que getText()

            rs = pst.executeQuery();

            if (rs.next()) {
                // Recupera o usuário logado
                String usuarioLogado = rs.getString("usuario"); // ou outro campo, ex: "nome"
                String perfilUsuario = rs.getString("perfil");

                // Passa o usuário para a TelaPrincipal
                TelaPrincipal principal = new TelaPrincipal(usuarioLogado, perfilUsuario);
                principal.setVisible(true);

                // Fecha a tela de login
                jFrame.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Usuário e/ou senha inválido(s)");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }

    }

    public TelaLogin() {
        jFrame = new JFrame("Tela Login");
        jFrame.setSize(600, 300);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setResizable(false);
        jFrame.setLocationRelativeTo(null);
        jFrame.setLayout(null);

        // Label Usuário
        JLabel lblUsuario = new JLabel("Usuário");
        lblUsuario.setBounds(50, 30, 80, 25);
        jFrame.add(lblUsuario);

        // Campo Usuário
        txtUsuario.setBounds(150, 30, 200, 25);
        jFrame.add(txtUsuario);

        // Label Senha
        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setBounds(50, 70, 80, 25);
        jFrame.add(lblSenha);

        // Campo Senha
        txtSenha.setBounds(150, 70, 200, 25);
        jFrame.add(txtSenha);

        // Botão Login
        JButton btnLogin = new JButton("Entrar");
        btnLogin.setBounds(150, 110, 200, 30);
        jFrame.add(btnLogin);

        btnLogin.addActionListener(e -> logar());

        jFrame.getRootPane().setDefaultButton(btnLogin);

        // Label Status
        JLabel lblStatus = new JLabel();
        lblStatus.setBounds(150, 160, 200, 25);
        jFrame.add(lblStatus);

        try {
            conexao = ModuloConexao.conector();
            if (conexao != null && !conexao.isClosed()) {
                lblStatus.setText("Conectado");
            } else {
                lblStatus.setText("Não Conectado");
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
            lblStatus.setText("Erro na conexão");
        }

        jFrame.setVisible(true);
        jFrame.revalidate();
        jFrame.repaint();
    }
}

