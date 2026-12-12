package com.josedev.bibliotecaapi.controller;

import com.josedev.bibliotecaapi.model.AutorEntity;
import com.josedev.bibliotecaapi.service.AutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorController {

	private final AutorService autorService;

	@PostMapping
	public ResponseEntity<AutorEntity> cadastrarAutor(@RequestBody AutorEntity autor) {
		return ResponseEntity.status(HttpStatus.CREATED).body(autorService.cadastrar(autor));
	}

	@GetMapping
	public ResponseEntity<List<AutorEntity>> listarAutores() {
		return ResponseEntity.ok(autorService.listarTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<AutorEntity> listarAutorPorId(@PathVariable Long id) {
		return ResponseEntity.ok(autorService.buscarPorId(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<AutorEntity> atualizarAutor(@PathVariable Long id, @RequestBody AutorEntity autor) {
		return ResponseEntity.ok(autorService.atualizar(id, autor));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarAutor(@PathVariable Long id) {
		autorService.deletar(id);
		return ResponseEntity.noContent().build();
	}

}
