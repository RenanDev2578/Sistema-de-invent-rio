package com.inventario.sistema.service;

import com.inventario.sistema.model.Movimentacao;
import com.inventario.sistema.model.Produto;
import com.inventario.sistema.repository.MovimentacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MovimentacaoService {

    @Autowired
    private MovimentacaoRepository movimentacaoRepository;

    public List<Movimentacao> listarTodas() {
        return movimentacaoRepository.findAllByOrderByDataMovimentacaoDesc();
    }

    public Optional<Movimentacao> buscarPorId(Integer id) {
        return movimentacaoRepository.findById(id);
    }

    public List<Movimentacao> listarPorProduto(Produto produto) {
        return movimentacaoRepository.findByProdutoOrderByDataMovimentacaoDesc(produto);
    }

    public Movimentacao salvar(Movimentacao movimentacao) {
        return movimentacaoRepository.save(movimentacao);
    }

    public void deletar(Integer id) {
        movimentacaoRepository.deleteById(id);
    }
}
