import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LeilaoTest {
    private Leilao leilao;
    private Usuario joao;
    private Usuario maria;

    @BeforeEach
    void setUp() {
        leilao = new Leilao("PlayStation 5");
        joao = new Usuario("João");
        maria = new Usuario("Maria");
    }

    @Test
    void deveAceitarPrimeiroLance() {
        Lance lance = new Lance(joao, 1000.0);
        leilao.propoe(lance);

        assertEquals(1, leilao.getLances().size());
        assertEquals(lance, leilao.getLances().get(0));
    }

    @Test
    void deveAceitarLancesConsecutivosDeUsuariosDiferentes() {
        leilao.propoe(new Lance(joao, 1000.0));
        leilao.propoe(new Lance(maria, 1100.0));

        assertEquals(2, leilao.getLances().size());
        assertEquals(1000.0, leilao.getLances().get(0).getValor());
        assertEquals(1100.0, leilao.getLances().get(1).getValor());
    }

    @Test
    void naoDeveAceitarDoisLancesConsecutivosDoMesmoUsuario() {
        leilao.propoe(new Lance(joao, 1000.0));

        assertThrows(IllegalArgumentException.class, () -> {
            leilao.propoe(new Lance(joao, 1100.0));
        });
    }

    @Test
    void naoDeveAceitarLanceComValorMenorQueOUltimo() {
        leilao.propoe(new Lance(joao, 1000.0));
        leilao.propoe(new Lance(maria, 1100.0));

        assertThrows(IllegalArgumentException.class, () -> {
            leilao.propoe(new Lance(joao, 1050.0));
        });
    }

    @Test
    void naoDeveAceitarMaisDeCincoLancesPorUsuario() {
        Usuario pedro = new Usuario("Pedro");

        // João dá 5 lances
        for (int i = 1; i <= 5; i++) {
            leilao.propoe(new Lance(joao, 1000.0 * i));
            if (i < 5) {
                leilao.propoe(new Lance(maria, 1500.0 * i));
            }
        }

        // João tenta dar o 6º lance
        assertThrows(IllegalArgumentException.class, () -> {
            leilao.propoe(new Lance(joao, 6000.0));
        });
    }

    @Test
    void naoDeveAceitarLanceNulo() {
        assertThrows(IllegalArgumentException.class, () -> {
            leilao.propoe(null);
        });
    }

    @Test
    void naoDeveAceitarLanceComValorZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Lance(joao, 0.0);
        });
    }

    @Test
    void deveFuncionarComListaVazia() {
        assertTrue(leilao.getLances().isEmpty());
        assertEquals(0, leilao.getLances().size());
    }
}