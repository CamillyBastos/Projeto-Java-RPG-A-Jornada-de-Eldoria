package RPG.dominio;

    public class Monstro {
        public String nome;
        public int vida;
        public int ataque;
        public int defesa;
        public int ouroRecompensa;
        public int experienciaRecompensa;

        public boolean estaVivo() {
            return vida > 0;
        }

        public int calcularDano(int defesaHeroi) {
            return Math.max(1, ataque - defesaHeroi);
        }

        public void receberDano(int dano) {
            if (dano > 0) {
                vida = Math.max(0, vida - dano);
            }
        }

        public String gerarResumo() {
            return "Monstro: " + nome
                    + "\nVida: " + vida
                    + "\nAtaque: " + ataque
                    + "\nDefesa: " + defesa
                    + "\nOuro: " + ouroRecompensa
                    + "\nExperiência: " + experienciaRecompensa;
        }
    }


