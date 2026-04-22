package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;
    // locators
    private final By loginBtn = By.xpath("//a[contains(text(),'تسجيل الدخول')]");
    private final By emailInput = By.id("email");
    private final By passwordInput = By.id("password");
    private final By submitBtn = By.xpath("//button[contains(text(),'تسجيل الدخول')]");
    private final By errorMsg = By.xpath("//p[contains(text(),'لم يتم العثور على حساب نشط')]");
    private final By errorEmptyEmailMsg = By.xpath("//p[contains(text(),'البريد الإلكتروني مطلوب')]");
    private final By errorEmptyPasswordMsg = By.xpath("//p[contains(text(),'كلمة المرور مطلوبة')]");
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    // Open Login Page
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    // Wait for login page URL
    public boolean isOnLoginPage() {
        wait.until(ExpectedConditions.urlContains("/auth/login"));
        return driver.getCurrentUrl().contains("/auth/login");
    }

    // Enter Email
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
    }

    // Enter Password
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
    }

    // Click Login Button
    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
    }

    // Get Error Message
    public String getErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMsg)
        ).getText();
    }

    // Assertion helper
    public boolean isErrorMessageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMsg)
        ).isDisplayed();
    }
    // Email required message
    public boolean isEmailRequiredMessageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorEmptyEmailMsg)
        ).isDisplayed();
    }
    // Password required message
    public boolean isPasswordRequiredMessageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorEmptyPasswordMsg)
        ).isDisplayed();
    }
}