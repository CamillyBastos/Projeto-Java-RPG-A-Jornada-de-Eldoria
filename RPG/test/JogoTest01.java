package RPG.test;
import java.util.Scanner;
import RPG.dominio.*;

public class JogoTest01 {

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            System.out.println("Bem-vindo ao RPG: A Jornada de Eldoria!");

            Heroi heroi = new Heroi();

            System.out.print("\nDigite o nome do seu herói: ");
            String nome = scanner.nextLine();

            CadastroHeroi cadastro = new CadastroHeroi();

            boolean cadastrado = cadastro.cadastrar(
                    heroi, nome, 100, 15, 5);

            if (!cadastrado) {
                System.out.println("Não foi possível criar o herói.");
                scanner.close();
                return;
            }

            CadastroMonstro cadastroMonstro = new CadastroMonstro();

            Monstro goblin = new Monstro();
            cadastroMonstro.cadastrar(
                    goblin, "Goblin", 30, 6, 1, 20, 50);

            Monstro esqueleto = new Monstro();
            cadastroMonstro.cadastrar(
                    esqueleto, "Esqueleto", 45, 9, 2, 35, 100);

            Monstro guardiao = new Monstro();
            cadastroMonstro.cadastrar(
                    guardiao, "Guardião Sombrio", 75, 12, 3, 100, 200);

            Fase floresta = new Fase();
            floresta.nome = "Floresta Sombria";
            floresta.inimigo = goblin;
            floresta.concluida = false;

            Fase caverna = new Fase();
            caverna.nome = "Caverna dos Ossos";
            caverna.inimigo = esqueleto;
            caverna.concluida = false;

            Fase castelo = new Fase();
            castelo.nome = "Castelo das Sombras";
            castelo.inimigo = guardiao;
            castelo.concluida = false;

            Fase[] fases = {
                    floresta,
                    caverna,
                    castelo
            };

            Jogo jogo = new Jogo();
            jogo.titulo = "A Jornada de Eldoria";
            jogo.configurar(heroi, fases);

            jogo.iniciar(scanner);

            scanner.close();
        }
    }


