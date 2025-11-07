package com.inventario.sistema.controller;

import com.inventario.sistema.config.CustomUserDetails;
import com.inventario.sistema.model.Movimentacao;
import com.inventario.sistema.service.MovimentacaoService;
import com.inventario.sistema.service.ProdutoService;
import com.inventario.sistema.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    @Autowired
    private MovimentacaoService movimentacaoService;

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String listarMovimentacoes(Model model) {
        model.addAttribute("movimentacoes", movimentacaoService.listarTodas());
        return "movimentacao/listar";
    }

    @GetMapping("/nova")
    public String mostrarFormularioNova(Model model) {
        model.addAttribute("movimentacao", new Movimentacao());
        model.addAttribute("produtos", produtoService.listarTodos());
        return "movimentacao/formulario";
    }

    @PostMapping("/salvar")
    public String salvarMovimentacao(@Valid @ModelAttribute("movimentacao") Movimentacao movimentacao,
                                    BindingResult result,
                                    @AuthenticationPrincipal CustomUserDetails userDetails,
                                    RedirectAttributes redirectAttributes,
                                    Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("produtos", produtoService.listarTodos());
            return "movimentacao/formulario";
        }

        // Define o usuário logado como responsável pela movimentação
        usuarioService.buscarPorId(userDetails.getIdUsuario()).ifPresent(movimentacao::setUsuario);
        
        movimentacaoService.salvar(movimentacao);
        redirectAttributes.addFlashAttribute("sucesso", "Movimentação registrada com sucesso!");
        return "redirect:/movimentacoes";
    }

    @GetMapping("/produto/{idProduto}")
    public String listarPorProduto(@PathVariable String idProduto, Model model) {
        produtoService.buscarPorId(idProduto).ifPresent(produto -> {
            model.addAttribute("produto", produto);
            model.addAttribute("movimentacoes", movimentacaoService.listarPorProduto(produto));
        });
        return "movimentacao/por-produto";
    }

    @GetMapping("/deletar/{id}")
    public String deletarMovimentacao(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            movimentacaoService.deletar(id);
            redirectAttributes.addFlashAttribute("sucesso", "Movimentação deletada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao deletar movimentação!");
        }
        return "redirect:/movimentacoes";
    }
}
