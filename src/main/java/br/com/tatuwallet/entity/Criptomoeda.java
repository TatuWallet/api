package br.com.tatuwallet.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "criptomoeda")
@Getter @Setter
@NoArgsConstructor
public class Criptomoeda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;                 // "Ethereum"

    @Column(name = "simbolo", nullable = false, length = 10)
    private String simbolo;              // "ETH"

    @Column(name = "decimais", nullable = false)
    private Short decimais;              // 18 para ETH, 6 para USDC

    @Column(name = "endereco_contrato", length = 42)
    private String enderecoContrato;     // null = moeda nativa da rede (ETH)

    @Column(name = "ativa", nullable = false)
    private Boolean ativa;
}
