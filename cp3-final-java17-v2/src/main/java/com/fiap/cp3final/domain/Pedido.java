package com.fiap.cp3final.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Pedido {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String cliente;

    @NotBlank
    private String descricao;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal valor;

    public Pedido() {}

    public Pedido(String cliente, String descricao, BigDecimal valor) {
        this.cliente = cliente;
        this.descricao = descricao;
        this.valor = valor;
    }

    public Long getId() { return id; }
    public String getCliente() { return cliente; }
    public String getDescricao() { return descricao; }
    public BigDecimal getValor() { return valor; }

    public void setId(Long id) { this.id = id; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
}
