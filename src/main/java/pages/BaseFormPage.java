package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BaseFormPage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private final By uniqueElement;

    public BaseFormPage(WebDriver driver, By uniqueElement) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.uniqueElement = uniqueElement;
    }

    public boolean isPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(uniqueElement)).isDisplayed();
    }

    protected WebElement getQuestionCard(String questionText) {
        String xpath = String.format("//div[@role='listitem' and .//*[contains(text(), '%s')]]", questionText);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
    }

    protected void selectRadio(String question, String option) {
        WebElement card = getQuestionCard(question);
        WebElement radio = card.findElement(By.xpath(String.format(".//div[@role='radio' and @data-value='%s']", option)));
        clickAndVerifyChecked(radio);
    }

    protected void selectRadioWithOther(String question, String option, String otherText) {
        WebElement card = getQuestionCard(question);
        if ("Other:".equals(option)) {
            WebElement otherRadio = card.findElement(By.xpath(".//div[@role='radio' and @data-value='__other_option__']"));
            clickAndVerifyChecked(otherRadio);
            WebElement otherInput = card.findElement(By.xpath(".//input[@type='text']"));
            otherInput.sendKeys(otherText);
        } else {
            selectRadio(question, option);
        }
    }

    protected void selectCheckboxes(String question, List<String> options, String otherText) {
        WebElement card = getQuestionCard(question);
        for (String op : options) {
            if ("Other:".equals(op)) {
                WebElement otherCheck = card.findElement(By.xpath(".//div[@role='checkbox' and @data-answer-value='__other_option__']"));
                clickAndVerifyChecked(otherCheck);
                WebElement otherInput = card.findElement(By.xpath(".//input[@type='text']"));
                otherInput.sendKeys(otherText);
            } else {
                WebElement check = card.findElement(By.xpath(String.format(".//div[@role='checkbox' and @data-answer-value='%s']", op)));
                clickAndVerifyChecked(check);
            }
        }
    }

    protected void selectScale(String question, int value) {
        WebElement card = getQuestionCard(question);
        WebElement point = card.findElement(By.xpath(String.format(".//div[@role='radio' and @data-value='%d']", value)));
        clickAndVerifyChecked(point);
    }

    protected void typeText(String question, String text) {
        WebElement card = getQuestionCard(question);
        WebElement input = card.findElement(By.xpath(".//input[@type='text'] | .//textarea"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", input);
        wait.until(ExpectedConditions.elementToBeClickable(input));
        input.sendKeys(text);
    }

    protected void clickButton(String buttonText) {
        String altText = buttonText.equals("Next") ? "Siguiente" :
                         buttonText.equals("Submit") ? "Enviar" : buttonText;

        String xpath = String.format(
                "//div[@role='button'][.//span[normalize-space()='%s' or normalize-space()='%s']]",
                buttonText, altText
        );
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", btn);
        btn.click();
    }

    // Hace clic y espera a que Google Forms confirme aria-checked="true"; si lo ignora, reintenta
    private void clickAndVerifyChecked(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element));

        for (int intento = 0; intento < 3; intento++) {
            if ("true".equals(element.getDomAttribute("aria-checked"))) {
                return;
            }
            if (intento == 0) {
                element.click();
            } else {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            }
            try {
                new WebDriverWait(driver, Duration.ofSeconds(2))
                        .until(ExpectedConditions.attributeToBe(element, "aria-checked", "true"));
                return;
            } catch (Exception ignored) {
                // Reintenta si Google Forms no registró el clic en la transición
            }
        }
    }
}