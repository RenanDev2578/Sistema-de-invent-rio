package com.inventario.sistema.service;

import com.inventario.sistema.model.Categoria;
import com.inventario.sistema.model.Produto;
import com.inventario.sistema.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> buscarPorId(String id) {
        return produtoRepository.findById(id);
    }

    public List<Produto> buscarPorCategoria(Categoria categoria) {
        return produtoRepository.findByCategoria(categoria);
    }

    public List<Produto> buscarPorDescricao(String descricao) {
        return produtoRepository.findByDescricaoContainingIgnoreCase(descricao);
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public void deletar(String id) {
        produtoRepository.deleteById(id);
    }

    public boolean existePorId(String id) {
        return produtoRepository.existsById(id);
    }
}
