package br.com.cotiinformatica.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cotiinformatica.components.JwtTokenComponent;
import br.com.cotiinformatica.domain.dtos.ContaRequest;
import br.com.cotiinformatica.domain.dtos.ContaResponse;
import br.com.cotiinformatica.domain.interfaces.ContaDomainService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1/contas")
public class ContasController {

	@Autowired ContaDomainService contaDomainService;
	@Autowired JwtTokenComponent jwtTokenComponent;
	
	@PostMapping
	public ResponseEntity<ContaResponse> post(@RequestBody ContaRequest request, HttpServletRequest http) {
		
		var response = contaDomainService.criar(request, obterIdUsuario(http));
		return ResponseEntity.ok(response);
	}

	@PutMapping("{id}")
	public ResponseEntity<ContaResponse> put(@PathVariable UUID id, @RequestBody ContaRequest request, HttpServletRequest http) {

		var response = contaDomainService.alterar(id, request, obterIdUsuario(http));
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("{id}")
	public ResponseEntity<ContaResponse> delete(@PathVariable UUID id, HttpServletRequest http) {
		
		var response = contaDomainService.excluir(id, obterIdUsuario(http));
		return ResponseEntity.ok(response);
	}

	@GetMapping("{dataMin}/{dataMax}")
	public ResponseEntity<List<ContaResponse>> getAll(@PathVariable String dataMin, @PathVariable String dataMax, HttpServletRequest http) {
		
		var response = contaDomainService.consultar(LocalDate.parse(dataMin), LocalDate.parse(dataMax), obterIdUsuario(http));
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<ContaResponse> getById(@PathVariable UUID id, HttpServletRequest http) {
		
		var response = contaDomainService.obterPorId(id, obterIdUsuario(http));
		return ResponseEntity.ok(response);
	}
	
	/*
	 * Método auxiliar para capturar o TOKEN JWT enviado na requisição
	 */
	private UUID obterIdUsuario(HttpServletRequest http) {
		//capturando o TOKEN JWT enviado na requisição
		var token = http.getHeader("Authorization").replace("Bearer", "");
		//extraindo o ID do usuário contido no TOKEN JWT
		return jwtTokenComponent.getIdFromToken(token);
	}
}








