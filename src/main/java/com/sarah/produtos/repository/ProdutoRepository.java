package com.sarah.produtos.repository;

import com.sarah.produtos.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByNomeContainingIgnoreCase(String nome);

    List<Produto> findByPrecoBetween(Double precoMin, Double precoMax);

    List<Produto> findByNomeContainingIgnoreCaseAndPrecoBetween(
            String nome, Double precoMin, Double precoMax
    );
}