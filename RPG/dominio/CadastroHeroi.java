package RPG.dominio;

public class CadastroHeroi {


        public boolean cadastrar(Heroi heroi, String nome,
                                 int vidaMaxima, int ataque, int defesa) {

            if (heroi == null || nome == null || nome.trim().isEmpty()
                    || vidaMaxima <= 0 || ataque < 0 || defesa < 0) {
                System.out.println("Dados inválidos para cadastro.");
                return false;
            }

            heroi.nome = nome;
            heroi.vidaMaxima = vidaMaxima;
            heroi.vida = vidaMaxima;
            heroi.ataque = ataque;
            heroi.defesa = defesa;
            heroi.nivel = 1;
            heroi.experiencia = 0;
            heroi.ouro = 30;

            heroi.inventario = new Inventario();
            heroi.inventario.quantidadePocoes = 2;

            return true;
        }
    }

