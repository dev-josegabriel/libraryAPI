package com.josedev.bibliotecaapi.controller;

import com.josedev.bibliotecaapi.model.LivroEntity;
import com.josedev.bibliotecaapi.service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {

	private final LivroService livroService;

	@PostMapping
	public ResponseEntity<LivroEntity> cadastrarLivro(@RequestBody LivroEntity livro) {
		return ResponseEntity.status(HttpStatus.CREATED).body(livroService.cadastrar(livro));
	}

	@GetMapping
	public ResponseEntity<List<LivroEntity>> listarLivros() {
		return ResponseEntity.ok(livroService.listarTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<LivroEntity> listarLivroPorId(@PathVariable Long id) {
		return ResponseEntity.ok(livroService.buscarPorId(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<LivroEntity> atualizarLivro(@PathVariable Long id, @RequestBody LivroEntity livro) {
		return ResponseEntity.ok(livroService.atualizar(id, livro));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarLivro(@PathVariable Long id) {
		livroService.deletar(id);
		return ResponseEntity.noContent().build();
	}

}
