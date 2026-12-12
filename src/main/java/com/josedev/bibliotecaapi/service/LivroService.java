package com.josedev.bibliotecaapi.service;

import com.josedev.bibliotecaapi.exception.ConflictException;
import com.josedev.bibliotecaapi.exception.NotFoundException;
import com.josedev.bibliotecaapi.model.LivroEntity;
import com.josedev.bibliotecaapi.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

	private final LivroRepository livroRepository;

	// Cadastrar Livro
	public LivroEntity cadastrar(LivroEntity livro) {

		if (livroRepository.existsByIsbn(livro.getIsbn())) {
			throw new ConflictException("ERRO: Livro com ISBN: " + livro.getIsbn() + " já cadastrado");
		}
		return livroRepository.save(livro);
	}

	// Buscar Todos os Livros
	public List<LivroEntity> listarTodos() {
		return livroRepository.findAll();
	}

	// Buscar Livro por ID
	public LivroEntity buscarPorId(Long id) {
		return livroRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("ERRO: Livro de Id: " + id + " não encontrado"));
	}

	// Atualizar Livro
	public LivroEntity atualizar(Long id, LivroEntity livro) {
		LivroEntity novoLivro = buscarPorId(id);

		novoLivro.setTitulo(livro.getTitulo());
		novoLivro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel());
		novoLivro.setQuantidadeTotal(livro.getQuantidadeTotal());

		return livroRepository.save(novoLivro);

	}

	// Deletar Livro
	public void deletar(Long id) {
		livroRepository.deleteById(id);
	}

}
