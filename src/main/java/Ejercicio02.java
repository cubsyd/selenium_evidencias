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

public class Ejercicio02 {

    static String carpeta = "evidencias/Ejercicio02";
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
            log("Inicio busqueda Automation Exercise");
            driver.get("https://automationexercise.com/products");
            capturar(driver, "01_pagina_productos");
            WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            capturarElemento(campo, "02_campo_busqueda");
            campo.sendKeys("dress");
            WebElement boton = driver.findElement(By.id("submit_search"));
            capturarElemento(boton, "03_boton_buscar");
            boton.click();
            log("Busqueda realizada: dress");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Searched Products')]") ));
            capturar(driver, "04_resultado_busqueda");
            List<WebElement> productos = driver.findElements(By.className("product-image-wrapper"));
            log("Productos encontrados: " + productos.size());
            if (!productos.isEmpty()) capturarElemento(productos.get(0), "05_tarjeta_producto");
        } finally {
            driver.quit();
        }
    }
}