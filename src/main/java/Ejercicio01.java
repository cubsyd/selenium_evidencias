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

public class Ejercicio01 {

    static String carpeta = "evidencias/Ejercicio01";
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
            log("Inicio compra basica Demoblaze");
            driver.get("https://www.demoblaze.com/");
            capturar(driver, "01_inicio");
            WebElement tarjeta = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Samsung galaxy s6')]/ancestor::div[contains(@class,'card')]") ));
            capturarElemento(tarjeta, "02_tarjeta_producto");
            tarjeta.findElement(By.xpath(".//a[contains(text(),'Samsung galaxy s6')]")).click();
            log("Producto abierto");
            WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Samsung galaxy s6')]") ));
            capturar(driver, "03_detalle_producto");
            WebElement boton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]") ));
            capturarElemento(boton, "04_boton_add_to_cart");
            boton.click();
            Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
            log("Alerta: " + alerta.getText());
            alerta.accept();
            driver.findElement(By.id("cartur")).click();
            log("Carrito abierto");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[contains(text(),'Samsung galaxy s6')]") ));
            capturar(driver, "05_carrito");
            driver.findElement(By.xpath("//button[contains(text(),'Place Order')]")).click();
            log("Formulario de compra abierto");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderModal")));
            driver.findElement(By.id("name")).sendKeys("Daniel Cubides");
            driver.findElement(By.id("country")).sendKeys("Colombia");
            driver.findElement(By.id("city")).sendKeys("Funza");
            driver.findElement(By.id("card")).sendKeys("123456789");
            driver.findElement(By.id("month")).sendKeys("06");
            driver.findElement(By.id("year")).sendKeys("2026");
            capturar(driver, "06_formulario_compra");
            driver.findElement(By.xpath("//button[contains(text(),'Purchase')]")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("sweet-alert")));
            capturar(driver, "07_confirmacion_compra");
            log("Compra finalizada correctamente");
        } finally {
            driver.quit();
        }
    }
}