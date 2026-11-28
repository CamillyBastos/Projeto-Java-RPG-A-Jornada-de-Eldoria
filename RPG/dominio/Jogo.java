package RPG.dominio;
import java.util.Scanner;

public class Jogo {


        public String titulo;
        public Heroi heroi;
        public boolean emExecucao;
        public Fase[] fases;
        public int indiceFaseAtual;

        private final Batalha batalha = new Batalha();
        private final Loja loja = new Loja();
        private final ImpressoraRPG impressora = new ImpressoraRPG();

        private final Pocao pocaoPequena = criarPocao(
                "Poção Pequena", 20, 10);

        private final Pocao pocaoGrande = criarPocao(
                "Poção Grande", 50, 20);

        private final Arma espadaMadeira = criarArma(
                "Espada de Madeira", 2, 15);

        private final Arma espadaFerro = criarArma(
                "Espada de Ferro", 8, 50);

        private Pocao pocaoDeBatalha = pocaoPequena;

        private static Pocao criarPocao(String nome, int cura, int preco) {
            Pocao p = new Pocao();
            p.nome = nome;
            p.pontosCura = cura;
            p.preco = preco;
            return p;
        }

        private static Arma criarArma(String nome, int bonus, int preco) {
            Arma a = new Arma();
            a.nome = nome;
            a.bonusAtaque = bonus;
            a.preco = preco;
            return a;
        }

        public void configurar(Heroi heroi, Fase[] fases) {
            this.heroi = heroi;
            this.fases = fases;
            this.indiceFaseAtual = 0;
            this.emExecucao = true;
        }

        public void exibirBoasVindas() {
            System.out.println("\n=====================================");
            System.out.println("       RPG - A JORNADA DE ELDORIA");
            System.out.println("=====================================");
            System.out.println("Herói: " + heroi.nome);
            System.out.println();
            System.out.println("O Reino de Eldoria está ameaçado.");
            System.out.println("Criaturas sombrias invadiram as florestas,");
            System.out.println("as cavernas e o castelo.");
            System.out.println("Sua missão é derrotar o Guardião Sombrio");
            System.out.println("e salvar o reino!");
            System.out.println("=====================================");
        }

        public void exibirMenu() {
            System.out.println("\n================================");
            System.out.println("          RPG - ELDORIA");
            System.out.println("================================");
            System.out.println("1 - Ver status do herói");
            System.out.println("2 - Explorar / Lutar");
            System.out.println("3 - Abrir inventário");
            System.out.println("4 - Visitar loja");
            System.out.println("5 - Sair do jogo");
            System.out.println("Escolha uma opção:");
        }

        public int lerOpcao(Scanner scanner) {
            while (true) {
                try {
                    return Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida! Digite um número.");
                    exibirMenu();
                }
            }
        }

        public void executarOpcao(int opcao, Scanner scanner) {
            switch (opcao) {
                case 1:
                    impressora.imprimirHeroi(heroi);
                    break;

                case 2:
                    explorar(scanner);
                    break;

                case 3:
                    abrirInventario(scanner);
                    break;

                case 4:
                    visitarLoja(scanner);
                    break;

                case 5:
                    emExecucao = false;
                    System.out.println("Obrigado por jogar!");
                    break;

                default:
                    System.out.println("Opção inexistente.");
            }
        }

        public void explorar(Scanner scanner) {
            if (indiceFaseAtual >= fases.length) {
                return;
            }

            Fase fase = fases[indiceFaseAtual];

            if (fase.concluida) {
                avancarFase();
                return;
            }

            System.out.println("\nVocê entrou em: " + fase.nome);
            System.out.println("Um " + fase.inimigo.nome + " apareceu!");

            boolean venceu = batalha.iniciarBatalha(
                    heroi, fase.inimigo, pocaoDeBatalha, scanner);

            if (venceu) {
                avancarFase();
            } else if (!heroi.estaVivo()) {
                exibirGameOver();
                emExecucao = false;
            }
        }

