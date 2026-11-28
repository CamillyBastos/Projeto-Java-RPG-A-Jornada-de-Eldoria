package RPG.dominio;
import java.util.Scanner;

public class Batalha {

        public void atacarComHeroi(Heroi heroi, Monstro monstro) {
            if (heroi.estaVivo() && monstro.estaVivo()) {
                int dano = heroi.calcularDano(monstro.defesa);
                monstro.receberDano(dano);
                System.out.println(heroi.nome + " causou " + dano + " de dano!");
            }
        }

        public void atacarComMonstro(Monstro monstro, Heroi heroi) {
            if (monstro.estaVivo() && heroi.estaVivo()) {
                int dano = monstro.calcularDano(heroi.defesa);
                heroi.receberDano(dano);
                System.out.println(monstro.nome + " causou " + dano + " de dano!");
            }
        }

        public void executarTurno(Heroi heroi, Monstro monstro) {
            atacarComHeroi(heroi, monstro);

            if (monstro.estaVivo()) {
                atacarComMonstro(monstro, heroi);
            }

            System.out.println("Vida do herói: " + heroi.vida);
            System.out.println("Vida do monstro: " + monstro.vida);
        }

        public boolean iniciarBatalha(Heroi heroi, Monstro monstro,
                                      Pocao pocao, Scanner scanner) {

            while (heroi.estaVivo() && monstro.estaVivo()) {
                System.out.println("\n=== BATALHA ===");
                System.out.println("Herói: " + heroi.vida + " HP");
                System.out.println(monstro.nome + ": " + monstro.vida + " HP");
                System.out.println("1 - Atacar");
                System.out.println("2 - Usar poção");
                System.out.println("3 - Fugir");
                System.out.print("Escolha: ");

                String entrada = scanner.nextLine();

                if (entrada.equals("1")) {
                    atacarComHeroi(heroi, monstro);
                } else if (entrada.equals("2")) {
                    if (!heroi.usarPocao(pocao)) {
                        System.out.println("Não foi possível usar a poção.");
                        continue;
                    }
                    System.out.println("Poção utilizada!");
                } else if (entrada.equals("3")) {
                    System.out.println("Você fugiu da batalha!");
                    return false;
                } else {
                    System.out.println("Opção inválida.");
                    continue;
                }

                if (monstro.estaVivo() && heroi.estaVivo()) {
                    atacarComMonstro(monstro, heroi);
                }
            }

            if (heroi.estaVivo() && !monstro.estaVivo()) {
                System.out.println("Você venceu a batalha!");
                return true;
            }

            System.out.println("Você foi derrotado!");
            return false;
        }
    }


