package com.josedev.libraryapi.repository;

import com.josedev.libraryapi.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

	public boolean existsBookEntityByIsbn(String isbn);

}
