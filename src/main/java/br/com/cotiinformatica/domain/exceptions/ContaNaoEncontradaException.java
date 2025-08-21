package br.com.cotiinformatica.domain.exceptions;

/*
 * Classe de exceção para retornar erro quando uma conta não for encontrada.
 */
public class ContaNaoEncontradaException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	@Override
	public String getMessage() {	
		return "Conta não encontrada. Verifique o ID informado.";
	}
}
