
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

public class Ejercicio1 {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            Path carpeta = Paths.get("evidencias_consulta");
            Files.createDirectories(carpeta);

            driver.get("https://www.demoblaze.com/");

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Phones")
            )).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("#tbodyid .card")
            ));

            System.out.println("Categoría Phones seleccionada.");

            Path catalogo = carpeta.resolve("01_catalogo.png");

            Files.copy(
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                    catalogo,
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Catálogo guardado: " + catalogo.toAbsolutePath());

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

            Path detalle = carpeta.resolve("02_detalle.png");

            Files.copy(
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                    detalle,
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Detalle guardado: " + detalle.toAbsolutePath());

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Add to cart")
            )).click();

            try {
                WebDriverWait esperaAlerta = new WebDriverWait(driver, Duration.ofSeconds(5));
                esperaAlerta.until(ExpectedConditions.alertIsPresent());
                driver.switchTo().alert().accept();
                System.out.println("Alerta aceptada.");
            } catch (TimeoutException e) {
                System.out.println("No apareció ninguna alerta.");
            }

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("cartur")
            )).click();

            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                    By.cssSelector("#tbodyid tr"), 0
            ));

            Path carrito = carpeta.resolve("03_carrito.png");

            Files.copy(
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                    carrito,
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Carrito guardado: " + carrito.toAbsolutePath());

            System.out.println("EJERCICIO 1 FINALIZADO CORRECTAMENTE.");

        } finally {
            driver.quit();
        }
    }
}
