package RPG.test;
import RPG.dominio.*;

public class LojaTest01 {
        public static void main(String[] args) {

            Heroi heroi = new Heroi();
            new CadastroHeroi().cadastrar(heroi, "Luna", 80, 20, 3);

            Loja loja = new Loja();

            Pocao pocao = new Pocao();
            pocao.nome = "Poção Pequena";
            pocao.pontosCura = 20;
            pocao.preco = 10;

            Arma arma = new Arma();
            arma.nome = "Espada de Ferro";
            arma.bonusAtaque = 8;
            arma.preco = 50;

            System.out.println("Ouro inicial: " + heroi.ouro);

            System.out.println("Compra de poção: "
                    + loja.comprarPocao(heroi, pocao));

            System.out.println("Poções: "
                    + heroi.inventario.quantidadePocoes);

            System.out.println("Compra de arma: "
                    + loja.comprarArma(heroi, arma));

            System.out.println("Ataque total: "
                    + heroi.calcularAtaqueTotal());

            System.out.println("Ouro restante: " + heroi.ouro);

            heroi.ouro = 0;
            System.out.println("Compra sem ouro: "
                    + loja.comprarPocao(heroi, pocao));

            System.out.println("Ouro negativo? " + (heroi.ouro < 0));
        }
    }


