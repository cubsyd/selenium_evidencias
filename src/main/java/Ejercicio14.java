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

public class Ejercicio14 {

    static String carpeta = "evidencias/Ejercicio14";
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
            log("Inicio validacion elementos login OrangeHRM");
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            WebElement usuario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            WebElement clave = driver.findElement(By.name("password"));
            WebElement boton = driver.findElement(By.xpath("//button[@type='submit']"));
            WebElement logo = driver.findElement(By.xpath("//img[contains(@alt,'company-branding')]"));
            WebElement recuperar = driver.findElement(By.xpath("//*[contains(text(),'Forgot your password')]"));
            capturar(driver, "01_login_completo");
            capturarElemento(logo, "02_logo"); log("Logo encontrado");
            capturarElemento(usuario, "03_campo_usuario"); log("Campo usuario encontrado");
            capturarElemento(clave, "04_campo_password"); log("Campo password encontrado");
            capturarElemento(boton, "05_boton_login"); log("Boton login encontrado");
            capturarElemento(recuperar, "06_enlace_recuperacion"); log("Enlace recuperacion encontrado");
        } finally {
            driver.quit();
        }
    }
}