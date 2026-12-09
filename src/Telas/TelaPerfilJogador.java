package Telas;

import javax.swing.JPanel; 

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Modelo.Central;
import Modelo.Usuario;
import Modelo.Jogador;
import Modelo.Administrador;
import Contas.ServicoAdministracao;
import Excecoes.DadosInvalidosException;
import Excecoes.EmailDuplicadoException;
import Excecoes.LoginDuplicadoException;
import Persistencia.Persistencia;

public class TelaPerfilJogador extends JPanel {
	
	private JanelaPrincipal janela;
	private Central central;
	private Usuario usuarioLogado;
	private Jogador jogador;
	private ServicoAdministracao servico;

	private JTextField campoNome;
	private JTextField campoLogin;
	private JTextField campoEmail;

	private JButton botaoSalvar;
	private JButton botaoInativar;
	private JButton botaoVoltar;
	
	public TelaPerfilJogador(JanelaPrincipal janela, Central central, Usuario usuarioLogado, Jogador jogador) {
		this.janela = janela;
		this.central = central;
		this.usuarioLogado = usuarioLogado;
		this.jogador = jogador;
		this.servico = new ServicoAdministracao(central);
		
		if (!(usuarioLogado instanceof Administrador)) {
			throw new SecurityException(
					"Apenas administradores podem acessar este perfil");
		}
		
		setLayout(new BorderLayout());

		JLabel titulo = new JLabel("Perfil do jogador", JLabel.CENTER);
		add(titulo, BorderLayout.NORTH);

		add(criarFormulario(), BorderLayout.CENTER);
	}
	
	private JPanel criarFormulario() {

		JPanel painel = new JPanel(new GridBagLayout());

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);

		campoNome = new JTextField(jogador.getNome(), 20);
		campoLogin = new JTextField(jogador.getLogin(), 20);
		campoEmail = new JTextField(jogador.getEmail(), 20);

		botaoSalvar = new JButton("Salvar");
		botaoInativar = new JButton("Inativar");
		botaoVoltar = new JButton("Voltar");

		botaoInativar.setEnabled(jogador.isAtivo());

		gbc.gridx = 0;
		gbc.gridy = 0;
		painel.add(new JLabel("Nome:"), gbc);
		gbc.gridx = 1;
		painel.add(campoNome, gbc);

		gbc.gridx = 0;
		gbc.gridy = 1;
		painel.add(new JLabel("Login:"), gbc);
		gbc.gridx = 1;
		painel.add(campoLogin, gbc);

		gbc.gridx = 0;
		gbc.gridy = 2;
		painel.add(new JLabel("E-mail:"), gbc);
		gbc.gridx = 1;
		painel.add(campoEmail, gbc);

		JPanel botoes = new JPanel();
		botoes.add(botaoSalvar);
		botoes.add(botaoInativar);
		botoes.add(botaoVoltar);

		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.gridwidth = 2;
		painel.add(botoes, gbc);

		botaoSalvar.addActionListener(e -> salvar());
		botaoInativar.addActionListener(e -> inativar());
		botaoVoltar.addActionListener(e -> voltar());

		return painel;
	}

	private void salvar() {

		String nome = campoNome.getText().trim();
		String login = campoLogin.getText().trim();
		String email = campoEmail.getText().trim();

		try {
			servico.editarJogador(jogador, nome, login, email);
			Persistencia.salvar(central);

			JOptionPane.showMessageDialog(this, "Jogador atualizado com sucesso.");

		} catch (DadosInvalidosException | LoginDuplicadoException
				| EmailDuplicadoException e) {

			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	private void inativar() {

		int resposta = JOptionPane.showConfirmDialog(this,
				"Deseja realmente inativar o jogador " + jogador.getLogin() + "?",
				"Confirmar inativação",
				JOptionPane.YES_NO_OPTION);

		if (resposta != JOptionPane.YES_OPTION) {
			return;
		}

		servico.inativarJogador(jogador);
		Persistencia.salvar(central);

		JOptionPane.showMessageDialog(this, "Jogador inativado.");
		voltar();
	}

	private void voltar() {
		janela.mostrarTela(new TelasJogadores(janela, central, usuarioLogado));
	}
}
