package com.saep.web.SAEP.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimento")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtransacao")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "idproduto", nullable = false)
    private Produto produto;

    @ManyToOne
    @JoinColumn(name = "idusuario", nullable = false)
    private Usuario usuario;

    @Column(name = "tipomovto", nullable = false, length = 1)
    private String tipoMovimento;

    @Column(name = "qtdmovto", nullable = false, precision = 8, scale = 4)
    private double quantidade;

    @Column(name = "datahoramovto", nullable = false)
    private LocalDateTime dataHora = LocalDateTime.now();
}