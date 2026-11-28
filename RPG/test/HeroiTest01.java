package RPG.test;
import RPG.dominio.*;

public class HeroiTest01 {

        public static void main(String[] args) {

            Heroi arthur = new Heroi();
            Heroi luna = new Heroi();

            CadastroHeroi cadastro = new CadastroHeroi();

            cadastro.cadastrar(arthur, "Arthur", 100, 15, 5);
            cadastro.cadastrar(luna, "Luna", 80, 20, 3);

            System.out.println(arthur.gerarResumo());
            System.out.println("\n" + luna.gerarResumo());

            System.out.println("\nArthur está vivo? " + arthur.estaVivo());
            System.out.println("Luna está viva? " + luna.estaVivo());

            Arma espada = new Arma();
            espada.nome = "Espada de Ferro";
            espada.bonusAtaque = 8;

            arthur.inventario.armaEquipada = espada;

            System.out.println("Ataque total: " + arthur.calcularAtaqueTotal());
            System.out.println("Dano contra defesa 3: " + arthur.calcularDano(3));

            arthur.receberDano(30);
            arthur.curar(20);

            System.out.println(arthur.gerarResumo());
        }
    }


