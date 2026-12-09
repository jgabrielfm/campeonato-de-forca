# 🔤 Campeonato de Forca

> Projeto final da disciplina de **Programação Orientada a Objetos** (IFPB, Campus Santa Rita), feito **em grupo de três** e apresentado em 30/11/2026. Sistema desktop em Java Swing para organizar campeonatos de jogo da forca.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)

> ⚠️ **Projeto acadêmico em grupo.** Este repositório tem o código do grupo inteiro. A tabela de créditos abaixo diz quem fez cada parte. Uma parte do meu código foi escrita com ajuda de IA (detalhes em [Notas](#-notas)).

## 👥 Quem fez o quê

| Integrante | Parte principal |
|---|---|
| **João Gabriel** (eu) | `Central` e persistência em XML (XStream), avisos, histórico de partidas, filtros por data e nome, dashboard de letras, planilha `.xls`, as telas dessas partes, cópia dos dados no Dropbox (desafio), `PainelForca` (desenho da forca) e `TelaResultado` |
| **Ryan de Lima** | Partidas e palavras (`Palavra`, `Partida`, `PartidaSolo`, `Confronto`), motor do jogo e pontuação, tela de partida, importação de CSV, `Programa` (o `main`) e a integração final do código dos três |
| **Matheus Campos** | Usuários e login (`Usuario`, `Administrador`, `Jogador`), `JanelaPrincipal`, `Relogio`, validação, ranques e envio de e-mail (Jakarta Mail) |

`[CONFIRMAR: relatório em PDF (GeradorPDF), cadastro e recuperação de senha e telas de administração. Quem fez cada uma?]`

## 🎮 O que o sistema faz

- **Primeiro acesso:** se não existe nenhum usuário, abre o cadastro do administrador.
- **Login:** cadastro de jogador e recuperação de senha por e-mail.
- **Jogador:** partidas solo e contra outro jogador, ranques, lista de jogadores, estatísticas, histórico de partidas e avisos.
- **Administrador:** importa palavras por CSV, lista partidas com filtros por data e nome, vê o dashboard de letras, envia avisos, exporta os jogadores em `.xls` e gera um relatório em PDF das palavras mais acertadas e mais erradas.
- **Desafios do enunciado:** desenho da forca, relógio na partida e cópia dos dados online (Dropbox).

## 🗂️ Estrutura

```text
src/
├── Main/          Programa (ponto de entrada)
├── Modelo/        entidades: Usuario, Jogador, Palavra, Partida, Aviso, Central...
├── Contas/        cadastro, senha, avisos, validação e e-mail
├── Dados/         histórico, filtros, ranque, planilha, CSV e PDF
├── Jogo/          regras da partida, pontuação e dashboard
├── Persistencia/  salvar/carregar a Central (XML) e Dropbox
├── Excecoes/      exceções próprias (todas checadas)
├── Telas/         interface Swing (cada tela é um JPanel)
└── Testes/        programas de console que conferem os resultados esperados
EXEMPLOS/palavras.csv        palavras para importar pelo administrador
config.properties.exemplo    modelo do arquivo de configuração (e-mail e Dropbox)
```

## 🧱 Classes e responsabilidades

A arquitetura segue a exigência do professor: uma única classe `Central` guarda todas as listas e é o **único objeto salvo no XML**. Os serviços recebem a `Central` pelo construtor e não imprimem nada nem leem do teclado. A tela só chama o serviço e mostra o resultado.

### Minha parte

| Classe | Responsabilidade |
|---|---|
| `Central` | Guarda as listas (`Usuario`, `Palavra`, `Partida`, `Aviso`), gera ids e faz as buscas. É o objeto que vai para o XML. |
| `Aviso` e `StatusAviso` | Aviso com título, mensagem, destinatário e status (`ENVIADO` ou `LIDO`). `marcarComoLido()` muda status e data juntos. |
| `Persistencia` | `salvar` e `carregar` da `Central` com XStream em `dados.xml`. Sem arquivo, devolve uma `Central` nova. Se o XML estiver corrompido, renomeia o arquivo e começa vazio. |
| `ArmazenamentoOnline` | Envia e baixa o `dados.xml` do Dropbox. Lê as chaves do `config.properties` e fica desligado sem elas. |
| `ServicoAvisos` | Envia aviso (para todos os jogadores ativos ou para um), lista, conta não lidos e marca como lido. Lança `DadosInvalidosException` quando falta título ou mensagem. |
| `ServicoHistorico` | Histórico do jogador, filtro de partidas para o administrador e texto do detalhe de uma partida. |
| `FiltroPartida`, `FiltroPeriodo`, `FiltroJogador` | Interface e filtros trocáveis (padrão **Strategy**). Cada filtro responde `aceita(partida)`. |
| `ServicoDashboard` | Conta quantas vezes cada letra foi escolhida, acertou e errou, e calcula as taxas. |
| `ExportadorPlanilha` | Gera o `.xls` dos jogadores com Apache POI. |
| `TelaMeusAvisos` e `TelaHistorico` (jogador); `TelaEnviarAviso`, `TelaPartidas`, `TelaDashboard` e `TelaExportarPlanilha` (administrador); `TelaDetalhePartida` (os dois) | Telas Swing dessas partes (`JTable`, `JComboBox`, `JFileChooser`, `JOptionPane`). |
| `PainelForca` e `TelaResultado` | Desenho da forca de 0 a 6 erros e tela de resultado da partida. |

### Partes dos colegas

| Área | Classes principais | Quem |
|---|---|---|
| Usuários | `Usuario` (abstrata), `Administrador`, `Jogador` | Matheus |
| Janela e relógio | `JanelaPrincipal`, `Relogio` | Matheus |
| Validação, ranque e e-mail | `Validador`, `ServicoRanque`, `ServicoEmail` | Matheus |
| Partidas | `Partida` (abstrata), `PartidaSolo`, `Confronto`, `Rodada`, `Palavra` | Ryan |
| Regras do jogo | `RodadaForca`, `Pontuador`, `ControleConfronto` | Ryan |
| Importação de CSV | `ImportadorCSV` | Ryan |
| Ponto de entrada | `Programa` | Ryan |
| PDF, cadastro, senha e demais telas | `GeradorPDF`, `ServicoCadastro`, `ServicoSenha`, `TelaLogin`... | `[CONFIRMAR]` |

## 🧠 Conceitos praticados

| Conceito | Onde aparece (minha parte) |
|---|---|
| **Encapsulamento** | Atributos `private` e `Aviso.marcarComoLido()`, que altera status e data de leitura juntos |
| **Composição** | A `Central` tem listas de `Usuario`, `Palavra`, `Partida` e `Aviso` |
| **Baixo acoplamento** | Serviços recebem a `Central` pelo construtor. Os mesmos serviços funcionam nos testes de console e nas telas |
| **Polimorfismo e classe abstrata** | `ServicoHistorico` chama `envolveJogador`, `getPontuacao` e `getResultado` de `Partida` sem perguntar se ela é solo ou competitiva |
| **`instanceof` e *downcast*** | `Central.listarJogadores()` e `TelaMeusAvisos` separam `Jogador` de `Administrador` |
| **Interface e Strategy** | `FiltroPartida` com `FiltroPeriodo` e `FiltroJogador`. Filtro novo é classe nova, sem mexer no serviço |
| **Exceções** | `DadosInvalidosException` (checada) lançada com `throw`/`throws` no serviço e tratada na tela com `try/catch` e `JOptionPane`. `ExportadorPlanilha` repassa a `IOException` para a tela |
| **Serialização em XML** | XStream salva a `Central` inteira. O próximo id é atributo de instância (atributo `static` não vai para o XML) |
| **try-with-resources** | `Persistencia`, `ArmazenamentoOnline` e `ExportadorPlanilha` |
| **Swing** | Telas como `JPanel`, `JTable` com `DefaultTableModel`, `JScrollPane`, `MouseAdapter` (clique duplo), `ActionListener`, `JFileChooser` |
| **Coleções e ordenação** | `ArrayList` e `Comparator.comparing(...).thenComparing(...)` |
| **Datas** | `LocalDate`, `LocalDateTime` e `DateTimeFormatter` nos filtros e na exibição |
| **`char` como número** | Dashboard usa `letra - 'a'` como posição de um array de 26 posições e `(float)` antes da divisão |

## ▶️ Como executar

### Requisitos

- **Java 17 ou superior** (compilado com `--release 17` e também com Java 21).
- Os `.jar` abaixo na pasta `lib/` (eles **não** estão no repositório, baixe no [Maven Central](https://central.sonatype.com/)):

| Biblioteca | Versão usada | Para quê |
|---|---|---|
| XStream (+ `mxparser`, `xmlpull`) | 1.4.21 (+ 1.2.2, 1.1.3.1) | Salvar a `Central` em XML |
| Apache POI (+ `commons-codec`, `commons-collections4`, `commons-io`, `commons-math3`, `SparseBitSet`, `log4j-api`) | 5.5.1 (+ 1.20.0, 4.5.0, 2.21.0, 3.6.1, 1.3, 2.24.3) | Planilha `.xls` |
| iText Core (`kernel`, `layout`, `io`, `commons`) + `slf4j-api` | 8.0.5 + 2.0.9 | Relatório em PDF |
| Jakarta Mail (+ `angus-mail`, `jakarta.activation-api`, `angus-activation`) | 2.1.5 (+ 2.0.5, 2.1.3, 2.0.2) | E-mail de recuperação de senha |
| Dropbox SDK (+ `jackson-core`) | 7.1.1 (+ 2.15.0) | Cópia online dos dados (desafio) |

### Compilar e rodar

Na raiz do projeto, com os `.jar` em `lib/`:

```bash
# Linux e macOS
javac -encoding UTF-8 -d bin -cp "lib/*" $(find src -name "*.java")
java -cp "bin:lib/*" Main.Programa
```

```powershell
# Windows (PowerShell)
$fontes = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d bin -cp "lib/*" $fontes
java -cp "bin;lib/*" Main.Programa
```

A compilação foi conferida no Linux. No Eclipse, crie um projeto Java, copie a pasta `src`, adicione os `.jar` ao *Build Path* e execute `Main.Programa`.

### Primeiro uso

1. Na primeira execução não existe `dados.xml`: o sistema abre o **cadastro do administrador**. Os dados passam a ser salvos em `dados.xml`, na pasta de onde o programa roda.
2. Entre como administrador e importe `EXEMPLOS/palavras.csv` (formato `operação,palavra,dificuldade,dica`, em que operação 0 cadastra, 1 edita e 2 exclui).
3. Cadastre jogadores e jogue.

### E-mail e Dropbox (opcionais)

Copie `config.properties.exemplo` para `config.properties` e preencha. Sem esse arquivo o programa abre normalmente, mas o envio de e-mail e o Dropbox ficam desativados.

```properties
email.usuario=
email.senha=
dropbox.appKey=
dropbox.appSecret=
dropbox.refreshToken=
```

> O `config.properties` está no `.gitignore`. Nunca versione senha de e-mail nem token. Para o Gmail, use **senha de app**, não a senha da conta.

### Testes de console

Em `src/Testes` ficam programas com `main` que montam uma `Central` de teste e imprimem o resultado esperado ao lado do obtido. Exemplo:

```bash
java -cp "bin:lib/*" Testes.TesteConsultas
```

`TesteTelas` precisa de ambiente gráfico e `TesteDropbox` precisa das chaves.

## 📝 Notas

- **Ajuda de IA:** eu defini o problema e as regras junto com o grupo, escrevi `Central`, `Aviso`, `Persistencia` e `ServicoAvisos` seguindo um guia de missões, e **o restante da minha parte** (histórico, filtros, dashboard, planilha, as sete telas e o Dropbox) foi escrito com o Claude. Revisei, testei e estudei esse código para conseguir explicá-lo na defesa. `[CONFIRMAR: ajuste esta frase com o que for verdade, ver pergunta 2]`
- **Trabalho em grupo:** cada um trabalhou numa branch (`joao`, `ryan`, `matheus`) com cópias provisórias das classes dos colegas, e a integração na `main` foi feita no final pelo Ryan. Este repositório é uma cópia limpa dessa versão final.
- **Licença do iText:** o iText Core é distribuído sob AGPLv3 ou licença comercial. Por isso este código é público e os `.jar` não vão no repositório.
- **Dados de exemplo:** nada neste repositório contém dados pessoais. Os usuários são cadastrados por quem roda o programa.

## ⚠️ Limitações conhecidas

- **Senhas em texto puro:** o login compara a senha digitada com a senha guardada, e o `dados.xml` guarda a senha sem criptografia ou *hash*. Serve para a disciplina, não para produção.
- **Um único arquivo XML:** a `Central` inteira é regravada a cada alteração. Sem controle de acesso simultâneo e sem banco de dados.
- **Dropbox sem teste com chaves reais:** o código existe e fica desligado sem o `config.properties`. `[CONFIRMAR: ele rodou com chaves reais alguma vez?]`
- **Sem testes automatizados:** os testes são programas de console, sem JUnit. A interface Swing foi testada à mão.
- **Bibliotecas baixadas à mão:** não há Maven nem Gradle, então é preciso montar a pasta `lib/` sozinho.

## 🔁 O que eu faria diferente

- **Usar Maven ou Gradle** para as dependências, em vez de copiar `.jar` para uma pasta.
- **Trocar os testes de console por JUnit**, para rodar tudo com um comando e falhar sozinho quando algo quebrar.
- **Guardar senha com *hash*** (por exemplo, BCrypt) em vez de texto puro.
- **Integrar mais cedo.** Ficamos muito tempo com cópias provisórias das classes dos colegas e a junção só veio no fim.
- **Padronizar o nome dos pacotes em minúsculas**, como manda a convenção do Java. Aqui ficaram `Modelo`, `Dados`, `Telas`...
- **Usar um banco de dados** (por exemplo, SQLite ou MySQL) no lugar do XML único, se o projeto fosse continuar.
