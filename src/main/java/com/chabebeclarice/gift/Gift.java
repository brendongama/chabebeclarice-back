package com.chabebeclarice.gift;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Entity
@Table(name = "gifts")
public class Gift {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String nome;
    @NotBlank private String descricao;
    @NotBlank private String categoria;
    @NotNull @DecimalMin("0.0") private BigDecimal preco;
    @NotBlank private String imagem;
    @NotBlank private String linkShopee;
    private boolean escolhido;
    private String nomeConvidado;
    @Version private Long version;

    protected Gift() {}

    public Gift(String nome, String descricao, String categoria, BigDecimal preco, String imagem, String linkShopee) {
        this.nome = nome; this.descricao = descricao; this.categoria = categoria; this.preco = preco;
        this.imagem = imagem; this.linkShopee = linkShopee;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }
    public String getLinkShopee() { return linkShopee; }
    public void setLinkShopee(String linkShopee) { this.linkShopee = linkShopee; }
    public boolean isEscolhido() { return escolhido; }
    public String getNomeConvidado() { return nomeConvidado; }
    public void reserve(String nomeConvidado) { this.escolhido = true; this.nomeConvidado = nomeConvidado; }
}