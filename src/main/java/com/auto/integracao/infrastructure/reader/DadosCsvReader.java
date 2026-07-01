package com.auto.integracao.infrastructure.reader;

import com.auto.integracao.model.dados_origem.DadosOrigemResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Component
public class DadosCsvReader {

    @Value("${csv.file-path:${user.dir}/src/main/java/com/auto/integracao/data/dados-gerais.csv}")
    private String filePath;

    public List<DadosOrigemResponse> ler() throws IOException {
        Path csvPath = Path.of(filePath).toAbsolutePath().normalize();

        if (!Files.isRegularFile(csvPath)) {
            throw new IllegalStateException("Arquivo CSV não encontrado: " + csvPath);
        }

        try (BufferedReader reader = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            List<DadosOrigemResponse> dados = new ArrayList<>();
            String linha;
            boolean primeiraLinha = true;

            while ((linha = reader.readLine()) != null) {
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }

                if (linha.isBlank()) {
                    continue;
                }

                String[] colunas = linha.split(",", -1);
                if (colunas.length != 4) {
                    throw new IllegalStateException("Linha inválida no CSV: " + linha);
                }

                dados.add(new DadosOrigemResponse(
                        colunas[0].trim(),
                        new BigDecimal(colunas[1].trim()),
                        colunas[2].trim(),
                        colunas[3].trim()
                ));
            }

            return dados;
        }
    }
}