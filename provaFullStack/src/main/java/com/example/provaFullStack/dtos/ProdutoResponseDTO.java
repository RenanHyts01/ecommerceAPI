package com.example.provaFullStack.dtos;

import lombok.Data;

@Data
public class ProdutoResponseDTO {
    private Long id;
    private String nome;
    private String descricao;
    private Double valorUnitario;
    private Integer quantidade;
}