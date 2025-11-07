package com.inventario.sistema.controller;

import com.inventario.sistema.model.Produto;
import com.inventario.sistema.service.CategoriaService;
import com.inventario.sistema.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listarProdutos
            (@RequestParam(required = false) Integer categoriaId,


             @RequestParam(required = false) String busca, Model model)

    {
        
        if (categoriaId != null) {
            categoriaService.buscarPorId(categoriaId).ifPresent(categoria -> 
                model.addAttribute("produtos", produtoService.buscarPorCategoria(categoria))
            );
        } else if (busca != null && !busca.isEmpty()) {
            model.addAttribute("produtos", produtoService.buscarPorDescricao(busca));
        } else {
            model.addAttribute("produtos", produtoService.listarTodos());
        }
        
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "produto/listar";
    }


    @GetMapping("/novo")
    public String mostrarFormularioNovo(Model model) {
        model.addAttribute("produto", new Produto());
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "produto/formulario";
    }

    @PostMapping("/salvar")
    public String salvarProduto(@Valid @ModelAttribute("produto") Produto produto,
                               BindingResult result,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("categorias", categoriaService.listarTodas());
            return "produto/formulario";
        }

        produtoService.salvar(produto);
        redirectAttributes.addFlashAttribute("sucesso", "Produto salvo com sucesso!");
        return "redirect:/produtos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable String id, Model model) {
        Produto produto = produtoService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto inválido: " + id));
        model.addAttribute("produto", produto);
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "produto/formulario";
    }

    @GetMapping("/deletar/{id}")
    public String deletarProduto(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            produtoService.deletar(id);
            redirectAttributes.addFlashAttribute("sucesso", "Produto deletado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao deletar produto!");
        }
        return "redirect:/produtos";
    }

    @GetMapping("/detalhes/{id}")
    public String mostrarDetalhes(@PathVariable String id, Model model) {
        Produto produto = produtoService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto inválido: " + id));
        model.addAttribute("produto", produto);
        return "produto/detalhes";
    }
}
