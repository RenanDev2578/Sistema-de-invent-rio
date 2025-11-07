package com.inventario.sistema.repository;

import com.inventario.sistema.model.Categoria;
import com.inventario.sistema.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, String> {
    
    List<Produto> findByCategoria(Categoria categoria);
    
    List<Produto> findByDescricaoContainingIgnoreCase(String descricao);
}
