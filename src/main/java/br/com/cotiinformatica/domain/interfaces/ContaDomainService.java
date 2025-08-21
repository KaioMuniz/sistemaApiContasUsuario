package br.com.cotiinformatica.domain.interfaces;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import br.com.cotiinformatica.domain.dtos.ContaRequest;
import br.com.cotiinformatica.domain.dtos.ContaResponse;

public interface ContaDomainService {

	ContaResponse criar(ContaRequest request, UUID usuarioId);
	
	ContaResponse alterar(UUID id, ContaRequest request, UUID usuarioId);
	
	ContaResponse excluir(UUID id, UUID usuarioId);
	
	List<ContaResponse> consultar(LocalDate dataMin, LocalDate dataMax, UUID usuarioId);
	
	ContaResponse obterPorId(UUID id, UUID usuarioId);
}
