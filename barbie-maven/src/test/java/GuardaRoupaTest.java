import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GuardaRoupaTest {

    private GuardaRoupa guardaRoupa;

    @BeforeEach
    void setUp() {
        guardaRoupa = new GuardaRoupa(500.0);
    }

    @Test
    void descontoNormalCalculaCorretamente() {
        assertEquals(80.0, guardaRoupa.precoComDesconto(100.0, 20.0), 0.001);
    }

    @Test
    void descontoZeroMantemPreco() {
        assertEquals(100.0, guardaRoupa.precoComDesconto(100.0, 0.0), 0.001);
    }

    @Test
    void desconto100DeixaPrecoZero() {
        assertEquals(0.0, guardaRoupa.precoComDesconto(100.0, 100.0), 0.001);
    }

    @Test
    void descontoNegativoDeveAvisar() {
        assertThrows(IllegalArgumentException.class,
                () -> guardaRoupa.precoComDesconto(100.0, -10.0));
    }

    @Test
    void descontoAcimaDe100DeveAvisar() {
        assertThrows(IllegalArgumentException.class,
                () -> guardaRoupa.precoComDesconto(100.0, 150.0));
    }

    @Test
    void precoMenorQueOrcamentoCabe() {
        assertTrue(guardaRoupa.cabeNoOrcamento(499.99));
    }

    @Test
    void precoMaiorQueOrcamentoNaoCabe() {
        assertFalse(guardaRoupa.cabeNoOrcamento(500.01));
    }

    @Test
    void precoIgualAoOrcamentoDeveCaber() {
        assertTrue(guardaRoupa.cabeNoOrcamento(500.0));
    }


    @Test
    void precoBaixoNaoEhGala() {
        assertFalse(guardaRoupa.ehDeGala(100.0));
    }

    @Test
    void precoAltoEhGala() {
        assertTrue(guardaRoupa.ehDeGala(200.01));
    }

    @Test
    void precoExatamente200NaoEhGala() {
        assertFalse(guardaRoupa.ehDeGala(200.0));
    }

    @Test
    void compraDescontaDoOrcamento() {
        guardaRoupa.registrarCompra(150.0);
        assertEquals(350.0, guardaRoupa.getOrcamento(), 0.001);
    }

    @Test
    void orcamentoInicialEhRetornado() {
        assertEquals(500.0, guardaRoupa.getOrcamento(), 0.001);
    }
}
