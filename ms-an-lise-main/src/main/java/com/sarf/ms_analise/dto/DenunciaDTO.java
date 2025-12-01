package com.sarf.ms_analise.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DenunciaDTO {
    
    // O ID da denúncia salva no ms-notificacao para rastreamento
    private Long id; 
    
    private String cpfVitima;
    private String chavePixGolpista;
    private BigDecimal valorTransferido;
    private LocalDateTime dataTransacao;
    private String descricao;

    public DenunciaDTO() {
    }

    public DenunciaDTO(Long id, String cpfVitima, String chavePixGolpista, BigDecimal valorTransferido, LocalDateTime dataTransacao, String descricao) {
        this.id = id;
        this.cpfVitima = cpfVitima;
        this.chavePixGolpista = chavePixGolpista;
        this.valorTransferido = valorTransferido;
        this.dataTransacao = dataTransacao;
        this.descricao = descricao;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCpfVitima() { return cpfVitima; }
    public void setCpfVitima(String cpfVitima) { this.cpfVitima = cpfVitima; }

    public String getChavePixGolpista() { return chavePixGolpista; }
    public void setChavePixGolpista(String chavePixGolpista) { this.chavePixGolpista = chavePixGolpista; }

    public BigDecimal getValorTransferido() { return valorTransferido; }
    public void setValorTransferido(BigDecimal valorTransferido) { this.valorTransferido = valorTransferido; }

    public LocalDateTime getDataTransacao() { return dataTransacao; }
    public void setDataTransacao(LocalDateTime dataTransacao) { this.dataTransacao = dataTransacao; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}