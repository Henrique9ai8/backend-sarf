package com.sarf.ms_analise.service;

import com.sarf.ms_analise.dto.DenunciaDTO;
import com.sarf.ms_analise.dto.ReputacaoDTO;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class ScoreCalculatorService {

    /**
     * Calcula o score de fraude (0-100) baseado na denúncia e reputação do
     * golpista.
     * Recebe DenunciaDTO e ReputacaoDTO.
     */
    public int calcularScore(DenunciaDTO denuncia, ReputacaoDTO reputacao) {

        int score = 0;

        // Regra 1: Pontuação baseada na Reputação do Golpista (Máx 50 pontos)
        // Usa isContaBloqueada() que foi adicionado/confirmado no ReputacaoDTO.
        if (reputacao.isContaBloqueada()) {
            score += 50;
        } else {
            // Cada denúncia anterior aumenta o score
            score += Math.min(reputacao.getPontuacaoFraude() * 10, 50);
        }

        // Regra 2: Pontuação baseada no valor da transferência (Máx 30 pontos)
        if (denuncia.getValorTransferido().doubleValue() > 5000) {
            score += 30;
        } else if (denuncia.getValorTransferido().doubleValue() > 1000) {
            score += 20;
        } else if (denuncia.getValorTransferido().doubleValue() > 500) {
            score += 10;
        }

        // Regra 3: Pontuação baseada na velocidade da transação (Máx 20 pontos)
        // Transações muito recentes são mais suspeitas.
        Duration duration = Duration.between(denuncia.getDataTransacao(), LocalDateTime.now());
        if (duration.toMinutes() < 5) {
            score += 20;
        } else if (duration.toMinutes() < 60) {
            score += 10;
        }

        // Garante que o score esteja entre 0 e 100
        return Math.max(0, Math.min(score, 100));
    }
}