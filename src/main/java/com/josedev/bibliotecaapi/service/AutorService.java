package com.josedev.bibliotecaapi.service;

import com.josedev.bibliotecaapi.exception.ConflictException;
import com.josedev.bibliotecaapi.exception.NotFoundException;
import com.josedev.bibliotecaapi.model.AutorEntity;
import com.josedev.bibliotecaapi.repository.AutorRepository;
import com.josedev.bibliotecaapi.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService {

	private final AutorRepository autorRepository;
	private final LivroRepository livroRepository;

	// Cadastrar Autor
	public AutorEntity cadastrar(AutorEntity autor) {
		return autorRepository.save(autor);
	}

	// Buscar Todos os Autores
	public List<AutorEntity> listarTodos() {
		return autorRepository.findAll();
	}


	// Buscar Autor por ID
	public AutorEntity buscarPorId(Long id) {
		return autorRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("ERRO: Autor de Id: " + id + " não encontrado"));
	}

	// Atualizar Autor
	public AutorEntity atualizar(Long id, AutorEntity autor) {
		AutorEntity novoAutor = buscarPorId(id);

		novoAutor.setNome(autor.getNome());
		novoAutor.setDataNascimento(autor.getDataNascimento());
		novoAutor.setNacionalidade(autor.getNacionalidade());

		return autorRepository.save(novoAutor);

	}

	// Deletar Autor
	public void deletar(Long id) {

		if (!autorRepository.existsById(id)) {
			throw new NotFoundException("ERRO: Autor de Id: " + id + " não encontrado");
		}

		if (livroRepository.existsByAutor_Id(id)) {
			throw new ConflictException("ERRO: Não é possível deletar o autor de Id: " + id + " pois existem livros cadastrados para este autor");
		}

		autorRepository.deleteById(id);
	}

}
