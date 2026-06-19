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

public class Ejercicio18 {

    static String carpeta = "evidencias/Ejercicio18";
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
            log("Inicio reporte navegacion completa");
            driver.get("https://automationexercise.com/");
            capturar(driver, "01_home"); log("Seccion Home URL: " + driver.getCurrentUrl());
            WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='Website for automation practice']")));
            capturarElemento(logo, "02_logo_home");
            driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
            capturar(driver, "03_products"); log("Seccion Products URL: " + driver.getCurrentUrl());
            capturarElemento(driver.findElement(By.className("features_items")), "04_elemento_products");
            driver.findElement(By.xpath("//a[contains(text(),'Cart')]")).click();
            capturar(driver, "05_cart"); log("Seccion Cart URL: " + driver.getCurrentUrl());
            capturarElemento(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart_info"))), "06_elemento_cart");
            driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
            capturar(driver, "07_login"); log("Seccion Login URL: " + driver.getCurrentUrl());
            capturarElemento(wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email"))), "08_elemento_login");
            driver.findElement(By.xpath("//a[contains(text(),'Contact us')]")).click();
            capturar(driver, "09_contact_us"); log("Seccion Contact URL: " + driver.getCurrentUrl());
            capturarElemento(wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name"))), "10_elemento_contact");
        } finally {
            driver.quit();
        }
    }
}