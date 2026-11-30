package br.com.tatuwallet.repository;

import br.com.tatuwallet.entity.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
}