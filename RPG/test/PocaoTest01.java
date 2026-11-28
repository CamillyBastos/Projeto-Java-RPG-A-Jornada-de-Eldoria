package RPG.test;
import RPG.dominio.*;

public class PocaoTest01 {

        public static void main(String[] args) {

            Heroi heroi = new Heroi();
            new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 15, 5);

            Pocao pequena = new Pocao();
            pequena.nome = "Poção Pequena";
            pequena.pontosCura = 20;
            pequena.preco = 10;

            Pocao grande = new Pocao();
            grande.nome = "Poção Grande";
            grande.pontosCura = 50;
            grande.preco = 20;

            heroi.vida = 50;

            System.out.println("Vida inicial: " + heroi.vida);
            System.out.println("Usou poção? " + heroi.usarPocao(pequena));
            System.out.println("Vida atual: " + heroi.vida);

            heroi.vida = 100;
            System.out.println("Vida completa: " + heroi.usarPocao(grande));

            heroi.vida = 50;
            heroi.inventario.quantidadePocoes = 0;

            System.out.println("Sem poções: " + heroi.usarPocao(grande));

            heroi.inventario.quantidadePocoes = 2;
            heroi.vida = 90;

            System.out.println("Cura limitada: " + heroi.usarPocao(grande));
            System.out.println("Vida final: " + heroi.vida);

            pequena.pontosCura = -10;
            System.out.println("Cura inválida: " + heroi.usarPocao(pequena));
        }
    }

