package modelo;

import java.math.BigDecimal;

public class Orcamento {
    public BigDecimal valorOrcamento;
    public String icmsRegiao;

    public Orcamento(String icmsRegiao, BigDecimal valorOrcamento) {
        this.icmsRegiao = icmsRegiao;
        this.valorOrcamento = valorOrcamento;
    }
}
