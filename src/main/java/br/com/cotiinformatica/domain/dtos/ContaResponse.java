package br.com.cotiinformatica.domain.dtos;

import java.util.UUID;

/*
 * Record (registro) para retornar os dados de uma resposta de 
 * processamento de cadastro, edição, exclusão ou consulta de contas
 */
public record ContaResponse(
		UUID id, //id da conta
		String nome, //nome da conta
		String data, //data da conta
		Double valor, //valor da conta
		String tipo //tipo da conta
		) {
}
