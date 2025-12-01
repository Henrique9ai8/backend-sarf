package com.sarf.ms_analise.repository;

import com.sarf.ms_analise.model.Analise;
import com.sarf.ms_analise.model.DecisaoAnalise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnaliseRepository extends JpaRepository<Analise, Long> {
    
    // Buscar análise por ID da denúncia
    Optional<Analise> findByDenunciaId(Long denunciaId);
    
    // Buscar análises por chave Pix do golpista
    List<Analise> findByChavePixGolpista(String chavePixGolpista);
    
    // Buscar análises por decisão
    List<Analise> findByDecisao(DecisaoAnalise decisao);
    
    // Contar análises por decisão
    Long countByDecisao(DecisaoAnalise decisao);
    
    // Buscar análises com score acima de um valor
    List<Analise> findByScoreFraudeGreaterThanEqual(int score);
}