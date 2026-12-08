package pages;

import models.RespuestaForm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Seccion5CierrePage extends BaseFormPage {

    public Seccion5CierrePage(WebDriver driver) {
        super(driver, By.xpath("//*[contains(text(), 'Cierre / validación de interés real')]"));
    }

    public boolean llenarYEnviar(RespuestaForm r) {
    isPageDisplayed();
    selectRadio("prueba piloto", r.p13_prueba_piloto);
    clickButton("Submit");

    By confirmacion = By.xpath("//*[contains(text(), 'Your response has been recorded') or contains(text(), 'Se registró tu respuesta')]");
    return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmacion)).isDisplayed();
}
    }

