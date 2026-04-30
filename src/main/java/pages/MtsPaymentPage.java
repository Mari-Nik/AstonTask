package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class MtsPaymentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public MtsPaymentPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public MtsPaymentPage acceptCookies() {
        try {
            WebElement cookieButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("cookie-agree")
            ));
            cookieButton.click();
        } catch (Exception ignored) {
        }

        return this;
    }

    public String getBlockTitleText() {
        WebElement blockTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"pay-section\"]/div/div/div[2]/section/div/h2")));
        String actualTitle = blockTitle.getText();
        return actualTitle;
    }
    public boolean isPaymentSystemLogoDisplayed(String logoName) {
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='" + logoName + "']")));
        return logo.isDisplayed();
    }
    public boolean isMoreAboutServiceLinkDisplayed(){
        WebElement moreAboutServiceLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Подробнее о сервисе')]")
                )
        );
        return moreAboutServiceLink.isDisplayed();
    }
    public MtsPaymentPage clickMoreAboutServiceLink(){
        WebElement moreAboutServiceLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Подробнее о сервисе')]")
                )
        );
        moreAboutServiceLink.click();
        return this;
    }
    public MtsPaymentPage enterPhoneNumber(String phone) {
        WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("connection-phone")
        ));
        phoneInput.sendKeys(phone);
        return this;
    }

    public MtsPaymentPage enterSum(String sum) {
        WebElement sumInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("connection-sum")
        ));
        sumInput.sendKeys(sum);
        return this;
    }

    public MtsPaymentPage clickContinueButton() {
        WebElement button = wait.until(elementToBeClickable(
                By.xpath("//*[@id='pay-connection']//button[contains(text(), 'Продолжить')]")
        ));
        button.click();
        return this;
    }
    public MtsPaymentPage openPaymentTypeDropdown() {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='pay-section']//button[contains(@class,'select__header')]")
        ));
        dropdown.click();
        return this;
    }
    public MtsPaymentPage selectPaymentType(String type) {
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='pay-section']//li[contains(normalize-space(), '" + type + "')]")
        ));
        option.click();
        return this;
    }
    public String getInputPlaceholderById(String id) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id(id)
        ));
        return input.getAttribute("placeholder");
    }
    public boolean isPaymentAmountDisplayed(String amount) {
        WebElement amountElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(., '" + amount + "')]")
        ));
        return amountElement.isDisplayed();
    }
    public boolean isPaymentPhoneDisplayed(String phone) {
        WebElement phoneElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(., '" + phone + "')]")
        ));
        return phoneElement.isDisplayed();
    }
    public MtsPaymentPage switchToPaymentFrame() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(1));
        return this;
    }
    public boolean isTextPresentInPaymentFrame(String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("body"),
                text
        ));
    }
    public boolean isPaymentFrameIconDisplayed(String iconName) {
        WebElement icon = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//img[contains(@src, '" + iconName.toLowerCase() + "')]")
        ));
        return icon.isDisplayed();
    }
}
