package com.sarf.ms_analise.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "analises")
public class Analise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long denunciaId;  // ID da denúncia no MS-Notificação

    @Column(nullable = false)
    private String chavePixGolpista;

    @Column(nullable = false)
    private Double valorTransferido;

    @Column(nullable = false)
    private int scoreFraude;  // Score de 0 a 100

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private DecisaoAnalise decisao;

    @Column(length = 1000)
    private String justificativa;  // Por que tomou essa decisão

    @Column(nullable = false)
    private LocalDateTime dataAnalise;

    @Column(nullable = false)
    private int reputacaoGolpista;  // Pontuação do golpista no momento da análise

    // Construtor automático
    @PrePersist
    public void prePersist() {
        this.dataAnalise = LocalDateTime.now();
    }

    // Construtores
    public Analise() {
    }

    public Analise(Long denunciaId, String chavePixGolpista, Double valorTransferido,
                   int scoreFraude, DecisaoAnalise decisao, String justificativa,
                   int reputacaoGolpista) {
        this.denunciaId = denunciaId;
        this.chavePixGolpista = chavePixGolpista;
        this.valorTransferido = valorTransferido;
        this.scoreFraude = scoreFraude;
        this.decisao = decisao;
        this.justificativa = justificativa;
        this.reputacaoGolpista = reputacaoGolpista;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDenunciaId() {
        return denunciaId;
    }

    public void setDenunciaId(Long denunciaId) {
        this.denunciaId = denunciaId;
    }

    public String getChavePixGolpista() {
        return chavePixGolpista;
    }

    public void setChavePixGolpista(String chavePixGolpista) {
        this.chavePixGolpista = chavePixGolpista;
    }

    public Double getValorTransferido() {
        return valorTransferido;
    }

    public void setValorTransferido(Double valorTransferido) {
        this.valorTransferido = valorTransferido;
    }

    public int getScoreFraude() {
        return scoreFraude;
    }

    public void setScoreFraude(int scoreFraude) {
        this.scoreFraude = scoreFraude;
    }

    public DecisaoAnalise getDecisao() {
        return decisao;
    }

    public void setDecisao(DecisaoAnalise decisao) {
        this.decisao = decisao;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public LocalDateTime getDataAnalise() {
        return dataAnalise;
    }

    public void setDataAnalise(LocalDateTime dataAnalise) {
        this.dataAnalise = dataAnalise;
    }

    public int getReputacaoGolpista() {
        return reputacaoGolpista;
    }

    public void setReputacaoGolpista(int reputacaoGolpista) {
        this.reputacaoGolpista = reputacaoGolpista;
    }
}