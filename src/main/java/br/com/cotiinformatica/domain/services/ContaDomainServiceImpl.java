package br.com.cotiinformatica.domain.services;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cotiinformatica.domain.dtos.ContaRequest;
import br.com.cotiinformatica.domain.dtos.ContaResponse;
import br.com.cotiinformatica.domain.entities.Conta;
import br.com.cotiinformatica.domain.enums.TipoConta;
import br.com.cotiinformatica.domain.exceptions.ContaNaoEncontradaException;
import br.com.cotiinformatica.domain.interfaces.ContaDomainService;
import br.com.cotiinformatica.repositories.ContaRepository;

@Service
public class ContaDomainServiceImpl implements ContaDomainService {
	
	@Autowired ContaRepository contaRepository;

	@Override
	public ContaResponse criar(ContaRequest request, UUID usuarioId) {
		
		var conta = new Conta();
		
		conta.setId(UUID.randomUUID());
		conta.setNome(request.nome());
		conta.setData(LocalDate.parse(request.data()));
		conta.setValor(request.valor());
		conta.setTipo(TipoConta.valueOf(request.tipo()));
		conta.setUsuarioId(usuarioId);
		
		contaRepository.save(conta);
		
		return copyToResponse(conta);
	}

	@Override
	public ContaResponse alterar(UUID id, ContaRequest request, UUID usuarioId) {

		var conta = contaRepository.findByIdAndUsuarioId(id, usuarioId)
				.orElseThrow(() -> new ContaNaoEncontradaException());
		
		conta.setNome(request.nome());
		conta.setData(LocalDate.parse(request.data()));
		conta.setValor(request.valor());
		conta.setTipo(TipoConta.valueOf(request.tipo()));
		
		contaRepository.save(conta);
		
		return copyToResponse(conta);
	}

	@Override
	public ContaResponse excluir(UUID id, UUID usuarioId) {

		var conta = contaRepository.findByIdAndUsuarioId(id, usuarioId)
				.orElseThrow(() -> new ContaNaoEncontradaException());
		
		contaRepository.delete(conta);
		
		return copyToResponse(conta);
	}

	@Override
	public List<ContaResponse> consultar(LocalDate dataMin, LocalDate dataMax, UUID usuarioId) {
		
		var contas = contaRepository.findByUsuarioIdAndDataBetweenOrderByDataDesc(usuarioId, dataMin, dataMax);
				
		return contas
				.stream()
				.map((conta) -> copyToResponse(conta))
				.collect(Collectors.toList());
	}

	@Override
	public ContaResponse obterPorId(UUID id, UUID usuarioId) {

		var conta = contaRepository.findByIdAndUsuarioId(id, usuarioId)
				.orElseThrow(() -> new ContaNaoEncontradaException());
		
		return copyToResponse(conta);
	}
	
	/*
	 * Método auxiliar desta classe que deverá copiar os atributos
	 * de um objeto 'Conta' para um objeto 'ContaResponse'
	 */
	private ContaResponse copyToResponse(Conta conta) {
		
		var response = new ContaResponse(
				conta.getId(),
				conta.getNome(),
				conta.getData().toString(),
				conta.getValor(),
				conta.getTipo().toString()
				);
		
		return response;
	}
}
