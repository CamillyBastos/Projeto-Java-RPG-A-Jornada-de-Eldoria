package RPG.dominio;

public class Loja {

        public boolean comprarPocao(Heroi heroi, Pocao pocao) {
            if (heroi == null || heroi.inventario == null || pocao == null
                    || pocao.preco <= 0 || heroi.ouro < pocao.preco) {
                return false;
            }

            heroi.ouro -= pocao.preco;
            heroi.inventario.quantidadePocoes++;
            return true;
        }

        public boolean comprarArma(Heroi heroi, Arma arma) {
            if (heroi == null || heroi.inventario == null || arma == null
                    || arma.preco <= 0 || arma.bonusAtaque < 0
                    || heroi.ouro < arma.preco) {
                return false;
            }

            heroi.ouro -= arma.preco;
            heroi.inventario.armaEquipada = arma;
            return true;
        }
    }


