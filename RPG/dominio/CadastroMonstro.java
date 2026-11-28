package RPG.dominio;

public class CadastroMonstro {

        public void cadastrar(Monstro monstro, String nome,
                              int vida, int ataque, int defesa,
                              int ouro, int experiencia) {

            if (monstro == null || nome == null || nome.trim().isEmpty()
                    || vida <= 0 || ataque < 0 || defesa < 0
                    || ouro < 0 || experiencia < 0) {
                System.out.println("Dados inválidos para monstro.");
                return;
            }

            monstro.nome = nome;
            monstro.vida = vida;
            monstro.ataque = ataque;
            monstro.defesa = defesa;
            monstro.ouroRecompensa = ouro;
            monstro.experienciaRecompensa = experiencia;
        }
    }


