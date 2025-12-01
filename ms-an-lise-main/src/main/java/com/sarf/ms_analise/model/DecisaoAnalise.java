package com.sarf.ms_analise.model;

public enum DecisaoAnalise {
    BLOQUEIO_AUTOMATICO,        // Score >= 70: Bloquear imediatamente
    ANALISE_HUMANA_NECESSARIA,  // Score 50-69: Precisa de análise manual
    LIBERADO                    // Score < 50: Não parece fraude
}