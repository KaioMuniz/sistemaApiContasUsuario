package br.com.cotiinformatica.domain.dtos;

/*
 * Record (registro) para capturar os dados de uma requisição
 * que queira cadastrar ou atualizar uma conta
 */
public record ContaRequest(
		String nome, //nome da conta
		String data, //data da conta
		Double valor, //valor da conta
		String tipo //tipo da conta
		) {
}
