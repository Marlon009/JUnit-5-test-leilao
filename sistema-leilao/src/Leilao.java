import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Leilao {
    private String descricao;
    private List<Lance> lances;
    private Map<Usuario, Integer> lancesPorUsuario;
    private static final int MAX_LANCES_POR_USUARIO = 5;

    public Leilao(String descricao) {
        this.descricao = descricao;
        this.lances = new ArrayList<>();
        this.lancesPorUsuario = new HashMap<>();
    }

    public void propoe(Lance lance) {
        if (lance == null) {
            throw new IllegalArgumentException("Lance não pode ser nulo");
        }

        Usuario usuario = lance.getUsuario();
        double valorLance = lance.getValor();

        // Regra 1: Não aceitar lances com valores decrescentes
        if (!lances.isEmpty() && valorLance <= getUltimoLance().getValor()) {
            throw new IllegalArgumentException("Lance deve ser maior que o último lance");
        }

        // Regra 2: Verificar limite máximo de lances por usuário
        int lancesUsuario = lancesPorUsuario.getOrDefault(usuario, 0);
        if (lancesUsuario >= MAX_LANCES_POR_USUARIO) {
            throw new IllegalArgumentException("Usuário atingiu o limite máximo de " + MAX_LANCES_POR_USUARIO + " lances");
        }

        // Regra 3: Usuário não pode dar dois lances consecutivos
        if (!lances.isEmpty() && usuario.equals(getUltimoLance().getUsuario())) {
            throw new IllegalArgumentException("Usuário não pode dar dois lances consecutivos");
        }

        // Adiciona o lance válido
        lances.add(lance);
        lancesPorUsuario.put(usuario, lancesUsuario + 1);
    }

    public List<Lance> getLances() {
        return new ArrayList<>(lances);
    }

    public String getDescricao() {
        return descricao;
    }

    private Lance getUltimoLance() {
        return lances.get(lances.size() - 1);
    }

    public int getQuantidadeLancesPorUsuario(Usuario usuario) {
        return lancesPorUsuario.getOrDefault(usuario, 0);
    }
}