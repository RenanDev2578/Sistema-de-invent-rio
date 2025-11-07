package com.inventario.sistema.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "produto")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "categoria") // 🔹 evita loop com Categoria
public class Produto {

    @Id
    @Column(name = "id_Produto", length = 30)
    @NotBlank(message = "ID do produto é obrigatório")
    @Size(max = 30, message = "ID do produto deve ter no máximo 30 caracteres")
    private String idProduto;

    @NotBlank(message = "Descrição é obrigatória")
    @Size(max = 100, message = "Descrição deve ter no máximo 100 caracteres")
    @Column(name = "descricao", nullable = false, length = 100)
    private String descricao;

    @Size(max = 100, message = "Máquina deve ter no máximo 100 caracteres")
    @Column(name = "maquina", length = 100)
    private String maquina;

    @Size(max = 100, message = "Subconjunto deve ter no máximo 100 caracteres")
    @Column(name = "subconjunto", length = 100)
    private String subconjunto;

    @Column(name = "quantidade_maquina")
    private Integer quantidadeMaquina;

    @Size(max = 45, message = "Código do fabricante deve ter no máximo 45 caracteres")
    @Column(name = "cod_fabricante", length = 45)
    private String codFabricante;

    @ManyToOne
    @JoinColumn(name = "idcategoria")
    private Categoria categoria;

    // 🔹 Evita loop recursivo e melhora logs/debug
    @Override
    public String toString() {
        return "Produto{" +
                "idProduto='" + idProduto + '\'' +
                ", descricao='" + descricao + '\'' +
                ", maquina='" + maquina + '\'' +
                ", subconjunto='" + subconjunto + '\'' +
                ", quantidadeMaquina=" + quantidadeMaquina +
                ", codFabricante='" + codFabricante + '\'' +
                ", categoria=" + (categoria != null ? categoria.getNomeCategoria() : "Sem categoria") +
                '}';
    }
}
