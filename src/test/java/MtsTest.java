import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class MtsTest {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setupDriver(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeEach
    void openSite() {
        driver.get("https://www.mts.by/");
        try {
            WebElement cookieButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("cookie-agree")
            ));
            cookieButton.click();
        } catch (Exception ignored) {
        }
    }

    @Test
    void checkOnlinePaymentBlockTitle(){
        WebElement blockTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"pay-section\"]/div/div/div[2]/section/div/h2")));
        Assertions.assertTrue(blockTitle.isDisplayed());
        String actualTitle = blockTitle.getText();
        String expectedTitle = "Онлайн пополнение\nбез комиссии";
        Assertions.assertEquals(expectedTitle, actualTitle);
    }

    @Test
    void checkPaymentSystemLogos(){
        WebElement visa = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='Visa']")));
        Assertions.assertTrue(visa.isDisplayed());
        WebElement verifiedByVisa = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='Verified By Visa']")));
        Assertions.assertTrue(verifiedByVisa.isDisplayed());
        WebElement masterCard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='MasterCard']")));
        Assertions.assertTrue(masterCard.isDisplayed());
        WebElement masterCardSecureCode = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='MasterCard Secure Code']")));
        Assertions.assertTrue(masterCardSecureCode.isDisplayed());
        WebElement belkart = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='Белкарт']")));
        Assertions.assertTrue(belkart.isDisplayed());
    }

    @Test
    void checkMoreAboutServiceLink(){
        WebElement moreAboutServiceLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Подробнее о сервисе')]")
                )
        );
        Assertions.assertTrue(moreAboutServiceLink.isDisplayed());
        String oldUrl = driver.getCurrentUrl();
        moreAboutServiceLink.click();
        String newUrl = driver.getCurrentUrl();
        Assertions.assertNotEquals(oldUrl, newUrl);
    }

    @Test
    void checkContinueButtonForCommunicationServices(){
        WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("connection-phone")
        ));
        phoneInput.sendKeys("297777777");
        WebElement sumInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("connection-sum")
        ));
        sumInput.sendKeys("10");
        WebElement button = wait.until(elementToBeClickable(
                By.xpath("//*[@id='pay-connection']//button[contains(text(), 'Продолжить')]")
        ));
        button.click();
        Assertions.assertDoesNotThrow(() -> driver.getCurrentUrl());
    }

}
