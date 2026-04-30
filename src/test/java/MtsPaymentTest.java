import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import pages.MtsPaymentPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class MtsPaymentTest {
    private static WebDriver driver;
    private static WebDriverWait wait;
    private MtsPaymentPage mtsPage;

    @BeforeAll
    public static void setupDriver(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterAll
    public static void tearDown() {
        driver.quit();
    }

    @BeforeEach
    void openSite(){
        driver.get("https://www.mts.by/");
        mtsPage = new MtsPaymentPage(driver, wait);
        mtsPage.acceptCookies();
    }

    @Test
    void checkOnlinePaymentBlockTitle() {
        String expectedTitle = "Онлайн пополнение\nбез комиссии";
        String actualTitle = mtsPage.getBlockTitleText();
        Assertions.assertEquals(expectedTitle, actualTitle);
    }
    @Test
    void checkPaymentSystemLogos() {
        Assertions.assertTrue(mtsPage.isPaymentSystemLogoDisplayed("Visa"));
        Assertions.assertTrue(mtsPage.isPaymentSystemLogoDisplayed("Verified By Visa"));
        Assertions.assertTrue(mtsPage.isPaymentSystemLogoDisplayed("MasterCard"));
        Assertions.assertTrue(mtsPage.isPaymentSystemLogoDisplayed("MasterCard Secure Code"));
        Assertions.assertTrue(mtsPage.isPaymentSystemLogoDisplayed("Белкарт"));
    }
    @Test
    void checkMoreAboutServiceLink() {
        String oldUrl = driver.getCurrentUrl();
        mtsPage.clickMoreAboutServiceLink();
        String newUrl = driver.getCurrentUrl();
        Assertions.assertNotEquals(oldUrl, newUrl);
    }
    @Test
    void checkContinueButtonForCommunicationServices(){
        mtsPage
                .enterPhoneNumber("297777777")
                .enterSum("10")
                .clickContinueButton()
                .switchToPaymentFrame();

        Assertions.assertTrue(mtsPage.isTextPresentInPaymentFrame("10.00 BYN"));
        Assertions.assertTrue(mtsPage.isTextPresentInPaymentFrame("375297777777"));
        Assertions.assertTrue(mtsPage.isTextPresentInPaymentFrame("Номер карты"));
        Assertions.assertTrue(mtsPage.isTextPresentInPaymentFrame("CVC"));
        Assertions.assertTrue(mtsPage.isPaymentFrameIconDisplayed("mastercard"));
        Assertions.assertTrue(mtsPage.isPaymentFrameIconDisplayed("visa"));
        Assertions.assertTrue(mtsPage.isPaymentFrameIconDisplayed("belkart"));
        Assertions.assertTrue(mtsPage.isPaymentFrameIconDisplayed("mir"));
    }
    @Test
    void checkEmptyFieldsForDifferentPaymentTypes() {
        mtsPage
                .openPaymentTypeDropdown()
                .selectPaymentType("Услуги связи");

        Assertions.assertEquals("Номер телефона", mtsPage.getInputPlaceholderById("connection-phone"));
        Assertions.assertEquals("Сумма", mtsPage.getInputPlaceholderById("connection-sum"));
        mtsPage
                .openPaymentTypeDropdown()
                .selectPaymentType("Домашний интернет");
        Assertions.assertEquals("Номер абонента", mtsPage.getInputPlaceholderById("internet-phone"));
        Assertions.assertEquals("Сумма", mtsPage.getInputPlaceholderById("internet-sum"));
        mtsPage
                .openPaymentTypeDropdown()
                .selectPaymentType("Рассрочка");
        Assertions.assertEquals("Номер счета на 44", mtsPage.getInputPlaceholderById("score-instalment"));
        Assertions.assertEquals("Сумма", mtsPage.getInputPlaceholderById("instalment-sum"));
        mtsPage
                .openPaymentTypeDropdown()
                .selectPaymentType("Задолженность");
        Assertions.assertEquals("Номер счета на 2073", mtsPage.getInputPlaceholderById("score-arrears"));
        Assertions.assertEquals("Сумма", mtsPage.getInputPlaceholderById("arrears-sum"));
    }
}
