package RPG.test;
import RPG.dominio.*;

public class MonstroTest01 {

        public static void main(String[] args) {

            CadastroMonstro cadastro = new CadastroMonstro();

            Monstro goblin = new Monstro();
            Monstro esqueleto = new Monstro();
            Monstro guardiao = new Monstro();

            cadastro.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 50);
            cadastro.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 35, 100);
            cadastro.cadastrar(guardiao, "Guardião Sombrio", 75, 12, 3, 100, 200);

            System.out.println(goblin.gerarResumo());
            System.out.println("\n" + esqueleto.gerarResumo());
            System.out.println("\n" + guardiao.gerarResumo());

            goblin.receberDano(30);

            System.out.println("\nGoblin está vivo? " + goblin.estaVivo());
        }
    }


