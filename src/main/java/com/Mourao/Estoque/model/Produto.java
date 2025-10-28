package com.Mourao.Estoque.model;

import com.Mourao.Estoque.enumerate.ativoEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.classfile.instruction.BranchInstruction;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_produto")
@Data
@AllArgsConstructor //Construtor, todos argumentos
@NoArgsConstructor //estancia
public class Produto {

    private Long id;

    private String sku;

    private String nome;

    private String descricao;

    @Column(name = "unidade_medida")
    private String unidadeMedida;

    @Column(name = "quantidade_atual")
    private int quantidadeAtual;

    @Column(name = "quantidade_minima")
    private int quantidadeMinima;

    @Column(name = "preco_unitario")
    private BigDecimal precoUnitario;

    @Enumerated(EnumType.STRING)
    private ativoEnum ativo;

    @Column(name = "data_criacao")
    private LocalDate dataCriacao = LocalDate.now();

    private LocalDate data = LocalDate.now();



}
