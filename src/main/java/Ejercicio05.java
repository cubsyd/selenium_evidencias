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

public class Ejercicio05 {

    static String carpeta = "evidencias/Ejercicio05";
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
            log("Inicio agregar dos productos Demoblaze");
            driver.get("https://www.demoblaze.com/");
            capturar(driver, "01_inicio");
            WebElement p1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Samsung galaxy s6')]") ));
            capturarElemento(p1, "02_nombre_producto_1");
            p1.click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]") )).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            log("Producto agregado: Samsung galaxy s6");
            driver.findElement(By.id("nava")).click();
            WebElement p2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Nokia lumia 1520')]") ));
            capturarElemento(p2, "03_nombre_producto_2");
            p2.click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]") )).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            log("Producto agregado: Nokia lumia 1520");
            driver.findElement(By.id("cartur")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("totalp")));
            capturar(driver, "04_carrito_dos_productos");
            WebElement total = driver.findElement(By.id("totalp"));
            capturarElemento(total, "05_total_carrito");
            log("Total carrito: " + total.getText());
        } finally {
            driver.quit();
        }
    }
}