package domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transacao {
    private TipoTransacao tipoTransacao;
    private BigDecimal valor;
    private LocalDateTime dataTransacao;
    private String descricao;

    public Transacao(TipoTransacao tipoTransacao, BigDecimal valor, String descricao) {
        this.tipoTransacao = tipoTransacao;
        this.valor = valor;
        this.dataTransacao = LocalDateTime.now();
        this.descricao = descricao;
    }

    public TipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }

    public void setTipoTransacao(TipoTransacao tipoTransacao) {
        this.tipoTransacao = tipoTransacao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataTransacao() {
        return dataTransacao;
    }

    public void setDataTransacao(LocalDateTime dataTransacao) {
        this.dataTransacao = dataTransacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
