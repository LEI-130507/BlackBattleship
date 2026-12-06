# BlackBattleship — Testes de Caixa-Preta e Aceitação

> **Vídeo de Demonstração (Selenide & Allure Report):** [Ver demonstração no YouTube](https://www.youtube.com/watch?v=INSERIR_LINK_AQUI)

## Identificação do Grupo
* **LEI-130507** — João Valério
* **LEI-130508** — João Cabanas

---

## Arquitetura de Testes e Ferramentas
Este repositório contém os testes funcionais (caixa-preta/aceitação) da aplicação web de Batalha Naval, organizados segundo o padrão **Page Object Model (POM)** e **Page Factory**:
* **Parte 1 (Selenium WebDriver + JUnit):** Page Objects em `src/main/java` e classes de teste em `src/test/java`.
* **Parte 2 (Selenide + Allure Report):** Test suites reescritas em Selenide com geração de relatórios de execução em `target/allure-results` e arquivo final guardado na diretoria `reports/`.

---

## Scrum Product Backlog (Batalha Naval Online)

### Configuração de Perfil e Lobby
* **US01 — Alterar Idioma da Interface:** Como jogador, quero selecionar o idioma da página principal (ex.: Português ou Inglês), para jogar numa língua que compreenda facilmente.
* **US02 — Consultar Regras do Jogo:** Como novo jogador, quero aceder às instruções e regras do jogo na página principal, para compreender as diferenças face à batalha naval tradicional antes de jogar.
* **US03 — Criar Partida com Convite:** Como jogador, quero criar uma sala de jogo privada e gerar um *link* de convite partilhável, para desafiar um colega diretamente.
* **US04 — Jogar Contra o Computador (Robot):** Como jogador, quero iniciar uma partida rápida contra um *robot* (IA), para praticar sem depender de outro jogador online.

### Posicionamento da Frota
* **US05 — Posicionar Navios Manualmente:** Como jogador, quero arrastar ou colocar os meus navios no tabuleiro antes do início da partida, para definir a minha própria estratégia defensiva.
* **US06 — Rodar Orientação dos Navios:** Como jogador, quero alterar a orientação (horizontal/vertical) de um navio durante a fase de posicionamento, para ajustar a sua disposição na grelha.
* **US07 — Posicionamento Aleatório da Frota:** Como jogador, quero gerar automaticamente uma disposição aleatória válida para toda a frota, para começar a partida rapidamente.
* **US08 — Confirmar Frota e Iniciar Jogo:** Como jogador, quero confirmar que a minha frota está pronta, para sinalizar ao adversário que a partida pode arrancar.

### Decorrer da Partida e Fim de Jogo
* **US09 — Efetuar Disparo no Tabuleiro Adversário:** Como jogador, quero clicar numa célula do tabuleiro inimigo durante o meu turno, para atacar e tentar atingir um navio adversário.
* **US10 — Visualizar Feedback de Disparo (Água, Acerto e Afundado):** Como jogador, quero ver imediatamente se o meu tiro caiu na água, acertou num navio ou o afundou por completo, para planejar as jogadas seguintes.
* **US11 — Controlar Turnos e Estado da Partida:** Como jogador, quero visualizar de quem é o turno atual e quantos navios restam a cada jogador, para acompanhar o progresso do jogo.
* **US12 — Visualizar Resultado Final e Jogar Novamente:** Como jogador, quero ver o ecrã de vitória ou derrota no fim da partida e ter a opção de iniciar uma revanche, para continuar a jogar.

---

## Divisão das User Stories / Test Suites
* **LEI-130507:** `US01`, `US03`, `US04`, `US07`
* **LEI-130508:** `US02`, `US05`, `US06`, `US09