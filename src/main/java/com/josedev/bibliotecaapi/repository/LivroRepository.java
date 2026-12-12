package com.josedev.bibliotecaapi.repository;

import com.josedev.bibliotecaapi.model.LivroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroEntity, Long> {

	boolean existsByIsbn(String isbn);

	boolean existsByAutor_Id(Long autorId);
}
