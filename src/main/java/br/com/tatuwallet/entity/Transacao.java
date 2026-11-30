package br.com.tatuwallet.entity;

import br.com.tatuwallet.Enum.StatusTransacao;
import br.com.tatuwallet.Enum.TipoTransacao;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;

@Entity
@Table(name = "transacao")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_carteira_origem", nullable = false, updatable = false)
    private Carteira carteiraOrigem;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "tipo", nullable = false, columnDefinition = "tipo_transacao_enum")
    private TipoTransacao tipo = TipoTransacao.transferencia;

    @Column(name = "id_cripto", nullable = false, updatable = false)
    private Long idCripto = 5L; // 1 = ETH

    @Column(name = "endereco_destino", length = 128, updatable = false)
    private String enderecoDestino;

    @Column(name = "valor_unitario", nullable = false, precision = 30, scale = 18, updatable = false)
    private BigDecimal valor;

    @Column(name = "valor_wei", nullable = false, precision = 78, scale = 0, updatable = false)
    private BigInteger valorWei;

    @Column(name = "hash", length = 255, unique = true)
    private String txHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusTransacao status;

    @Column(name = "criada_em", nullable = false, updatable = false)
    private Instant dataCriacao;

    @PrePersist
    void prePersist() {
        this.dataCriacao = Instant.now();
        if (this.idCripto == null) {
            this.idCripto = 1L;
        }
        if (this.valorWei == null && this.valor != null) {
            this.valorWei = this.valor.multiply(BigDecimal.TEN.pow(18)).toBigInteger();
        }
        if (this.tipo == null) {
            this.tipo = TipoTransacao.transferencia;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Carteira getCarteiraOrigem() { return carteiraOrigem; }
    public void setCarteiraOrigem(Carteira carteiraOrigem) { this.carteiraOrigem = carteiraOrigem; }

    public Long getIdCripto() { return idCripto; }
    public void setIdCripto(Long idCripto) { this.idCripto = idCripto; }

    public String getEnderecoDestino() { return enderecoDestino; }
    public void setEnderecoDestino(String enderecoDestino) { this.enderecoDestino = enderecoDestino; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public BigInteger getValorWei() { return valorWei; }
    public void setValorWei(BigInteger valorWei) { this.valorWei = valorWei; }

    public String getTxHash() { return txHash; }
    public void setTxHash(String txHash) { this.txHash = txHash; }

    public StatusTransacao getStatus() { return status; }
    public void setStatus(StatusTransacao status) { this.status = status; }

    public Instant getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(Instant dataCriacao) { this.dataCriacao = dataCriacao; }
}