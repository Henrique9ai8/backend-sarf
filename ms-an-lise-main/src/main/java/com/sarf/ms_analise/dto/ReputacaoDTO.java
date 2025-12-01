package com.sarf.ms_analise.dto;

// DTO para receber dados do reputacao
public class ReputacaoDTO {

    private String chavePix;
    private int pontuacaoFraude;
    private boolean contaBloqueada;

    public ReputacaoDTO() {
    }

    public ReputacaoDTO(String chavePix, int pontuacaoFraude, boolean contaBloqueada) {
        this.chavePix = chavePix;
        this.pontuacaoFraude = pontuacaoFraude;
        this.contaBloqueada = contaBloqueada;
    }

    // Getters
    public String getChavePix() {
        return chavePix;
    }

    public int getPontuacaoFraude() {
        return pontuacaoFraude;
    }

    public boolean isContaBloqueada() {
        return contaBloqueada;
    }

    // Setters
    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    public void setPontuacaoFraude(int pontuacaoFraude) {
        this.pontuacaoFraude = pontuacaoFraude;
    }

    public void setContaBloqueada(boolean contaBloqueada) {
        this.contaBloqueada = contaBloqueada;
    }
}