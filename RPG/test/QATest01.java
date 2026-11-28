package RPG.test;

public class QATest01 {
        public static void main(String[] args) {

            String[][] testes = {
                    {"QA-001", "Cadastro do herói",
                            "Cadastrar Arthur com 100 de vida",
                            "Herói cadastrado corretamente"},

                    {"QA-002", "Compra de poção",
                            "Herói com ouro suficiente",
                            "Poção adicionada ao inventário"},

                    {"QA-003", "Compra de arma",
                            "Herói com 50 de ouro",
                            "Arma equipada e ataque atualizado"},

                    {"QA-004", "Uso de poção",
                            "Herói com 50 de vida",
                            "Vida recuperada sem ultrapassar o máximo"},

                    {"QA-005", "Vitória em batalha",
                            "Herói contra Goblin",
                            "Goblin derrotado e recompensa recebida"},

                    {"QA-006", "Derrota em batalha",
                            "Herói com 1 de vida",
                            "Game Over após morrer"},

                    {"QA-007", "Fuga do combate",
                            "Jogador escolhe opção 3",
                            "Combate encerrado sem recompensa"},

                    {"QA-008", "Subida de nível",
                            "Herói com experiência suficiente",
                            "Nível, ataque e vida máxima atualizados"},

                    {"QA-009", "Entrada inválida",
                            "Jogador digita abc",
                            "Sistema informa erro e continua"},

                    {"QA-010", "Vitória contra chefe",
                            "Herói derrota Guardião Sombrio",
                            "Mensagem de vitória exibida"}
            };

            System.out.println("======================================");
            System.out.println("       RELATÓRIO DE QA - ELDORIA");
            System.out.println("======================================");

            for (String[] teste : testes) {

                System.out.println("\nIdentificação: " + teste[0]);
                System.out.println("Funcionalidade: " + teste[1]);
                System.out.println("Entrada: " + teste[2]);
                System.out.println("Resultado esperado: " + teste[3]);
                System.out.println("Resultado obtido: A verificar durante execução");
                System.out.println("Status: PENDENTE");
                System.out.println("Observações: Aguardando teste.");
            }
        }
    }


