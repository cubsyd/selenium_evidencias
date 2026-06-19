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

public class Ejercicio17 {

    static String carpeta = "evidencias/Ejercicio17";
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
            log("Inicio evidencias con fecha y hora");
            driver.get("https://www.demoblaze.com/");
            capturar(driver, "01_inicio");
            WebElement producto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Samsung galaxy s6')]") ));
            capturarElemento(producto, "02_elemento_producto");
            producto.click();
            capturar(driver, "03_detalle");
            WebElement boton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]") ));
            capturarElemento(boton, "04_boton_add");
            boton.click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            capturar(driver, "05_alerta_aceptada");
            driver.findElement(By.id("cartur")).click();
            capturar(driver, "06_carrito");
            WebElement place = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Place Order')]") ));
            capturarElemento(place, "07_boton_place_order");
            place.click();
            WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderModal")));
            capturarElemento(modal, "08_formulario");
            capturar(driver, "09_formulario_abierto");
            WebElement nombre = driver.findElement(By.id("name"));
            capturarElemento(nombre, "10_campo_nombre");
            log("Flujo finalizado con nombres de archivo con fecha y hora");
        } finally {
            driver.quit();
        }
    }
}