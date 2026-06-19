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

public class Ejercicio09 {

    static String carpeta = "evidencias/Ejercicio09";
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
            log("Inicio productos visibles Automation Exercise");
            driver.get("https://automationexercise.com/products");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
            capturar(driver, "01_productos");
            List<WebElement> productos = driver.findElements(By.className("product-image-wrapper"));
            log("Productos detectados: " + productos.size());
            for (int i = 0; i < productos.size() && i < 3; i++) {
                capturarElemento(productos.get(i), "02_tarjeta_producto_" + (i + 1));
            }
            if (!productos.isEmpty()) {
                WebElement producto = productos.get(0);
                capturarElemento(producto.findElement(By.tagName("img")), "03_imagen_producto");
                capturarElemento(producto.findElement(By.xpath(".//h2")), "04_precio_producto");
                capturarElemento(producto.findElement(By.xpath(".//p")), "05_nombre_producto");
            }
        } finally {
            driver.quit();
        }
    }
}