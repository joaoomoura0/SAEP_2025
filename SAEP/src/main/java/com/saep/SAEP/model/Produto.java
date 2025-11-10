
package com.saep.web.SAEP.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "produto")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "descproduto", nullable = false, length = 60)
    private String descProduto;

    @Column(name = "tipoproduto", nullable = false, length = 1)
    private String tipoProduto;

    @Column(name = "unidmedida", nullable = false, length = 2)
    private String unidMedida;

    @Column(name = "estoqueminimo", nullable = false, precision = 8, scale = 4)
    private double estoqueMinimo;

    @Column(name = "estoqueatual", nullable = false, precision = 8, scale = 4)
    private double estoqueAtual;
}