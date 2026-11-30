package br.com.tatuwallet.service;

import br.com.tatuwallet.Enum.StatusTransacao;
import br.com.tatuwallet.dto.request.TransacaoRequest;
import br.com.tatuwallet.dto.response.TransacaoDto;
import br.com.tatuwallet.entity.Carteira;
import br.com.tatuwallet.entity.Transacao;
import br.com.tatuwallet.repository.CarteiraRepository;
import br.com.tatuwallet.repository.TransacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.web3j.crypto.Credentials;
import org.web3j.crypto.WalletUtils;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tx.Transfer;
import org.web3j.utils.Convert;

@Service
public class TransacaoService {

    private final Web3j web3j;
    private final CarteiraRepository carteiraRepository;
    private final TransacaoRepository transacaoRepository;

    public TransacaoService(Web3j web3j,
                            CarteiraRepository carteiraRepository,
                            TransacaoRepository transacaoRepository) {
        this.web3j = web3j;
        this.carteiraRepository = carteiraRepository;
        this.transacaoRepository = transacaoRepository;
    }

    @Transactional
    public TransacaoDto transferirEth(TransacaoRequest dto) {
        Carteira carteiraOrigem = carteiraRepository.findById(dto.carteiraOrigemId())
                .orElseThrow(() -> new IllegalArgumentException("Carteira de origem não encontrada"));

        if (!WalletUtils.isValidAddress(dto.enderecoDestino())) {
            throw new IllegalArgumentException("Endereço de destino inválido");
        }

        // Valida se a privateKey realmente pertence à carteira de origem
        Credentials credentials = Credentials.create(dto.privateKey());
        if (!credentials.getAddress().equalsIgnoreCase(carteiraOrigem.getEndereco())) {
            throw new IllegalArgumentException("Chave privada não corresponde ao endereço da carteira de origem");
        }

        Transacao transacao = new Transacao();
        transacao.setCarteiraOrigem(carteiraOrigem);
        transacao.setEnderecoDestino(dto.enderecoDestino());
        transacao.setValor(dto.valor());

        try {
            TransactionReceipt receipt = Transfer.sendFunds(
                    web3j,
                    credentials,
                    dto.enderecoDestino(),
                    dto.valor(),
                    Convert.Unit.ETHER
            ).send();

            transacao.setTxHash(receipt.getTransactionHash());
            transacao.setStatus(receipt.isStatusOK() ? StatusTransacao.CONFIRMADA : StatusTransacao.FALHOU);
        } catch (Exception e) {
            transacao.setStatus(StatusTransacao.FALHOU);
            transacaoRepository.save(transacao);
            throw new RuntimeException("Erro ao enviar transação na blockchain: " + e.getMessage(), e);
        }

        Transacao salva = transacaoRepository.save(transacao);

        return new TransacaoDto(
                salva.getId(),
                carteiraOrigem.getEndereco(),
                salva.getEnderecoDestino(),
                salva.getValor(),
                salva.getTxHash(),
                salva.getStatus(),
                salva.getDataCriacao()
        );
    }
}
