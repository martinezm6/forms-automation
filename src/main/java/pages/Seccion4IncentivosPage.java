package pages;

import models.RespuestaForm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Seccion4IncentivosPage extends BaseFormPage {

    public Seccion4IncentivosPage(WebDriver driver) {
        super(driver, By.xpath("//*[contains(text(), 'Incentivos y diseño del producto')]"));
    }

    public Seccion5CierrePage llenarYContinuar(RespuestaForm r) {
        isPageDisplayed();
        selectCheckboxes("tipo de recompensas", r.p10_recompensas, null);
        selectRadioWithOther("función o característica", r.p11_funcion_valiosa, r.p11_other);

        if (r.p12_mejoras != null && !r.p12_mejoras.isEmpty()) {
            typeText("mejorarías o agregarías", r.p12_mejoras);
        }

        clickButton("Next");
        return new Seccion5CierrePage(driver);
    }
}
