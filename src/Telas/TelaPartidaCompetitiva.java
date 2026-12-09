package Telas;
import Persistencia.Persistencia;   

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import Jogo.ControleConfronto;               
import Jogo.RodadaForca;
import Jogo.ServicoConfronto;              
import Modelo.Central;
import Modelo.Confronto;                      
import Modelo.Jogador;
import Modelo.Usuario;                          
import Excecoes.LetraInvalidaException;
import Excecoes.LetraRepetidaException;
import Excecoes.PartidaEncerradaException;

public class TelaPartidaCompetitiva extends JPanel{
	private JanelaPrincipal janelaPrincipal;
	private Central central;
	private Usuario logado;           
	private ControleConfronto controle;  
	private Confronto confronto;         
	private ServicoConfronto servico; 
	private Relogio relogio;             
	private PainelForca painelForca;    
	private JLabel titulo;               
	private JLabel dica;                 
	private JLabel gabarito;
	private JLabel erros;
	private JLabel vez;                 
	private JLabel placar;               
	private JButton[] botoes;  
	
	public TelaPartidaCompetitiva(JanelaPrincipal janela, Central central, Usuario logado, ControleConfronto controle) {
		super();
		this.janelaPrincipal = janela;
		this.central = central;
		this.logado = logado;
		this.controle = controle;
		this.confronto = controle.getConfronto();
		this.servico = new ServicoConfronto(central);
		this.relogio = new Relogio(); 
		this.painelForca = new PainelForca();
		setLayout(null);                
		
		botes();                       
		gridBotoes();                 
		atualizar();                    
		relogio.iniciar(); 
	}
	
	public void botes() {
		titulo = new JLabel("", JLabel.CENTER);    
		titulo.setBounds(300, 10, 300, 40);
		
		painelForca.setBounds(40, 60, 200, 250);
		
		dica = new JLabel();
		dica.setBounds(300, 60, 560, 30);
		
		gabarito = new JLabel();
		gabarito.setBounds(300, 100, 560, 50);
		
		erros = new JLabel();
		erros.setBounds(300, 160, 300, 30);
		
		relogio.setBounds(300, 195, 300, 30);
		
		vez = new JLabel();
		vez.setBounds(300, 235, 560, 30);
		
		placar = new JLabel();  
		placar.setBounds(300, 275, 560, 30);
		
		add(titulo);
		add(painelForca);
		add(dica);
		add(gabarito);
		add(erros);
		add(relogio);
		add(vez);
		add(placar);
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
		RodadaForca rodada = controle.getMotor();
		
		titulo.setText("CONFRONTO - RODADA " + controle.getNumRodada() + "/2");  
		dica.setText("DICA: " + rodada.getPalavra().getDica());
		
		String g = rodada.getGabarito();
		String comEspacos = "";
		for (int i = 0; i < g.length(); i++) {
			comEspacos += g.charAt(i) + " ";
		}
		gabarito.setText(comEspacos.trim());
		
		erros.setText("ERROS: " + controle.getErrosTotais() + "/" + RodadaForca.MAXIMO_DE_ERROS);
		painelForca.setErros(controle.getErrosTotais());
		
		vez.setText("VEZ DE: " + controle.getJogadorDaVez().getNome());
		placar.setText("PLACAR: " + confronto.getJogador1().getNome() + " " + confronto.getTotalJogador1()
				+ " x " + confronto.getTotalJogador2() + " " + confronto.getJogador2().getNome());
	}
	
	private void reiniciarRelogio() {
		remove(relogio);
		relogio = new Relogio();
		relogio.setBounds(300, 195, 300, 30);
		add(relogio);
		relogio.iniciar();
		repaint();
	}
	
	private void terminar() {
		relogio.parar();                         
		servico.finalizarConfronto(controle);   
		Persistencia.salvar(central);
		
		String nome1 = confronto.getJogador1().getNome();
		String nome2 = confronto.getJogador2().getNome();
		int pontos1 = confronto.getTotalJogador1();
		int pontos2 = confronto.getTotalJogador2();
		String textoDoVencedor = confronto.getResultado();

		JOptionPane.showMessageDialog(this, "FIM DO CONFRONTO\n" + nome1 + " " + pontos1 + " x " + pontos2 + " " + nome2 + "\n" + textoDoVencedor);
		janelaPrincipal.mostrarMenu(logado);
	}

	private void clicar(char letra, JButton botao) {
		try {
			controle.palpitar(letra, relogio.getPontosRestantes());
			botao.setEnabled(false);
			
			if (controle.confrontoAcabou()) {
				terminar();
			} else {
				if (controle.terminouRodada()) {
					relogio.parar();
					JOptionPane.showMessageDialog(this, "Rodada encerrada! Começa a rodada 2.");
					reiniciarRelogio();
					for (int i = 0; i < botoes.length; i++) {
						botoes[i].setEnabled(true);
					}
				}
				atualizar();
			}
		} catch (LetraInvalidaException | LetraRepetidaException | PartidaEncerradaException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
	
}

