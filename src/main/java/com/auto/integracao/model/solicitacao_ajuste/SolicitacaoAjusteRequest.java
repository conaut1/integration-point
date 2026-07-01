package com.auto.integracao.model.solicitacao_ajuste;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class SolicitacaoAjusteRequest {
    private String nomeColaborador;
    private String dataMarcacao;
    private String horaMarcacao;
    private String minutoMarcacao;
    private String tipoMarcacao;
    private String observacao;
}
