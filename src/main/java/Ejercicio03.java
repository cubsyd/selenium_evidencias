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

public class Ejercicio03 {

    static String carpeta = "evidencias/Ejercicio03";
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
            log("Inicio login incorrecto OrangeHRM");
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            capturar(driver, "01_login_inicial");
            WebElement usuario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            WebElement clave = driver.findElement(By.name("password"));
            WebElement boton = driver.findElement(By.xpath("//button[@type='submit']"));
            capturarElemento(usuario, "02_campo_usuario");
            capturarElemento(clave, "03_campo_password");
            usuario.sendKeys("usuarioIncorrecto");
            clave.sendKeys("claveIncorrecta");
            capturar(driver, "04_formulario_diligenciado");
            capturarElemento(boton, "05_boton_login");
            boton.click();
            log("Intento de login realizado");
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Invalid credentials')]") ));
            capturarElemento(error, "06_mensaje_error");
            capturar(driver, "07_error_login");
            log("Error mostrado: " + error.getText());
        } finally {
            driver.quit();
        }
    }
}