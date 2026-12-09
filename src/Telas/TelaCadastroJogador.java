package Telas;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import Contas.ServicoCadastro;
import Excecoes.DadosInvalidosException;
import Excecoes.EmailDuplicadoException;
import Excecoes.LoginDuplicadoException;
import Modelo.Central;
import Persistencia.Persistencia;

public class TelaCadastroJogador extends JPanel{
	private JanelaPrincipal janela;
	private Central central;
	
	private JTextField nome;
	private JTextField login;
	private JTextField email;
	private JPasswordField senha;
	private JPasswordField confirmarSenha;
	
	public TelaCadastroJogador(JanelaPrincipal janela, Central central){
		super();
		this.janela = janela;
		this.central = central;
		Desenhar();
	}
	
	public void Desenhar() {
		setLayout(null);
		Campos();
		Botoes();
	}
	
	
	public void Campos() {
		JLabel titulo = new JLabel("CADASTRO DE JOGADOR", JLabel.CENTER);
		titulo.setBounds(300, 40, 300, 40);
		add(titulo);
		
		nome = new JTextField();
		adicionarLinha("Nome:", nome, 120);

		login = new JTextField();
		adicionarLinha("Login:", login, 180);

		email = new JTextField();
		adicionarLinha("E-mail:", email, 240);

		senha = new JPasswordField();
		adicionarLinha("Senha:", senha, 300);

		confirmarSenha = new JPasswordField();
		adicionarLinha("Confirmar senha:", confirmarSenha, 360);
	}
	
	private void adicionarLinha(String texto, javax.swing.JComponent campo, int y) {
		JLabel txt = new JLabel(texto);
		txt.setBounds(230, y, 150, 30);
		campo.setBounds(390, y, 260, 30);
		add(txt);
		add(campo);
	}
	
	private void cadastrar() {
		String valorNome = nome.getText();
		String valorLogin = login.getText();
		String valorEmail = email.getText();
		String valorSenha = new String(senha.getPassword());
		String valorConfirmar = new String(confirmarSenha.getPassword());

		if (!valorSenha.equals(valorConfirmar)) {
			JOptionPane.showMessageDialog(this, "As senhas não conferem.");
			return;
		}
		
		try {
			ServicoCadastro servico = new ServicoCadastro(central);
			servico.cadastrarJogador(valorNome, valorEmail, valorLogin, valorSenha);

			Persistencia.salvar(central);
			JOptionPane.showMessageDialog(this, "Cadastro realizado!");
			janela.mostrarTela(new TelaLogin(janela, central));

		} catch (DadosInvalidosException | LoginDuplicadoException | EmailDuplicadoException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
	
	private void Botoes() {
		JButton cadastro = new JButton("CADASTRAR");
		cadastro.setBounds(390, 430, 120, 35);
		add(cadastro);
		
		JButton voltar = new JButton("Voltar");
		voltar.setBounds(530, 430, 120, 35);
		add(voltar);
		
		cadastro.addActionListener(e -> cadastrar());
		voltar.addActionListener(e -> janela.mostrarTela(new TelaLogin(janela, central)));
	}
}
