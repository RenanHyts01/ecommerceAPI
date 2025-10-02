package com.example.provaFullStack.controller;

import com.example.provaFullStack.entidades.Produto;
import com.example.provaFullStack.service.ProdutoService;
import com.example.provaFullStack.mappers.ProdutoMapper;
import com.example.provaFullStack.dtos.ProdutoRequestDTO;
import com.example.provaFullStack.dtos.ProdutoResponseDTO;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos") // Rota base: /produtos
public class ProdutoController {

    // Injeção de Dependência: o Spring injeta a instância de ProdutoService
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // ENDPOINT: POST /produtos (Criação)
    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> criarProduto(
            @RequestBody @Valid ProdutoRequestDTO produtoDTO) { // <-- @Valid para Validação

        // 1. DTO -> Entidade (Mapper)
        Produto produto = ProdutoMapper.toEntity(produtoDTO);

        // 2. Persistência (Service)
        Produto novoProduto = produtoService.criar(produto);

        // 3. Entidade -> DTO de Saída (Mapper)
        ProdutoResponseDTO responseDTO = ProdutoMapper.toResponseDTO(novoProduto);

        // Retorna 201 Created
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    // ENDPOINT: GET /produtos (Listar Todos)
    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> listarTodos() {
        // 1. Service retorna a lista de Entidades
        // 2. Stream mapeia cada Entidade para ResponseDTO
        List<ProdutoResponseDTO> dtos = produtoService.listarTodos().stream()
                .map(ProdutoMapper::toResponseDTO)
                .toList();

        // Retorna 200 OK
        return ResponseEntity.ok(dtos);
    }

    // ENDPOINT: GET /produtos/{id} (Buscar por ID)
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id)
                .map(ProdutoMapper::toResponseDTO) // Se encontrar, converte para DTO
                .map(ResponseEntity::ok)           // Retorna 200 OK com o corpo
                .orElse(ResponseEntity.notFound().build()); // Retorna 404 Not Found
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> atualizarProduto(
            @PathVariable Long id,
            @RequestBody @Valid ProdutoRequestDTO produtoDTO) { // Usamos o mesmo DTO de requisição

        // 1. DTO -> Entidade (Mapper)
        Produto produtoParaAtualizar = ProdutoMapper.toEntity(produtoDTO);

        // 2. Lógica de Negócio (Service)
        Optional<Produto> produtoAtualizadoOpt = produtoService.atualizar(id, produtoParaAtualizar);

        // 3. Verifica o Resultado
        return produtoAtualizadoOpt
                .map(ProdutoMapper::toResponseDTO)   // Se atualizado, converte para DTO
                .map(ResponseEntity::ok)              // Retorna 200 OK com o corpo
                .orElse(ResponseEntity.notFound().build()); // Se não encontrar o ID, retorna 404
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        boolean deletado = produtoService.deletar(id); // Chama o Service

        if (deletado) {
            // Padrão para DELETE bem-sucedido
            return ResponseEntity.noContent().build();
        }

        // 404 Not Found se o produto não existir
        return ResponseEntity.notFound().build();
    }
}