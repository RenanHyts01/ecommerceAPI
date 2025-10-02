package com.example.provaFullStack.entidades;

import lombok.Data; // Inclui Getters, Setters, etc.
import lombok.NoArgsConstructor;

@Data // Gera Getters e Setters, toString, hashCode, equals
@NoArgsConstructor // Construtor sem argumentos
public class Produto {
    private Long id;
    private String nome;
    private String descricao;
    private Double valorUnitario;
    private Integer quantidade;
    // Note que o Produto no UML também tem 'dataCriacao' e 'dataAtualizacao',
    // mas vamos focar nos campos principais para este exercício.
}