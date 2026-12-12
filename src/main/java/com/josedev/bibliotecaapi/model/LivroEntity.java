package com.josedev.bibliotecaapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_livros")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LivroEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 100)
	private String titulo;

	@Column(unique = true, nullable = false, length = 13)
	private String isbn;

	private Integer anoPublicacao;

	private Integer quantidadeTotal;

	private Integer quantidadeDisponivel;

	@ManyToOne
	@JoinColumn(name = "autor_id")
	private AutorEntity autor;

}
