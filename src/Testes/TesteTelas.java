package Testes;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import Modelo.Central;
import Modelo.Jogador;
import Modelo.Usuario;
import Telas.JanelaPrincipal;
import Telas.TelaDashboard;
import Telas.TelaEnviarAviso;
import Telas.TelaExportarPlanilha;
import Telas.TelaHistorico;
import Telas.TelaMeusAvisos;
import Telas.TelaPartidas;

// abre as minhas telas sem precisar do login e do menu dos colegas
public class TesteTelas {

	public static void main(String[] args) {

		// sempre começa da central de teste (o que enviar some quando rodar de novo, é de propósito)
		Central central = DadosDeTeste.criarCentralComPartidas();

		Usuario admin = central.buscarUsuarioPorEmail("admin@forca.com");
		Jogador ana = central.buscarJogadorAtivoPorLogin("ana");

		String[] opcoes = { "Enviar aviso (admin)", "Meus avisos (ana)", "Dashboard", "Meu histórico (ana)",
				"Partidas (admin)", "Exportar planilha (admin)" };

		// caixinha perguntando qual tela abrir
		int escolha = JOptionPane.showOptionDialog(null, "Qual tela abrir?", "Teste das telas",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);
		if (escolha < 0) {
			return;
		}

		JanelaPrincipal janela = new JanelaPrincipal();
		JPanel tela;

		// switch pra criar a tela escolhida, logada com o usuário certo
		switch (escolha) {
		case 0:
			tela = new TelaEnviarAviso(janela, central, admin);
			break;
		case 1:
			tela = new TelaMeusAvisos(janela, central, ana);
			break;
		case 2:
			tela = new TelaDashboard(janela, central, ana);
			break;
		case 3:
			tela = new TelaHistorico(janela, central, ana);
			break;
		case 4:
			tela = new TelaPartidas(janela, central, admin);
			break;
		default:
			tela = new TelaExportarPlanilha(janela, central, admin);
		}

		janela.mostrarTela(tela);
		janela.setVisible(true);
	}
}
