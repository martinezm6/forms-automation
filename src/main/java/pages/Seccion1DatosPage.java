package pages;

import models.RespuestaForm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Seccion1DatosPage extends BaseFormPage {

    public Seccion1DatosPage(WebDriver driver) {
        super(driver, By.xpath("//*[contains(text(), 'Edad')]"));
    }

    public Seccion2HabitosPage llenarYContinuar(RespuestaForm r) {
        isPageDisplayed();
        selectRadio("Edad", r.p1_edad);
        typeText("Ocupación actual", r.p2_ocupacion);
        selectRadio("pasas más tiempo entre semana", r.p3_lugar_tiempo);
        clickButton("Next");
        return new Seccion2HabitosPage(driver);
    }
}
