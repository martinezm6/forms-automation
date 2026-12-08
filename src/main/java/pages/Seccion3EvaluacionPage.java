package pages;

import models.RespuestaForm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Seccion3EvaluacionPage extends BaseFormPage {

    public Seccion3EvaluacionPage(WebDriver driver) {
        super(driver, By.xpath("//*[contains(text(), 'Evaluación del bote y de la app')]"));
    }

    public Seccion4IncentivosPage llenarYContinuar(RespuestaForm r) {
        isPageDisplayed();
        selectScale("probable es que lo usarías", r.p6_probabilidad_bote);
        selectScale("probable es que la descargarías", r.p7_probabilidad_app);
        selectScale("uses el bote Y la app juntos", r.p8_probabilidad_ambos);

        if (r.p9_razon_no_uso != null && !r.p9_razon_no_uso.isEmpty()) {
            selectRadio("decidieras NO usar el sistema", r.p9_razon_no_uso);
        }

        clickButton("Next");
        return new Seccion4IncentivosPage(driver);
    }
}
