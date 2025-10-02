package com.example.provaFullStack.service;

import com.example.provaFullStack.entidades.Produto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final List<Produto> produtos = new ArrayList<>();
    private Long nextId = 1L; // Simulador de sequência de banco de dados

    // Lógica de Criação
    public Produto criar(Produto produto) {
        produto.setId(nextId++);
        produtos.add(produto);
        return produto;
    }

    // Lógica de Busca por ID
    public Optional<Produto> buscarPorId(Long id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    // Lógica de Listagem
    public List<Produto> listarTodos() {
        return produtos;
    }

    public Optional<Produto> atualizar(Long id, Produto produtoAtualizado) {

        Optional<Produto> produtoExistenteOpt = buscarPorId(id);

        if (produtoExistenteOpt.isPresent()) {
            Produto produtoExistente = produtoExistenteOpt.get();

            // 1. Manter o ID
            produtoAtualizado.setId(id);

            // 2. Substituir a instância antiga pela nova na lista
            // (Isso simula o que um Repository faria ao salvar no banco)
            int index = produtos.indexOf(produtoExistente);
            produtos.set(index, produtoAtualizado);

            return Optional.of(produtoAtualizado);
        }

        return Optional.empty(); // Retorna vazio se o produto não for encontrado
    }

    public boolean deletar(Long id) {
        produtos.removeIf(p -> p.getId().equals(id));
        return produtos.isEmpty();
    }
}