package com.example.provaFullStack.mappers;

import com.example.provaFullStack.entidades.Produto;
import com.example.provaFullStack.dtos.ProdutoRequestDTO;
import com.example.provaFullStack.dtos.ProdutoResponseDTO;

public class ProdutoMapper {

    // Converte DTO de Entrada (Request) para a Entidade (Domain)
    public static Produto toEntity(ProdutoRequestDTO dto) {
        Produto produto = new Produto();
        // Não precisamos do ID, pois ele será gerado no Service
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setValorUnitario(dto.getValorUnitario());
        produto.setQuantidade(dto.getQuantidade());
        return produto;
    }

    // Converte Entidade (Domain) para o DTO de Saída (Response)
    public static ProdutoResponseDTO toResponseDTO(Produto produto) {
        ProdutoResponseDTO dto = new ProdutoResponseDTO();
        dto.setId(produto.getId());
        dto.setNome(produto.getNome());
        dto.setDescricao(produto.getDescricao());
        dto.setValorUnitario(produto.getValorUnitario());
        dto.setQuantidade(produto.getQuantidade());
        return dto;
    }
}