        public void avancarFase() {
            if (indiceFaseAtual >= fases.length) {
                return;
            }

            Fase fase = fases[indiceFaseAtual];

            if (!fase.concluida && !fase.inimigo.estaVivo()
                    && heroi.estaVivo()) {

                fase.concluida = true;

                heroi.receberRecompensa(fase.inimigo);
                System.out.println("\nRecompensas recebidas!");
                System.out.println("Ouro: " + fase.inimigo.ouroRecompensa);
                System.out.println("Experiência: "
                        + fase.inimigo.experienciaRecompensa);

                heroi.verificarSubidaDeNivel();

                indiceFaseAtual++;

                if (indiceFaseAtual >= fases.length) {
                    exibirVitoria();
                    emExecucao = false;
                } else {
                    System.out.println("\nNova fase desbloqueada: "
                            + fases[indiceFaseAtual].nome);
                }
            }
        }

        public void abrirInventario(Scanner scanner) {
            int opcao;

            do {
                impressora.imprimirInventario(heroi);

                System.out.println("\n1 - Usar poção pequena");
                System.out.println("2 - Usar poção grande");
                System.out.println("0 - Voltar");

                opcao = lerNumeroSimples(scanner);

                if (opcao == 1) {
                    System.out.println(heroi.usarPocao(pocaoPequena)
                            ? "Poção utilizada!" : "Não foi possível usar.");
                } else if (opcao == 2) {
                    System.out.println(heroi.usarPocao(pocaoGrande)
                            ? "Poção utilizada!" : "Não foi possível usar.");
                } else if (opcao != 0) {
                    System.out.println("Opção inválida.");
                }

            } while (opcao != 0);
        }

        public void visitarLoja(Scanner scanner) {
            int opcao;

            do {
                System.out.println("\n========== LOJA ==========");
                System.out.println("Ouro disponível: " + heroi.ouro);
                System.out.println("1 - Poção Pequena: 10 ouro");
                System.out.println("2 - Poção Grande: 20 ouro");
                System.out.println("3 - Espada de Madeira: 15 ouro");
                System.out.println("4 - Espada de Ferro: 50 ouro");
                System.out.println("0 - Voltar");

                opcao = lerNumeroSimples(scanner);

                boolean comprou = false;

                switch (opcao) {
                    case 1:
                        comprou = loja.comprarPocao(heroi, pocaoPequena);
                        break;
                    case 2:
                        comprou = loja.comprarPocao(heroi, pocaoGrande);
                        break;
                    case 3:
                        comprou = loja.comprarArma(heroi, espadaMadeira);
                        break;
                    case 4:
                        comprou = loja.comprarArma(heroi, espadaFerro);
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }

                if (opcao >= 1 && opcao <= 4) {
                    System.out.println(comprou
                            ? "Compra realizada com sucesso!"
                            : "Ouro insuficiente ou produto inválido.");
                }

            } while (opcao != 0);
        }

        private int lerNumeroSimples(Scanner scanner) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
                return -1;
            }
        }

        public void iniciar(Scanner scanner) {
            exibirBoasVindas();

            while (emExecucao && heroi.estaVivo()) {
                exibirMenu();

                int opcao = lerOpcao(scanner);
                executarOpcao(opcao, scanner);
            }

            if (!heroi.estaVivo()) {
                exibirGameOver();
            }
        }

        private void exibirVitoria() {
            System.out.println("\n=====================================");
            System.out.println("          PARABÉNS, HERÓI!");
            System.out.println("=====================================");
            System.out.println("Você derrotou o Guardião Sombrio!");
            System.out.println("O Reino de Eldoria foi salvo!");
            System.out.println("Obrigado por jogar.");
            System.out.println("=====================================");
        }

        private void exibirGameOver() {
            System.out.println("\n=====================================");
            System.out.println("              GAME OVER");
            System.out.println("=====================================");
            System.out.println("Seu herói foi derrotado.");
            System.out.println("Sua jornada terminou...");
            System.out.println("=====================================");
        }
    }


