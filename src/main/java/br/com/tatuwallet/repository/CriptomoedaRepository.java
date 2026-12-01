package br.com.tatuwallet.repository;

import br.com.tatuwallet.entity.Criptomoeda;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CriptomoedaRepository extends JpaRepository<Criptomoeda, Long> {

    Optional<Criptomoeda> findFirstByEnderecoContratoIsNullAndAtivaTrue();
}
