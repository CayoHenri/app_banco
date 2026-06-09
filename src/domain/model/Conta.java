package domain.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Conta {
    private BigDecimal saldo;
    private List<Transacao> transacoes;
    private final TipoConta tipoConta;

    public Conta(TipoConta tipoConta) {
        this.tipoConta = tipoConta;
        this.saldo = BigDecimal.ZERO;
        this.transacoes = new ArrayList<>();
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }

    public void setTransacoes(List<Transacao> transacoes) {
        this.transacoes = transacoes;
    }

    public TipoConta getTipoConta() {
        return tipoConta;
    }

    public void depositar(BigDecimal valor) {
        this.saldo = this.saldo.add(valor);
        transacoes.add(new Transacao(TipoTransacao.DEPOSITO, valor, "Depósito"));
    }

    public void sacar(BigDecimal valor) {
        this.saldo = this.saldo.subtract(valor);
        transacoes.add(new Transacao(TipoTransacao.SAQUE, valor, "Saldo"));
    }

    public void transferir(BigDecimal valor) {
        this.saldo = this.saldo.subtract(valor);
        transacoes.add(new Transacao(TipoTransacao.TRANSFERENCIA_DE_SAIDA, valor, "Transferencia"));
    }
}
