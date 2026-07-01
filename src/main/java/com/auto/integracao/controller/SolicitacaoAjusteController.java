package com.auto.integracao.controller;

import com.auto.integracao.model.solicitacao_ajuste.SolicitacaoAjusteRequest;
import com.auto.integracao.service.SolicitacaoAjusteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class SolicitacaoAjusteController {

    private final SolicitacaoAjusteService solicitacaoAjusteService;

    public SolicitacaoAjusteController(SolicitacaoAjusteService solicitacaoAjusteService) {
        this.solicitacaoAjusteService = solicitacaoAjusteService;
    }

    @PostMapping("/solicitacao-ajuste")
    public ResponseEntity<Void> solicitarAjuste(@RequestBody SolicitacaoAjusteRequest request) throws IOException {
        solicitacaoAjusteService.enviar(request);
        return ResponseEntity.ok().build();
    }
}
