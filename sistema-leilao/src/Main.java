public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE LEILÃO ===");

        // Criando usuários
        Usuario joao = new Usuario("João");
        Usuario maria = new Usuario("Maria");
        Usuario pedro = new Usuario("Pedro");

        // Criando leilão
        Leilao leilao = new Leilao("PlayStation 5");

        try {
            // Realizando lances
            leilao.propoe(new Lance(joao, 1000.0));
            leilao.propoe(new Lance(maria, 1100.0));
            leilao.propoe(new Lance(joao, 1200.0));
            leilao.propoe(new Lance(maria, 1300.0));
            leilao.propoe(new Lance(pedro, 1400.0));

            System.out.println("Lances realizados com sucesso!");
            System.out.println("Total de lances: " + leilao.getLances().size());
            System.out.println("Lances de João: " + leilao.getQuantidadeLancesPorUsuario(joao));
            System.out.println("Lances de Maria: " + leilao.getQuantidadeLancesPorUsuario(maria));

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Testando regras de negócio
        System.out.println("\n=== TESTANDO REGRAS ===");

        // Teste: Lance com valor menor
        try {
            leilao.propoe(new Lance(joao, 1000.0)); // Valor menor que o último
        } catch (Exception e) {
            System.out.println("Regra 1 - Lance decrescente: " + e.getMessage());
        }

        // Teste: Usuário com muitos lances
        Leilao leilao2 = new Leilao("Xbox Series X");
        Usuario usuarioTeste = new Usuario("Teste");

        try {
            for (int i = 1; i <= 6; i++) {
                leilao2.propoe(new Lance(usuarioTeste, 1000.0 * i));
                if (i < 6) {
                    leilao2.propoe(new Lance(new Usuario("Outro" + i), 1500.0 * i));
                }
            }
        } catch (Exception e) {
            System.out.println("Regra 2 - Limite de lances: " + e.getMessage());
        }
    }
}