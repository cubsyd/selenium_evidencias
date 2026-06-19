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

public class Ejercicio16 {

    static String carpeta = "evidencias/Ejercicio16";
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
            log("Inicio validacion titulo Wikipedia");
            String tema = "Java";
            driver.get("https://www.wikipedia.org/");
            WebElement buscar = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchInput")));
            buscar.sendKeys(tema);
            capturar(driver, "01_busqueda");
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            capturar(driver, "02_resultado");
            capturarElemento(titulo, "03_titulo");
            WebElement parrafo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='mw-content-text']//p[normalize-space()]")));
            capturarElemento(parrafo, "04_primer_parrafo");
            List<WebElement> tablas = driver.findElements(By.className("infobox"));
            if (!tablas.isEmpty()) capturarElemento(tablas.get(0), "05_tabla_lateral");
            log("Tema consultado: " + tema);
            log("Titulo obtenido: " + titulo.getText());
        } finally {
            driver.quit();
        }
    }
}