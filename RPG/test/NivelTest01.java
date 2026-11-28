package RPG.test;
import RPG.dominio.*;

public class NivelTest01 {
        public static void main(String[] args) {

            Heroi heroi = new Heroi();
            new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 15, 5);

            System.out.println("=== TESTE 1 ===");
            heroi.experiencia = 50;
            heroi.verificarSubidaDeNivel();
            System.out.println(heroi.gerarResumo());
            System.out.println("Experiência: " + heroi.experiencia);

            System.out.println("\n=== TESTE 2 ===");
            heroi.experiencia = 100;
            heroi.verificarSubidaDeNivel();
            System.out.println(heroi.gerarResumo());
            System.out.println("Experiência: " + heroi.experiencia);

            System.out.println("\n=== TESTE 3 ===");
            heroi.experiencia = 500;
            heroi.verificarSubidaDeNivel();
            System.out.println(heroi.gerarResumo());
            System.out.println("Experiência: " + heroi.experiencia);

            System.out.println("\n=== TESTE 4 ===");
            heroi.experiencia = 0;
            heroi.verificarSubidaDeNivel();
            System.out.println(heroi.gerarResumo());
        }
    }

