package br.com.tatuwallet.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TransacaoRequest(
        @NotNull Long carteiraOrigemId,
        @NotBlank String enderecoDestino,
        @NotNull @DecimalMin(value = "0.000001") BigDecimal valor,
        @NotBlank String privateKey
) {}