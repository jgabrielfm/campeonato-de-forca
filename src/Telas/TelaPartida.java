package Telas;
import Modelo.Palavra;  
import Modelo.PartidaSolo;
import Persistencia.Persistencia;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import Jogo.Pontuador;
import Jogo.RodadaForca;
import Jogo.ServicoPartidaSolo;
import Modelo.Central;
import Modelo.Jogador;
import Excecoes.LetraInvalidaException;
import Excecoes.LetraRepetidaException;
import Excecoes.PartidaEncerradaException;

public class TelaPartida extends JPanel{
	private JanelaPrincipal janelaPrincipal;
	private Central central;
	private PartidaSolo partida;
	private ServicoPartidaSolo servico; 
	private Jogador jogador;
	private Palavra palavra;
	private RodadaForca rodada;
	private Relogio relogio;
	private PainelForca painelForca;   
	private JLabel gabarito;    
	private JLabel erros;              
	private JButton[] botoes;
	
	public TelaPartida(JanelaPrincipal janela, Central central, PartidaSolo partida) {
		super();
		this.janelaPrincipal = janela;
		this.central = central;
		this.partida = partida;
		this.servico = new ServicoPartidaSolo(central);
		this.jogador = partida.getJogador();
		this.palavra = partida.getPalavra(); 
		this.rodada = new RodadaForca(palavra);
		this.relogio = new Relogio(); 
		this.painelForca = new PainelForca();
		
		setLayout(null);
		
		botes();
		gridBotoes();
		atualizar(); 
		relogio.iniciar();
	}
	
	public void botes() {
		JLabel titulo = new JLabel("Partida", JLabel.CENTER);
		titulo.setBounds(400, 10, 200, 40);
		add(titulo);
		
		painelForca.setBounds(40, 60, 200, 250);
		add(painelForca);
		
		JLabel dica = new JLabel("DICA: " + this.palavra.getDica());
		dica.setBounds(300, 60, 500, 30);
		add(dica);
		
		gabarito = new JLabel(rodada.getGabarito());
		gabarito.setBounds(300, 100, 560, 50);
		add(gabarito);
		
		erros = new JLabel("ERROS: " + rodada.getErros() + "/6");
		erros.setBounds(300, 170, 300, 30);
		add(erros);
		
		
		relogio.setBounds(300, 210, 300, 30);
		add(relogio);
		
	
	}
	public void gridBotoes() {
		JPanel teclado = new JPanel(new GridLayout(2, 13, 10, 10));
		teclado.setBounds(20, 400, 860, 110);
		botoes = new JButton[26];
		
		for(int i = 0; i < 26; i++) {
			char letra = (char) ('A' + i);
			JButton botao = new JButton(String.valueOf(letra));
			botao.addActionListener(e -> clicar(letra, botao));
			botoes[i] = botao;
			teclado.add(botao);
		}
		add(teclado);
	}
	
	private void atualizar() {
		String g = rodada.getGabarito();
		String comEspacos = "";
		for (int i = 0; i < g.length(); i++) {
			comEspacos += g.charAt(i) + " ";
		}
		gabarito.setText(comEspacos.trim());
		erros.setText("ERROS: " + rodada.getErros() + "/" + RodadaForca.MAXIMO_DE_ERROS);
		painelForca.setErros(rodada.getErros());
	}
	
	private void terminar() {
		relogio.parar();
		for (int i = 0; i < botoes.length; i++) {
			botoes[i].setEnabled(false);
		}
		int bonusTempo = relogio.getPontosRestantes();
		servico.finalizarPartida(partida, rodada, bonusTempo);
		
		Persistencia.salvar(central);
		
		int pontos = Pontuador.pontosPalavra(palavra);
		int eficiencia = Pontuador.bonusEficiencia(rodada.getErros());
		int total = Pontuador.calcularTotal(pontos, eficiencia, bonusTempo, rodada.venceu());

		janelaPrincipal.mostrarTela(new TelaResultado(janelaPrincipal, central, jogador,
				rodada.venceu(), pontos, eficiencia, bonusTempo, total));
	}

	private void clicar(char letra, JButton botao) {
		try {
			servico.registrarPalpite(partida, rodada, letra);
			botao.setEnabled(false);
			atualizar();
			if (rodada.acabou()) {
				terminar();
			}
		} catch (LetraInvalidaException | LetraRepetidaException | PartidaEncerradaException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
}

