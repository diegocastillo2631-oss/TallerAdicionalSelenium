
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ejercicio4 {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        Path carpeta = Paths.get("registros");
        Files.createDirectories(carpeta);

        Path archivo = carpeta.resolve("prueba_busqueda.log");

        try (BufferedWriter log = new BufferedWriter(
                new FileWriter(archivo.toFile(), true))) {

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            log.write("Inicio de prueba: " + LocalDateTime.now().format(formato));
            log.newLine();

            try {
                driver.manage().window().maximize();

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

                driver.get("https://automationexercise.com/products");

                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".features_items")
                ));

                System.out.println("Página de productos abierta.");

                log.write("Página de productos abierta");
                log.newLine();

                WebElement busqueda = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("search_product")
                        )
                );

                busqueda.sendKeys("jean");

                log.write("Término de búsqueda: jean");
                log.newLine();

                driver.findElement(By.id("submit_search")).click();

                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Searched Products')]")
                ));

                boolean hayResultados = driver.findElements(
                        By.cssSelector(".features_items .product-image-wrapper")
                ).size() > 0;

                if (hayResultados) {
                    log.write("Búsqueda realizada correctamente. Se encontraron resultados.");
                    System.out.println("Se encontraron resultados para jean.");
                } else {
                    log.write("Validación fallida. No se encontraron resultados.");
                    System.out.println("No se encontraron resultados para jean.");
                }

                log.newLine();

            } catch (Exception e) {
                log.write("Error durante la prueba: " + e.getMessage());
                log.newLine();
                System.out.println("Ocurrió un error: " + e.getMessage());

            } finally {
                log.write("Fin de prueba: " + LocalDateTime.now().format(formato));
                log.newLine();
            }

        } finally {
            driver.quit();
        }

        System.out.println("Archivo LOG guardado: " + archivo.toAbsolutePath());
        System.out.println("EJERCICIO 4 FINALIZADO.");
    }
}
