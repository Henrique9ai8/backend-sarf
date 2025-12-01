package com.sarf.ms_analise.service;

import com.sarf.ms_analise.dto.DenunciaDTO;
import com.sarf.ms_analise.dto.ReputacaoDTO;
import com.sarf.ms_analise.dto.ResultadoAnaliseDTO;
import com.sarf.ms_analise.model.Analise;
import com.sarf.ms_analise.model.DecisaoAnalise;
import com.sarf.ms_analise.repository.AnaliseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class AnaliseService {

@Autowired
    private AnaliseRepository repository;

@Autowired
    private ScoreCalculatorService scoreCalculator;

    private final RestTemplate restTemplate = new RestTemplate();

@Value("${ms.reputacao.url}")
    private String reputacaoUrl;

@Value("${score.threshold.bloqueio:70}")
    private int thresholdBloqueio;

@Value("${score.threshold.analise-humana:50}")
    private int thresholdAnaliseHumana;

//Analisa uma denúncia e retorna o resultado

    public ResultadoAnaliseDTO analisarDenuncia(DenunciaDTO denuncia) {
    System.out.println(" Iniciando análise da denúncia ID: " + denuncia.getId());

 //Buscar reputação do golpista no ms-reputacao
    ReputacaoDTO reputacao = buscarReputacao(denuncia.getChavePixGolpista());

//Calcular Score de Fraude
    int scoreFraude = scoreCalculator.calcularScore(denuncia, reputacao);
    System.out.println("📊 Score calculado: " + scoreFraude + "/100");
//Tomar decisão baseada no score
    DecisaoAnalise decisao = tomarDecisao(scoreFraude);
//Gerar justificativa
    String justificativa = gerarJustificativa(scoreFraude, decisao, reputacao);

// Preparar dados para salvar no Model
    Double valorParaDB = denuncia.getValorTransferido().doubleValue(); 

//Salvar análise no banco (Linhas 91-100)
    Analise analise = new Analise(
    denuncia.getId(), 
    denuncia.getChavePixGolpista(),
    valorParaDB,
    scoreFraude,
    decisao,
    justificativa,
    reputacao.getPontuacaoFraude()
);
    repository.save(analise);
    System.out.println("✅ Decisão: " + decisao);
//Retornar ResultadoAnaliseDTO
    return new ResultadoAnaliseDTO(
    decisao.toString(), 
    justificativa
);
}

    public List<Analise> listarTodas() {
        return repository.findAll();
}

public List<Analise> buscarPorDecisao(DecisaoAnalise decisao) {
    return repository.findByDecisao(decisao);
}

    public List<Analise> buscarPorGolpista(String chavePix) {
        return repository.findByChavePixGolpista(chavePix);
}

    public Long contarPorDecisao(DecisaoAnalise decisao) {
        return repository.countByDecisao(decisao);
}
    
    private ReputacaoDTO buscarReputacao(String chavePix) {
    try {
        String url = reputacaoUrl + "/api/reputacao/" + chavePix;
        System.out.println(" Consultando MS-Reputação: " + url);
        ReputacaoDTO reputacao = restTemplate.getForObject(url, ReputacaoDTO.class);
    
        if (reputacao != null) {
            System.out.println(" Reputação encontrada: " + reputacao.getPontuacaoFraude() + " denúncias");
            return reputacao;
}
} catch (Exception e) {
        System.err.println(" Erro ao buscar reputação: " + e.getMessage());
}
// Se falhar, retorna reputação neutra
    return new ReputacaoDTO(chavePix, 0, false); 
}

    private DecisaoAnalise tomarDecisao(int score) {
        if (score >= thresholdBloqueio) {
         return DecisaoAnalise.BLOQUEIO_AUTOMATICO;
} else if (score >= thresholdAnaliseHumana) {
        return DecisaoAnalise.ANALISE_HUMANA_NECESSARIA;
} else {
    return DecisaoAnalise.LIBERADO;
}
}

    private String gerarJustificativa(int score, DecisaoAnalise decisao, ReputacaoDTO reputacao) {
    StringBuilder justificativa = new StringBuilder();
    justificativa.append("Score: ").append(score).append("/100. ");
    if (decisao == DecisaoAnalise.BLOQUEIO_AUTOMATICO) {
    justificativa.append("Bloqueio automático acionado. ");
} else if (decisao == DecisaoAnalise.ANALISE_HUMANA_NECESSARIA) {
    justificativa.append("Requer análise humana detalhada. ");
} else {
     justificativa.append("Transação liberada. ");
}
    if (reputacao.getPontuacaoFraude() > 0) {
        justificativa.append("Conta possui ").append(reputacao.getPontuacaoFraude()).append(" denúncia(s) anterior(es). ");
}
    return justificativa.toString();
}
}