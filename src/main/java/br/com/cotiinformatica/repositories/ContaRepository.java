package br.com.cotiinformatica.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import br.com.cotiinformatica.domain.entities.Conta;

@Repository
public interface ContaRepository extends MongoRepository<Conta, UUID> {

	/*
	 * Consulta para obter 1 conta do banco de dados (ou nenhuma)
	 * filtrando pelo Id da conta e pelo Id do usuário
	 */
	Optional<Conta> findByIdAndUsuarioId(UUID id, UUID usuarioId);
	
	/*
	 * Consulta para obter muitas contas filtrando pelo Id do usuário
	 * e por um período de datas e ordenando por data em ordem decrescente
	 */
	List<Conta> findByUsuarioIdAndDataBetweenOrderByDataDesc(UUID usuarioId, LocalDate dataMin, LocalDate dataMax);
}
