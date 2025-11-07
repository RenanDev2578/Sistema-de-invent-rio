package com.inventario.sistema.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "movimentacao")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmovimentacao")
    private Integer idMovimentacao;

    @ManyToOne
    @JoinColumn(name = "idProduto", nullable = false)
    @NotNull(message = "Produto é obrigatório")
    private Produto produto;

    @Column(name = "tipo_movimentacao", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Tipo de movimentação é obrigatório")
    private TipoMovimentacao tipoMovimentacao;

    @Column(name = "quantidade", nullable = false)
    @NotNull(message = "Quantidade é obrigatória")
    private Integer quantidade;

    @Column(name = "data_movimentacao", nullable = false)
    private LocalDateTime dataMovimentacao;

    @ManyToOne
    @JoinColumn(name = "idusuario", nullable = false)
    @NotNull(message = "Usuário é obrigatório")
    private Usuario usuario;

    @Column(name = "observacao", length = 255)
    private String observacao;

    @PrePersist
    protected void onCreate() {
        dataMovimentacao = LocalDateTime.now();
    }

    public enum TipoMovimentacao {
        ENTRADA,
        SAIDA
    }
}
