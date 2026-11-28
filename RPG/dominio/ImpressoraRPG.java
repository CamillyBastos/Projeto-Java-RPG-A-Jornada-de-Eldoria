package RPG.dominio;

public class ImpressoraRPG {

        public void imprimirHeroi(Heroi heroi) {
            System.out.println(heroi.gerarResumo());
        }

        public void imprimirMonstro(Monstro monstro) {
            System.out.println(monstro.gerarResumo());
        }

        public void imprimirInventario(Heroi heroi) {
            System.out.println("\n=== INVENTÁRIO ===");
            System.out.println("Herói: " + heroi.nome);

            if (heroi.inventario == null ||
                    heroi.inventario.armaEquipada == null) {
                System.out.println("Nenhuma arma equipada.");
            } else {
                Arma arma = heroi.inventario.armaEquipada;
                System.out.println("Arma: " + arma.nome);
                System.out.println("Bônus de ataque: +" + arma.bonusAtaque);
            }

            int pocoes = heroi.inventario == null
                    ? 0 : heroi.inventario.quantidadePocoes;

            System.out.println("Poções: " + pocoes);
            System.out.println("Ouro: " + heroi.ouro);
        }
    }


