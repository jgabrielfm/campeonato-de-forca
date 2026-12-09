package Telas;

import Modelo.Central;
import Modelo.Usuario;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import Main.Programa;

public class TelaLogin extends JPanel {
	
	private JanelaPrincipal janela;
	private Central central;
	
	private JTextField campoEmail;
	private JPasswordField campoSenha;
	private JButton botaoEntrar;
	private JButton botaoCadastrar;
	private JButton botaoEsqueciSenha;
	private JButton botaoSair;
	
	public TelaLogin(JanelaPrincipal janela, Central central) {
		this.janela = janela;
		this.central = central;
		janela.setCentral(central); 
		
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		
		Insets normal = new Insets(8, 8, 8, 8);
		Insets rotulo = new Insets(8, 68, 8, 2);
		Insets campo = new Insets(8, 2, 8, 8);
		
		//titulo
		JLabel titulo = new JLabel("Login");
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 2;
		add(titulo, gbc);
		
		//email
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.gridwidth = 1;
		gbc.anchor = GridBagConstraints.EAST;
		gbc.insets = rotulo;
		add(new JLabel("Email: "), gbc);
		
		campoEmail = new JTextField(22);
		gbc.gridx = 1;
		gbc.anchor = GridBagConstraints.WEST;
		gbc.insets = campo;
		add(campoEmail, gbc);
		
		//senha
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.anchor = GridBagConstraints.EAST;
		gbc.insets = rotulo;
		add(new JLabel("Senha:"), gbc);
		
		campoSenha = new JPasswordField(22);
		gbc.gridx = 1;
		gbc.anchor = GridBagConstraints.WEST;
		gbc.insets = campo;
		add(campoSenha, gbc);
		
		//Botoes
		botaoEntrar = new JButton("Entrar");
		botaoCadastrar = new JButton("Cadastrar-se");
		botaoEsqueciSenha = new JButton("Esqueci a senha");
		botaoSair = new JButton("Sair");
		
		JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
		painelBotoes.add(botaoEntrar);
		painelBotoes.add(botaoCadastrar);
		painelBotoes.add(botaoEsqueciSenha);
		painelBotoes.add(botaoSair);
		
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.gridwidth = 2;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.insets = normal;
		add(painelBotoes, gbc);
		
		//açao
		botaoEntrar.addActionListener(e -> entrar());
		botaoCadastrar.addActionListener(e -> cadastrar());
		botaoEsqueciSenha.addActionListener(e -> esqueciSenha());
		botaoSair.addActionListener(e -> sair());
	}
	
	private void entrar() {
		String email = campoEmail.getText().trim();
		String senha = new String(campoSenha.getPassword());
		
		if (email.isEmpty() || senha.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Preencha o e-mail e a senha.");
			return;
		}
		
		Usuario usuario = central.buscarUsuarioPorEmail(email);
		
		if (usuario == null || !usuario.getSenha().equals(senha)) {
			JOptionPane.showMessageDialog(this, "E-mail ou senha incorretos.");
			return;
		}
		
		if (!usuario.isAtivo()) {
			JOptionPane.showMessageDialog(this, "Conta inativa");
			return;
		}
		
		janela.mostrarMenu(usuario);
	}
	
	private void cadastrar() {
		janela.mostrarTela(new TelaCadastroJogador(janela, central));
	}
		
	private void esqueciSenha() {
		janela.mostrarTela(new TelaRecuperarSenha(janela, central, null));
	}
	
	private void voltar() {
		int resposta = JOptionPane.showConfirmDialog(this,
				"Deseja realmente sair?", "Confirmação", JOptionPane.YES_NO_OPTION);
		if (resposta == JOptionPane.YES_OPTION) {
			Programa.encerrar(central);
			System.exit(0);
		}
	}
	
	private void sair() {
		int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?", "Confirmação", JOptionPane.YES_NO_OPTION);
		if (resposta == JOptionPane.YES_OPTION) {
			Programa.encerrar(central);
			System.exit(0);
		}
	}
}