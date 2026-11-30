package br.com.tatuwallet.mapper;

import org.springframework.stereotype.Component;
import br.com.tatuwallet.dto.response.SaldoDto;
import br.com.tatuwallet.entity.Carteira;
import br.com.tatuwallet.entity.Criptomoeda;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;

@Component
public class SaldoMapper {

    public SaldoDto toDto(Carteira carteira, Criptomoeda moeda, BigInteger wei, Instant consultadoEm) {
        int decimais = moeda.getDecimais();

        // divide por 10^decimais sem perder precisão (nunca usar double)
        BigDecimal quantidade = new BigDecimal(wei).movePointLeft(decimais).stripTrailingZeros();

        return new SaldoDto(
                carteira.getId(),
                carteira.getEndereco(),
                carteira.getRede(),
                moeda.getSimbolo(),
                decimais,
                wei.toString(),
                quantidade.toPlainString(),
                consultadoEm);
    }
}