package com.auto.integracao.controller;

import com.auto.integracao.infrastructure.reader.DadosCsvReader;
import com.auto.integracao.model.dados_envio.DadosEnvioRequest;
import com.auto.integracao.model.dados_origem.DadosOrigemResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

@RestController
@RequestMapping("/api")
public class DadosController {

    private final DadosCsvReader dadosCsvReader;

    @Value("${csv.file-path:${user.dir}/src/main/java/com/auto/integracao/data/dados-gerais.csv}")
    private String filePath;

    public DadosController(DadosCsvReader dadosCsvReader) {
        this.dadosCsvReader = dadosCsvReader;
    }

    @GetMapping("/consultar-dados")
    public List<DadosOrigemResponse> consultarDados() throws IOException {
        List<DadosOrigemResponse> dados = dadosCsvReader.ler();

        List<DadosEnvioRequest> dadosEnvio = dados.stream()
                .map(dado -> new DadosEnvioRequest(
                        dado.getNomeProduto(),
                        dado.getPreco(),
                        dado.getDescricao(),
                        dado.getTipoVenda()
                ))
                .toList();

        return dados;
    }

    @PostMapping("/enviar-dados")
    public void enviarDados(@RequestBody List<DadosEnvioRequest> dadosEnvio) throws IOException {
        salvarNoCsv(dadosEnvio);
    }

    private void salvarNoCsv(List<DadosEnvioRequest> dadosEnvio) throws IOException {
        Path csvPath = Path.of(filePath).toAbsolutePath().normalize();
        boolean novoArquivo = Files.notExists(csvPath) || Files.size(csvPath) == 0;

        try (BufferedWriter writer = Files.newBufferedWriter(
                csvPath,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            if (novoArquivo) {
                writer.write("NOME_PRODUTO,PRECO,DESCRICAO,TIPO_VENDA");
                writer.newLine();
            }

            for (DadosEnvioRequest dado : dadosEnvio) {
                writer.write(String.join(",",
                        dado.getNomeProduto(),
                        dado.getPreco().toPlainString(),
                        dado.getDescricao(),
                        dado.getTipoVenda()));
                writer.newLine();
            }
        }
    }
}