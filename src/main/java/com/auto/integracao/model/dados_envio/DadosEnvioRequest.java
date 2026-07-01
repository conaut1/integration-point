package com.auto.integracao.model.dados_envio;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DadosEnvioRequest {
    private String nomeProduto;
    private BigDecimal preco;
    private String descricao;
    private String tipoVenda;
}
