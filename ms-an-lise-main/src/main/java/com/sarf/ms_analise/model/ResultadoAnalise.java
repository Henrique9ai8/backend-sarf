package  com.sarf.ms_analise.model;

public class ResultadoAnalise {

    private Long denunciaId;
    private int scoreFraude;
    private DecisaoAnalise decisao;
    private String justificativa;
    private String chavePixGolpista;
    private int reputacaoGolpista;

    // Construtores
    public ResultadoAnalise() {
    }

    public ResultadoAnalise(Long denunciaId, int scoreFraude, DecisaoAnalise decisao,
                            String justificativa, String chavePixGolpista, int reputacaoGolpista) {
        this.denunciaId = denunciaId;
        this.scoreFraude = scoreFraude;
        this.decisao = decisao;
        this.justificativa = justificativa;
        this.chavePixGolpista = chavePixGolpista;
        this.reputacaoGolpista = reputacaoGolpista;
    }

    // Getters e Setters
    public Long getDenunciaId() {
        return denunciaId;
    }

    public void setDenunciaId(Long denunciaId) {
        this.denunciaId = denunciaId;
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

    public String getChavePixGolpista() {
        return chavePixGolpista;
    }

    public void setChavePixGolpista(String chavePixGolpista) {
        this.chavePixGolpista = chavePixGolpista;
    }

    public int getReputacaoGolpista() {
        return reputacaoGolpista;
    }

    public void setReputacaoGolpista(int reputacaoGolpista) {
        this.reputacaoGolpista = reputacaoGolpista;
    }
}