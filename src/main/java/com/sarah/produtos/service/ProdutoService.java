package com.sarah.produtos.service;

import com.sarah.produtos.dto.*;
import com.sarah.produtos.entity.Produto;
import com.sarah.produtos.exception.ProdutoNotFoundException;
import com.sarah.produtos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public ProdutoResponseDTO criar(ProdutoRequestDTO dto) {
        Produto produto = new Produto();
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());
        produto.setQuantidade(dto.getQuantidade());
        return ProdutoResponseDTO.fromEntity(repository.save(produto));
    }

    public List<ProdutoResponseDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(ProdutoResponseDTO::fromEntity)
                .toList();
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));
        return ProdutoResponseDTO.fromEntity(produto);
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());
        produto.setQuantidade(dto.getQuantidade());
        return ProdutoResponseDTO.fromEntity(repository.save(produto));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ProdutoNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public List<ProdutoResponseDTO> filtrar(String nome, Double precoMin, Double precoMax) {
        List<Produto> resultado;
        boolean temNome = nome != null && !nome.isBlank();
        boolean temPreco = precoMin != null && precoMax != null;

        if (temNome && temPreco) {
            resultado = repository.findByNomeContainingIgnoreCaseAndPrecoBetween(nome, precoMin, precoMax);
        } else if (temNome) {
            resultado = repository.findByNomeContainingIgnoreCase(nome);
        } else if (temPreco) {
            resultado = repository.findByPrecoBetween(precoMin, precoMax);
        } else {
            resultado = repository.findAll();
        }
        return resultado.stream().map(ProdutoResponseDTO::fromEntity).toList();
    }
}
