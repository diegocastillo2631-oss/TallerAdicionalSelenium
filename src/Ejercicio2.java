
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ejercicio2 {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            Path carpeta = Paths.get("capturas_componentes");
            Files.createDirectories(carpeta);

            driver.get("https://automationexercise.com/products");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".features_items")
            ));

            System.out.println("Página de productos abierta.");

            WebElement tarjeta = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".features_items .product-image-wrapper")
                    )
            );

            Path capturaTarjeta = carpeta.resolve("tarjeta_producto.png");

            Files.copy(
                    tarjeta.getScreenshotAs(OutputType.FILE).toPath(),
                    capturaTarjeta,
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Tarjeta guardada: " + capturaTarjeta.toAbsolutePath());

            WebElement busqueda = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("search_product")
                    )
            );

            Path capturaBusqueda = carpeta.resolve("campo_busqueda.png");

            Files.copy(
                    busqueda.getScreenshotAs(OutputType.FILE).toPath(),
                    capturaBusqueda,
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Campo de búsqueda guardado: " + capturaBusqueda.toAbsolutePath());

            if (Files.exists(capturaTarjeta) && Files.exists(capturaBusqueda)) {
                System.out.println("Las dos capturas se generaron correctamente.");
            } else {
                System.out.println("No se encontraron todas las capturas.");
            }

            System.out.println("EJERCICIO 2 FINALIZADO CORRECTAMENTE.");

        } finally {
            driver.quit();
        }
    }
}
