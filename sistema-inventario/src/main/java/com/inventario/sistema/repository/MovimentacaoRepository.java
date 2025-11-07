package com.inventario.sistema.repository;

import com.inventario.sistema.model.Movimentacao;
import com.inventario.sistema.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Integer> {
    
    List<Movimentacao> findByProdutoOrderByDataMovimentacaoDesc(Produto produto);
    
    List<Movimentacao> findAllByOrderByDataMovimentacaoDesc();
}
