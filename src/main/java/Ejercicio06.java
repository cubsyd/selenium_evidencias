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

public class Ejercicio06 {

    static String carpeta = "evidencias/Ejercicio06";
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
            log("Inicio formulario contacto Automation Exercise");
            driver.get("https://automationexercise.com/contact_us");
            capturar(driver, "01_contacto");
            WebElement nombre = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
            WebElement email = driver.findElement(By.name("email"));
            WebElement asunto = driver.findElement(By.name("subject"));
            WebElement mensaje = driver.findElement(By.id("message"));
            nombre.sendKeys("Daniel Cubides"); log("Nombre diligenciado"); capturarElemento(nombre, "02_nombre");
            email.sendKeys("daniel@example.com"); log("Email diligenciado"); capturarElemento(email, "03_email");
            asunto.sendKeys("Prueba Selenium"); log("Asunto diligenciado"); capturarElemento(asunto, "04_asunto");
            mensaje.sendKeys("Mensaje de prueba con Selenium"); log("Mensaje diligenciado"); capturarElemento(mensaje, "05_mensaje");
            capturar(driver, "06_formulario_lleno");
            WebElement enviar = driver.findElement(By.name("submit"));
            capturarElemento(enviar, "07_boton_enviar");
            enviar.click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            WebElement exito = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Success')]") ));
            capturar(driver, "08_mensaje_final");
            log("Mensaje final: " + exito.getText());
        } finally {
            driver.quit();
        }
    }
}