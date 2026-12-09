package Testes;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import Modelo.Aviso;
import Modelo.Central;
import Modelo.Jogador;
import Contas.ServicoAvisos;
import Excecoes.DadosInvalidosException;
import Persistencia.Persistencia;

public class TesteAvisos {

    public static void main(String[] args) {
        Central central = DadosDeTeste.criarCentral();
        ServicoAvisos servico = new ServicoAvisos(central);

        Jogador ana = central.buscarJogadorAtivoPorLogin("ana");
        Jogador bruno = central.buscarJogadorAtivoPorLogin("bruno");
        // a carla é inativa: buscarJogadorAtivoPorLogin devolveria null, então busca pelo e-mail
        Jogador carla = (Jogador) central.buscarUsuarioPorEmail("carla@forca.com");

        try {
            servico.enviarAviso("Aviso Geral", "Mensagem para ativos", null);
            servico.enviarAviso("Só Ana", "Mensagem individual", ana);

            int totalAna = servico.listarAvisos(ana).size();
            int totalBruno = servico.listarAvisos(bruno).size();
            int totalCarla = servico.listarAvisos(carla).size();

            System.out.println("Avisos da ana: " + totalAna
                    + " | do bruno: " + totalBruno
                    + " | da carla: " + totalCarla);

            System.out.println("Não lidos da ana: " + servico.contarNaoLidos(ana));

            ArrayList<Aviso> avisosAna = servico.listarAvisos(ana);
            Aviso maisNovoAna = avisosAna.get(0);

            System.out.println("Marcando como lido o aviso mais novo da ana...");
            servico.marcarComoLido(maisNovoAna);

            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            System.out.println("Não lidos da ana: " + servico.contarNaoLidos(ana)
                    + " | status do aviso: " + maisNovoAna.getStatus()
                    + " em " + maisNovoAna.getDataVisualizacao().format(fmt));

        } catch (DadosInvalidosException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        try {
            servico.enviarAviso("   ", "Mensagem válida", ana);
        } catch (DadosInvalidosException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        Persistencia.salvar(central);
        Central centralCarregada = Persistencia.carregar();
        ServicoAvisos servicoCarregado = new ServicoAvisos(centralCarregada);

        Jogador anaCarregada = centralCarregada.buscarJogadorAtivoPorLogin("ana");
        System.out.println("Depois de salvar e carregar -> não lidos da ana: "
                + servicoCarregado.contarNaoLidos(anaCarregada));
    }
}
