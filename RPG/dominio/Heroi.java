package RPG.dominio;

public class Heroi {

        public String nome;
        public int vida;
        public int vidaMaxima;
        public int ataque;
        public int defesa;
        public int nivel;
        public int experiencia;
        public int ouro;
        public Inventario inventario;

        public boolean estaVivo() {
            return vida > 0;
        }

        public int calcularAtaqueTotal() {
            if (inventario != null && inventario.armaEquipada != null) {
                return ataque + inventario.armaEquipada.bonusAtaque;
            }
            return ataque;
        }

        public int calcularDano(int defesaInimigo) {
            return Math.max(1, calcularAtaqueTotal() - defesaInimigo);
        }

        public void receberDano(int dano) {
            if (dano > 0) {
                vida = Math.max(0, vida - dano);
            }
        }

        public void curar(int pontosDeCura) {
            if (pontosDeCura > 0 && estaVivo()) {
                vida = Math.min(vidaMaxima, vida + pontosDeCura);
            }
        }

        public String gerarResumo() {
            return "Herói: " + nome
                    + "\nVida: " + vida + "/" + vidaMaxima
                    + "\nAtaque total: " + calcularAtaqueTotal()
                    + "\nDefesa: " + defesa
                    + "\nNível: " + nivel;
        }

        public boolean usarPocao(Pocao pocao) {
            if (inventario == null || pocao == null) return false;

            if (inventario.quantidadePocoes <= 0 ||
                    vida <= 0 || vida >= vidaMaxima ||
                    pocao.pontosCura <= 0) {
                return false;
            }

            curar(pocao.pontosCura);
            inventario.quantidadePocoes--;
            return true;
        }

        public void receberRecompensa(Monstro monstro) {
            if (monstro != null) {
                ouro += monstro.ouroRecompensa;
                experiencia += monstro.experienciaRecompensa;
            }
        }

        public void verificarSubidaDeNivel() {
            while (experiencia >= nivel * 100) {
                experiencia -= nivel * 100;
                nivel++;
                ataque += 3;
                vidaMaxima += 10;
                vida = vidaMaxima;

                System.out.println("Parabéns! Você subiu para o nível " + nivel + "!");
            }
        }
    }



