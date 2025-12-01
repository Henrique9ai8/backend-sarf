package com.sarf.ms_analise.dto;

public class ResultadoAnaliseDTO {

    private String decisao;
    private String justificativa;

    public ResultadoAnaliseDTO(String decisao, String justificativa) {
        this.decisao = decisao;
        this.justificativa = justificativa;
    }

    public ResultadoAnaliseDTO() {
    }

    // Getters e Setters
    public String getDecisao() {
        return decisao;
    }

    public void setDecisao(String decisao) {
        this.decisao = decisao;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }
}