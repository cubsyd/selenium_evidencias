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

public class Ejercicio10 {

    static String carpeta = "evidencias/Ejercicio10";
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
            log("Inicio registro Automation Exercise");
            driver.get("https://automationexercise.com/");
            capturar(driver, "01_inicio");
            driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
            WebElement nombre = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
            WebElement correo = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
            WebElement boton = driver.findElement(By.xpath("//button[@data-qa='signup-button']"));
            capturar(driver, "02_formulario_registro");
            capturarElemento(nombre, "03_campo_nombre");
            capturarElemento(correo, "04_campo_correo");
            nombre.sendKeys("Daniel Cubides");
            String email = "daniel" + System.currentTimeMillis() + "@example.com";
            correo.sendKeys(email);
            capturarElemento(boton, "05_boton_signup");
            capturar(driver, "06_datos_ingresados");
            log("Inicio registro con nombre Daniel Cubides y correo: " + email);
            boton.click();
            dormir(2000);
            capturar(driver, "07_paso_siguiente_registro");
        } finally {
            driver.quit();
        }
    }
}