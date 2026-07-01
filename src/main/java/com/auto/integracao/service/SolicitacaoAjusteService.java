package com.auto.integracao.service;


import com.auto.integracao.model.solicitacao_ajuste.SolicitacaoAjusteRequest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class SolicitacaoAjusteService {

    public Path enviar(SolicitacaoAjusteRequest request) throws IOException {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://www.google.com");

            String texto = String.join(" ",
                    request.getNomeColaborador()
            );

            driver.findElement(By.name("q")).sendKeys(texto);

            // prepara pasta evidence/{uuid} na raiz do projeto
            Path projectRoot = Path.of(System.getProperty("user.dir"));
            Path evidenceRoot = projectRoot.resolve("evidence");
            Files.createDirectories(evidenceRoot);

            String uuid = UUID.randomUUID().toString();
            Path instanceDir = evidenceRoot.resolve(uuid);
            Files.createDirectories(instanceDir);

            Path screenshotPath = instanceDir.resolve("evidence.png");

            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(screenshotPath, screenshot);

            return screenshotPath;
        } finally {
            driver.quit();
        }
    }
}