package br.com.tatuwallet.dto.response;

import java.time.Instant;

public record SaldoDto(
        Long idCarteira,
        String endereco,
        String rede,
        String simbolo,
        int decimais,
        String quantidadeWei,   // texto: um número JSON de 19 dígitos perde precisão em JavaScript
        String quantidade,      // valor legível, ex.: "100"
        Instant consultadoEm
) {}
