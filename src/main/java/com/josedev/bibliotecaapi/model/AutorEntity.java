package com.josedev.bibliotecaapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_autor")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AutorEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String nome;

	@Column(name = "data_nascimento")
	private LocalDate dataNascimento;

	private String nacionalidade;

	@OneToMany(mappedBy = "autor")
	@JsonIgnoreProperties("autor")
	@Setter(AccessLevel.NONE)
	private List<LivroEntity> livros = new ArrayList<>();

}
