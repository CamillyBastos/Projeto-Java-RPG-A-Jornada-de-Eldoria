package RPG.test;
import RPG.dominio.*;

public class BatalhaTest01 {
        public static void main(String[] args) {

            int[] vidasHeroi = {100, 1, 100, 0, 100};
            int[] vidasMonstro = {30, 30, 1, 30, 0};

            for (int i = 0; i < vidasHeroi.length; i++) {

                Heroi heroi = new Heroi();
                new CadastroHeroi().cadastrar(
                        heroi, "Herói", 100, 15, 5);

                Monstro monstro = new Monstro();
                new CadastroMonstro().cadastrar(
                        monstro, "Monstro", 30, 6, 1, 10, 20);

                heroi.vida = vidasHeroi[i];
                monstro.vida = vidasMonstro[i];

                System.out.println("\nTeste " + (i + 1));

                new Batalha().executarTurno(heroi, monstro);

                System.out.println("Vida herói: " + heroi.vida);
                System.out.println("Vida monstro: " + monstro.vida);
            }
        }
    }

