
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ejercicio3 {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            Path carpeta = Paths.get("evidencias_fecha");
            Files.createDirectories(carpeta);

            String fechaHora = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            driver.get("https://www.demoblaze.com/");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("#tbodyid .card")
            ));

            Path capturaInicio = carpeta.resolve("inicio_" + fechaHora + ".png");

            Files.copy(
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                    capturaInicio,
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Captura inicial guardada: " + capturaInicio.toAbsolutePath());

            WebElement producto = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[contains(text(),'Nokia lumia 1520')]")
                    )
            );

            producto.click();

            WebElement nombre = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".name")
                    )
            );

            System.out.println("Producto seleccionado: " + nombre.getText());

            Path capturaDetalle = carpeta.resolve("detalle_" + fechaHora + ".png");

            Files.copy(
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                    capturaDetalle,
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Captura del detalle guardada: " + capturaDetalle.toAbsolutePath());

            System.out.println("Fecha y hora: " + fechaHora);
            System.out.println("EJERCICIO 3 FINALIZADO CORRECTAMENTE.");

        } finally {
            driver.quit();
        }
    }
}
