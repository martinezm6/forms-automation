package pages;

import models.RespuestaForm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Seccion2HabitosPage extends BaseFormPage {

    public Seccion2HabitosPage(WebDriver driver) {
        super(driver, By.xpath("//*[contains(text(), 'Hábitos actuales y puntos de dolor')]"));
    }

    public Seccion3EvaluacionPage llenarYContinuar(RespuestaForm r) {
        isPageDisplayed();
        selectScale("frecuente separas", r.p4_frecuencia_separacion);
        selectCheckboxes("dificulta tirar o separar", r.p5_dificultades, r.p5_other);
        clickButton("Next");
        return new Seccion3EvaluacionPage(driver);
    }
}
