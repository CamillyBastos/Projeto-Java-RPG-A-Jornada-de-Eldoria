package RPG.test;
import RPG.dominio.Arma;
public class ArmaTest01 {

        public static void main(String[] args) {

            Arma madeira = new Arma();
            madeira.nome = "Espada de Madeira";
            madeira.bonusAtaque = 2;
            madeira.preco = 15;

            Arma ferro = new Arma();
            ferro.nome = "Espada de Ferro";
            ferro.bonusAtaque = 8;
            ferro.preco = 50;

            System.out.println(madeira.nome + " | Bônus: +"
                    + madeira.bonusAtaque + " | Preço: " + madeira.preco);

            System.out.println(ferro.nome + " | Bônus: +"
                    + ferro.bonusAtaque + " | Preço: " + ferro.preco);
        }
    }


