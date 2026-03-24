package com.eb.gerenciamentoprodutos.repository;

import com.eb.gerenciamentoprodutos.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
