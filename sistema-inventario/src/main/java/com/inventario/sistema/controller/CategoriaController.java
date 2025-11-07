package com.inventario.sistema.controller;

import com.inventario.sistema.model.Categoria;
import com.inventario.sistema.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "categoria/listar";
    }

    @GetMapping("/nova")
    public String mostrarFormularioNova(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoria/formulario";
    }

    @PostMapping("/salvar")
    public String salvarCategoria(@Valid @ModelAttribute("categoria") Categoria categoria,
                                  BindingResult result,
                                  RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            return "categoria/formulario";
        }

        categoriaService.salvar(categoria);
        redirectAttributes.addFlashAttribute("sucesso", "Categoria salva com sucesso!");
        return "redirect:/categorias";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable Integer id, Model model) {
        Categoria categoria = categoriaService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoria inválida: " + id));
        model.addAttribute("categoria", categoria);
        return "categoria/formulario";
    }

    @GetMapping("/deletar/{id}")
    public String deletarCategoria(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.deletar(id);
            redirectAttributes.addFlashAttribute("sucesso", "Categoria deletada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Não é possível deletar categoria com produtos associados!");
        }
        return "redirect:/categorias";
    }
}
