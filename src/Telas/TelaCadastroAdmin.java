package Telas;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import Contas.ServicoAdministracao;
import Excecoes.DadosInvalidosException;
import Modelo.Central;
import Modelo.Usuario;
import Persistencia.Persistencia;

public class TelaCadastroAdmin extends JPanel{
	
	private JanelaPrincipal janela;
	private Central central;
	private Usuario usuario;
	private ServicoAdministracao servico;
	
	private JTextField campoNome;
	private JTextField campoEmail;
	private JPasswordField camposSenha;
	private JButton botaoCadastrar;
	private JButton botaoJaTenhoCadastro;
	
	public TelaCadastroAdmin(JanelaPrincipal janela, Central central, Usuario usuario, ServicoAdministracao servico) {
		this.janela = janela;
		this.central = central;
		this.usuario = usuario;
		this.servico = new ServicoAdministracao(central);
		
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		
		JLabel titulo = new JLabel("Cadastro do Administrador");
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 2;
		add(titulo, gbc);
		
		//Nome
		gbc.gridwidth = 1;
		gbc.gridy = 1;
		gbc.gridx = 0;
		gbc.anchor = GridBagConstraints.EAST;
		add(new JLabel("Nome: "), gbc);
		
		campoNome = new JTextField(20);
		gbc.gridx = 1;
		gbc.anchor = GridBagConstraints.WEST;
		add(campoNome, gbc);
		
		//EMAIL
		gbc.gridy = 2;
		gbc.gridx = 0;
		gbc.anchor = GridBagConstraints.EAST;
		add(new JLabel("E-mail: "), gbc);
		
		campoEmail = new JTextField(20);
		
		gbc.gridx = 1;
		gbc.anchor = GridBagConstraints.WEST;
		add(campoEmail, gbc);
		
		//SENHA
		gbc.gridy = 3;
		gbc.gridx = 0;
		gbc.anchor = GridBagConstraints.EAST;
		add(new JLabel("Senha: "), gbc);
		
		camposSenha = new JPasswordField(20);
		gbc.gridx = 1;
		gbc.anchor = GridBagConstraints.WEST;
		add(camposSenha, gbc);
		
		//BOTAO
		botaoCadastrar = new JButton("Cadastrar");
		gbc.gridy = 4;
		gbc.gridx = 0;
		gbc.gridwidth = 2;
		gbc.anchor = GridBagConstraints.CENTER;
		add(botaoCadastrar, gbc);
		
		botaoJaTenhoCadastro = new JButton("Já tenho cadastro");

		gbc.gridy = 5;
		add(botaoJaTenhoCadastro, gbc);
		
		botaoCadastrar.addActionListener(e -> cadastrar());
		botaoJaTenhoCadastro.addActionListener(e -> irParaLogin());
	}
	
	private void cadastrar() {
		try {
			servico.adicionarAdministrador(
					campoNome.getText().trim(),
					campoEmail.getText().trim(),
					new String(camposSenha.getPassword()));
			
			Persistencia.salvar(central);
			
			JOptionPane.showMessageDialog(this, "Administrador Cadastrado");
			janela.mostrarTela(new TelaLogin(janela, central));
			
		} catch (DadosInvalidosException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
	private void irParaLogin() {
		janela.mostrarTela(new TelaLogin(janela, central));
	}
}
