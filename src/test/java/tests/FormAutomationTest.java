package tests;

import models.RespuestaForm;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.Seccion1DatosPage;
import utils.JsonReader;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FormAutomationTest {

    private static final String FORM_URL = "https://forms.gle/7C7h6y44mfDXcj1K8";
    private static final String JSON_PATH = "src/test/resources/respuestas_simuladas.json";

    public static void main(String[] args) throws Exception {
        List<RespuestaForm> respuestas = JsonReader.cargarRespuestas(JSON_PATH);
        Random random = new Random();

        int exitosos = 0;
        List<Integer> fallidos = new ArrayList<>();

        for (RespuestaForm r : respuestas) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--incognito");

            WebDriver driver = new ChromeDriver(options);

            try {
                driver.manage().window().maximize();
                driver.get(FORM_URL);

                boolean enviado = new Seccion1DatosPage(driver)
                        .llenarYContinuar(r)
                        .llenarYContinuar(r)
                        .llenarYContinuar(r)
                        .llenarYContinuar(r)
                        .llenarYEnviar(r);

                if (enviado) {
                    exitosos++;
                    System.out.println("Registro #" + r.id + " enviado correctamente (" + exitosos + "/" + respuestas.size() + ").");
                }

                // Pausa aleatoria entre 2 y 5 segundos antes del siguiente envío
                Thread.sleep(2000 + random.nextInt(3000));
            } catch (Exception e) {
                fallidos.add(r.id);
                System.err.println("Fallo en registro #" + r.id + ": " + e.getMessage());
            } finally {
                driver.quit();
            }
        }

        System.out.println("----------------------------------------");
        System.out.println("Proceso terminado. Exitosos: " + exitosos + "/" + respuestas.size());
        System.out.println("IDs fallidos: " + fallidos);
    }
}