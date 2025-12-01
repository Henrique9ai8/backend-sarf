package com.sarf.ms_analise.controller;

import com.sarf.ms_analise.dto.DenunciaDTO;
import com.sarf.ms_analise.dto.ResultadoAnaliseDTO;
import com.sarf.ms_analise.model.Analise;
import com.sarf.ms_analise.model.DecisaoAnalise;
import com.sarf.ms_analise.service.AnaliseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/analises")
@CrossOrigin(origins = "*")
public class AnaliseController {

    @Autowired
    private AnaliseService service;

    /*POST - Analisar uma denúncia
     * Recebe os dados da denúncia e retorna o resultado da análise (DTO)
     */
    @PostMapping("/analisar")
    public ResponseEntity<ResultadoAnaliseDTO> analisarDenuncia(@RequestBody DenunciaDTO denuncia) {
        System.out.println(" Recebida requisição de análise para denúncia ID: " + denuncia.getId());
        
        ResultadoAnaliseDTO resultado = service.analisarDenuncia(denuncia);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    //GET - Listar todas as análises
    @GetMapping
    public ResponseEntity<List<Analise>> listarTodas() {
        // CORRIGIDO: Método já existe no Service
        List<Analise> analises = service.listarTodas();
        return ResponseEntity.ok(analises);
    }

    //GET - Buscar análises por decisão
    @GetMapping("/decisao/{decisao}")
    public ResponseEntity<List<Analise>> buscarPorDecisao(@PathVariable DecisaoAnalise decisao) {
        List<Analise> analises = service.buscarPorDecisao(decisao);
        return ResponseEntity.ok(analises);
    }

    //GET - Buscar análises de um golpista específico
    @GetMapping("/golpista/{chavePix}")
    public ResponseEntity<List<Analise>> buscarPorGolpista(@PathVariable String chavePix) {
        // CORRIGIDO: Método já existe no Service
        List<Analise> analises = service.buscarPorGolpista(chavePix);
        return ResponseEntity.ok(analises);
    }

    //GET - Estatísticas das análises
    @GetMapping("/estatisticas")
    public ResponseEntity<Map<String, Object>> obterEstatisticas() {
        Map<String, Object> stats = new HashMap<>();
        long bloqueios = service.contarPorDecisao(DecisaoAnalise.BLOQUEIO_AUTOMATICO);
        long humanas = service.contarPorDecisao(DecisaoAnalise.ANALISE_HUMANA_NECESSARIA);
        long liberados = service.contarPorDecisao(DecisaoAnalise.LIBERADO);
        stats.put("totalAnalises", bloqueios + humanas + liberados); 
        stats.put("bloqueiosAutomaticos", bloqueios);
        stats.put("analiseHumanaNecessaria", humanas);
        stats.put("liberados", liberados);
        
        return ResponseEntity.ok(stats);
    }

    //GET - Health check
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "MS-Analise");
        health.put("port", "3003");
        return ResponseEntity.ok(health);
    }
}