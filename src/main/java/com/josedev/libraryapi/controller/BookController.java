package com.josedev.libraryapi.controller;

import com.josedev.libraryapi.entity.BookEntity;
import com.josedev.libraryapi.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/book")
@RequiredArgsConstructor
@Tag(name = "BookController", description = "Endpoints for managing books")
public class BookController {

	private final BookService bookService;

	// POST - Book
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(description = "Create a new book")
	public ResponseEntity<BookEntity> save(@RequestBody BookEntity bookEntity) {
		return ResponseEntity.status(HttpStatus.CREATED).body(bookService.saveBook(bookEntity));
	}

	// GET - Book
	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	@Operation(description = "Find all books")
	public ResponseEntity<List<BookEntity>> findAll() {
		return ResponseEntity.ok(bookService.findAllBooks());
	}

	// GET - Book by ID
	@GetMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	@Operation(description = "Find a book by its ID")
	public ResponseEntity<BookEntity> findById(@PathVariable Long id) {
		return ResponseEntity.ok(bookService.findBookById(id));
	}

}
