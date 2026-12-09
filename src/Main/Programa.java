package Main;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JOptionPane;

import Contas.ServicoAdministracao;
import Modelo.Central;
import Persistencia.ArmazenamentoOnline;
import Persistencia.Persistencia;
import Telas.JanelaPrincipal;
import Telas.TelaCadastroAdmin;
import Telas.TelaLogin;

public class Programa {

	public static void main(String[] args) {
		baixarDoDropbox();

		Central central = Persistencia.carregar();

		JanelaPrincipal janela = new JanelaPrincipal();
		janela.setCentral(central);

		janela.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				encerrar(central);
			}
		});

		if (!central.existeUsuarioCadastrado()) {
			janela.mostrarTela(new TelaCadastroAdmin(janela, central, null, new ServicoAdministracao(central)));
		} else {
			janela.mostrarTela(new TelaLogin(janela, central));
		}
		janela.setVisible(true);
	}

	public static void encerrar(Central central) {
		Persistencia.salvar(central);
		enviarParaDropbox();
	}
	
	private static void baixarDoDropbox() {
		if (!ArmazenamentoOnline.estaConfigurado()) {
			return;
		}
		try {
			ArmazenamentoOnline.baixar("dados.xml");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Não foi possível baixar os dados do Dropbox. O sistema vai usar o arquivo deste computador.");
		}
	}

	private static void enviarParaDropbox() {
		if (!ArmazenamentoOnline.estaConfigurado()) {
			return;
		}
		try {
			ArmazenamentoOnline.enviar("dados.xml");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null,
					"Não foi possível enviar os dados para o Dropbox. Eles continuam salvos neste computador.");
		}
	}
}