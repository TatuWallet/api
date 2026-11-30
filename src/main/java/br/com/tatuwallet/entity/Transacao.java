package br.com.tatuwallet.entity;

import br.com.tatuwallet.Enum.StatusTransacao;
import jakarta.persistence.*;

import java.math.BigDecimal;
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

    @Column(name = "endereco_destino", nullable = false, length = 128, updatable = false)
    private String enderecoDestino;

    @Column(name = "valor", nullable = false, precision = 30, scale = 18, updatable = false)
    private BigDecimal valor;

    @Column(name = "tx_hash", length = 128, unique = true)
    private String txHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusTransacao status;

    @Column(name = "data_criacao", nullable = false, updatable = false)
    private Instant dataCriacao;

    @PrePersist
    void prePersist() {
        this.dataCriacao = Instant.now();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Carteira getCarteiraOrigem() { return carteiraOrigem; }
    public void setCarteiraOrigem(Carteira carteiraOrigem) { this.carteiraOrigem = carteiraOrigem; }

    public String getEnderecoDestino() { return enderecoDestino; }
    public void setEnderecoDestino(String enderecoDestino) { this.enderecoDestino = enderecoDestino; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public String getTxHash() { return txHash; }
    public void setTxHash(String txHash) { this.txHash = txHash; }

    public StatusTransacao getStatus() { return status; }
    public void setStatus(StatusTransacao status) { this.status = status; }

    public Instant getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(Instant dataCriacao) { this.dataCriacao = dataCriacao; }
}