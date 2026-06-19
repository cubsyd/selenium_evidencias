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

public class Ejercicio15 {

    static String carpeta = "evidencias/Ejercicio15";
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
            log("Inicio sesion correcta OrangeHRM");
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            WebElement usuario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            WebElement clave = driver.findElement(By.name("password"));
            usuario.sendKeys("Admin");
            clave.sendKeys("admin123");
            capturar(driver, "01_datos_ingresados");
            WebElement boton = driver.findElement(By.xpath("//button[@type='submit']"));
            capturarElemento(boton, "02_boton_login");
            boton.click();
            WebElement dashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[contains(text(),'Dashboard')]") ));
            capturar(driver, "03_panel_principal");
            capturarElemento(dashboard, "04_titulo_dashboard");
            WebElement menu = driver.findElement(By.xpath("//aside"));
            capturarElemento(menu, "05_menu_lateral");
            log("Autenticacion exitosa y panel cargado");
        } finally {
            driver.quit();
        }
    }
}