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

public class Ejercicio11 {

    static String carpeta = "evidencias/Ejercicio11";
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
            log("Inicio validacion carrito vacio Demoblaze");
            driver.get("https://www.demoblaze.com/");
            capturar(driver, "01_inicio");
            WebElement cart = wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur")));
            capturarElemento(cart, "02_boton_cart");
            cart.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
            dormir(1500);
            capturar(driver, "03_carrito_vacio");
            WebElement tabla = driver.findElement(By.id("tbodyid"));
            capturarElemento(tabla, "04_tabla_carrito");
            List<WebElement> filas = tabla.findElements(By.tagName("tr"));
            log("Productos agregados encontrados: " + filas.size());
        } finally {
            driver.quit();
        }
    }
}