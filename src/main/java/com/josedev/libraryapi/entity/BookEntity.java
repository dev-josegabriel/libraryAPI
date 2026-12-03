package com.josedev.libraryapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "tb_book")
@AllArgsConstructor
@NoArgsConstructor
@Data // All Getters and Setters
public class BookEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Title is required")
	@Column(nullable = false)
	private String title;

	@NotBlank(message = "ISBN is required")
	@Column(unique = true, nullable = false)
	private String isbn;

	@Column(name = "publication_year")
	private Integer publicationYear;

	@Column(name = "total_copies")
	private Integer totalCopies;

	@Column(name = "available_copies")
	private Integer availableCopies;

	// private AuthorEntity author;

	// private CategoryEntity category;

}
