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

public class Ejercicio12 {

    static String carpeta = "evidencias/Ejercicio12";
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
            log("Inicio compra con datos incompletos Demoblaze");
            driver.get("https://www.demoblaze.com/");
            WebElement producto = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Samsung galaxy s6')]") ));
            producto.click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]") )).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            capturar(driver, "01_producto_agregado");
            driver.findElement(By.id("cartur")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[contains(text(),'Samsung galaxy s6')]") ));
            capturar(driver, "02_carrito");
            WebElement place = driver.findElement(By.xpath("//button[contains(text(),'Place Order')]") );
            capturarElemento(place, "03_boton_place_order");
            place.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderModal")));
            WebElement formulario = driver.findElement(By.id("orderModal"));
            capturarElemento(formulario, "04_formulario_compra");
            capturar(driver, "05_formulario_vacio");
            driver.findElement(By.xpath("//button[contains(text(),'Purchase')]")).click();
            Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
            log("Intento fallido. Alerta: " + alerta.getText());
            alerta.accept();
            capturar(driver, "06_estado_posterior_alerta");
        } finally {
            driver.quit();
        }
    }
}