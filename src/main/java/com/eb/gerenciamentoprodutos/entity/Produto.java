package com.eb.gerenciamentoprodutos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity(name = "Produto")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_produto", nullable = false)
    private String nome;

    @Column(name = "vl_preco", nullable = false, precision = 19, scale = 2)
    private BigDecimal preco;

    @Column(name = "qt_estoque", nullable = false)
    private Integer estoque;

}
