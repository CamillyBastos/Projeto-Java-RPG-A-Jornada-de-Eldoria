package RPG.test;
import RPG.dominio.*;

public class ReferenciaTest01 {
        public static void main(String[] args) {

            Heroi heroi = new Heroi();
            new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 15, 5);

            Monstro goblin = new Monstro();
            new CadastroMonstro().cadastrar(
                    goblin, "Goblin", 30, 6, 1, 20, 50);

            Batalha batalha = new Batalha();

            System.out.println("Vida antes: " + goblin.vida);

            batalha.atacarComHeroi(heroi, goblin);

            System.out.println("Vida depois: " + goblin.vida);

            Monstro outroGoblin = goblin;

            System.out.println("Vida pela primeira referência: " + goblin.vida);
            System.out.println("Vida pela segunda referência: " + outroGoblin.vida);
        }
    }


