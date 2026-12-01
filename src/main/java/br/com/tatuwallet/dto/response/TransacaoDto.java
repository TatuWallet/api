package br.com.tatuwallet.dto.response;

import br.com.tatuwallet.Enum.StatusTransacao;

import java.math.BigDecimal;
import java.time.Instant;

public record TransacaoDto(
        Long id,
        String enderecoOrigem,
        String enderecoDestino,
        BigDecimal valor,
        String txHash,
        StatusTransacao status,
        Instant dataCriacao
) {}