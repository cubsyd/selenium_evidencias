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

public class Ejercicio07 {

    static String carpeta = "evidencias/Ejercicio07";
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
            log("Inicio validacion menu Demoblaze");
            driver.get("https://www.demoblaze.com/");
            capturar(driver, "01_inicio");
            String[] ids = {"nava", "navbarExample", "cartur", "login2"};
            WebElement home = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nava")));
            capturarElemento(home, "02_menu_home"); log("Menu Home encontrado");
            WebElement contact = driver.findElement(By.xpath("//a[contains(text(),'Contact')]") );
            capturarElemento(contact, "03_menu_contact"); contact.click(); log("Clic en Contact"); capturar(driver, "04_contact");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleModal")));
            driver.findElement(By.xpath("//div[@id='exampleModal']//button[contains(text(),'Close')]")).click();
            WebElement about = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'About us')]") ));
            capturarElemento(about, "05_menu_about_us"); about.click(); log("Clic en About us"); capturar(driver, "06_about_us");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("videoModal")));
            driver.findElement(By.xpath("//div[@id='videoModal']//button[contains(text(),'Close')]")).click();
            WebElement cart = wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur")));
            capturarElemento(cart, "07_menu_cart"); cart.click(); log("Clic en Cart"); capturar(driver, "08_cart");
            driver.findElement(By.id("nava")).click();
            WebElement login = wait.until(ExpectedConditions.elementToBeClickable(By.id("login2")));
            capturarElemento(login, "09_menu_login"); login.click(); log("Clic en Log in"); capturar(driver, "10_login");
        } finally {
            driver.quit();
        }
    }
}