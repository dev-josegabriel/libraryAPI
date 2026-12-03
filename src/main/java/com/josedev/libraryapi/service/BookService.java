package com.josedev.libraryapi.service;

import com.josedev.libraryapi.entity.BookEntity;
import com.josedev.libraryapi.exception.BadRequestException;
import com.josedev.libraryapi.exception.ConflictException;
import com.josedev.libraryapi.exception.NotFoundException;
import com.josedev.libraryapi.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

	private final BookRepository bookRepository;

	// POST - Book
	public BookEntity saveBook(BookEntity bookEntity) {

		if (bookRepository.existsBookEntityByIsbn(bookEntity.getIsbn())) {
			throw new ConflictException("Book with ISBN " + bookEntity.getIsbn() + " already exists");
		}

		if (bookEntity.getTitle() == null || bookEntity.getTitle().isBlank()) {
			throw new BadRequestException("Book title cannot be null or empty");
		}

		if (bookEntity.getIsbn() == null || bookEntity.getIsbn().isBlank()) {
			throw new BadRequestException("Book ISBN cannot be null or empty");
		}

		return bookRepository.save(bookEntity);
	}

	// GET - Book
	public List<BookEntity> findAllBooks() {
		return bookRepository.findAll();
	}

	// GET - Book by ID
	public BookEntity findBookById(Long id) throws NotFoundException {
		return bookRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Book not found by Id: " + id));
	}

}
