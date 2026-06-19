import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Ejercicio04 {

    static String carpeta = "evidencias/Ejercicio04";
    static DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    static void crearCarpeta() {
        new File(carpeta).mkdirs();
    }

    static void log(String texto) throws Exception {
        try (FileWriter fw = new FileWriter(carpeta + "/evidencia.log", true)) {
            fw.write(LocalDateTime.now() + " - " + texto + "\n");
        }
    }

    static void capturar(WebDriver driver, String nombre) throws Exception {
        String archivo = carpeta + "/" + nombre + "_" + LocalDateTime.now().format(formato) + ".png";
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        src.renameTo(new File(archivo));
        log("Captura creada: " + archivo);
    }

    static void capturarElemento(WebElement elemento, String nombre) throws Exception {
        String archivo = carpeta + "/" + nombre + "_" + LocalDateTime.now().format(formato) + ".png";
        File src = elemento.getScreenshotAs(OutputType.FILE);
        src.renameTo(new File(archivo));
        log("Captura de elemento creada: " + archivo);
    }

    static void dormir(int ms) throws Exception {
        Thread.sleep(ms);
    }

    public static void main(String[] args) throws Exception {
        crearCarpeta();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            driver.manage().window().maximize();
            log("Inicio consulta Wikipedia");
            driver.get("https://www.wikipedia.org/");
            capturar(driver, "01_pagina_principal");
            WebElement barra = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchInput")));
            capturarElemento(barra, "02_barra_busqueda");
            barra.sendKeys("Selenium");
            WebElement boton = driver.findElement(By.xpath("//button[@type='submit']"));
            capturarElemento(boton, "03_boton_busqueda");
            boton.click();
            log("Palabra buscada: Selenium");
            WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            capturar(driver, "04_resultado_busqueda");
            capturarElemento(titulo, "05_titulo_articulo");
            log("URL cargada: " + driver.getCurrentUrl());
            log("Resultado encontrado: " + titulo.getText());
        } finally {
            driver.quit();
        }
    }
}