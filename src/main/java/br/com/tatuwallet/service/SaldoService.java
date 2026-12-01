package br.com.tatuwallet.service;

import br.com.tatuwallet.blockchain.BlockchainPort;
import br.com.tatuwallet.dto.response.SaldoDto;
import br.com.tatuwallet.entity.Carteira;
import br.com.tatuwallet.entity.Criptomoeda;
import br.com.tatuwallet.exception.CarteiraNaoEncontradaException;
import br.com.tatuwallet.mapper.SaldoMapper;
import br.com.tatuwallet.repository.CarteiraRepository;
import br.com.tatuwallet.repository.CriptomoedaRepository;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.time.Instant;

@Service
public class SaldoService {

    private final CarteiraRepository carteiraRepository;
    private final CriptomoedaRepository criptomoedaRepository;
    private final BlockchainPort blockchain;
    private final SaldoMapper mapper;

    public SaldoService(CarteiraRepository carteiraRepository,
                        CriptomoedaRepository criptomoedaRepository,
                        BlockchainPort blockchain,
                        SaldoMapper mapper) {
        this.carteiraRepository = carteiraRepository;
        this.criptomoedaRepository = criptomoedaRepository;
        this.blockchain = blockchain;
        this.mapper = mapper;
    }

    // Sem @Transactional de propósito: a chamada ao Anvil é rede e pode demorar,
    // e não se segura uma conexão do pool esperando a blockchain.
    public SaldoDto consultarSaldo(Long idCarteira) {
        Carteira carteira = carteiraRepository.findById(idCarteira)
                .orElseThrow(() -> new CarteiraNaoEncontradaException(idCarteira));

        Criptomoeda moeda = criptomoedaRepository.findFirstByEnderecoContratoIsNullAndAtivaTrue()
                .orElseThrow(() -> new IllegalStateException("Moeda nativa não cadastrada em criptomoeda"));

        BigInteger wei = blockchain.consultarSaldoWei(carteira.getEndereco());

        return mapper.toDto(carteira, moeda, wei, Instant.now());
    }
}