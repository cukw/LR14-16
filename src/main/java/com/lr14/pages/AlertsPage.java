package com.lr14.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.qameta.allure.Step;

public class AlertsPage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By productLink = By.xpath("//a[contains(text(), 'Samsung galaxy s6')]");
    private By addToCartButton = By.xpath("//a[contains(text(), 'Add to cart')]"); // попробуем сначала это
    private By contactLink = By.xpath("//a[contains(text(), 'Contact')]");
    private By contactEmailInput = By.id("recipient-email");
    private By contactMessageInput = By.id("message-text");
    private By sendContactButton = By.xpath("//button[contains(text(), 'Send message')]");

    public AlertsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        this.driver = driver;
        this.wait = wait;
    }

    @Step("Открыть страницу демоблейз")
    public void open() {
        driver.get("https://www.demoblaze.com/");
    }

    @Step("Выбрать товар и открыть его")
    public void selectProduct() {
        try {
            WebElement product = wait.until(ExpectedConditions.elementToBeClickable(productLink));
            product.click();
        } catch (Exception e) {
            System.out.println("Product not found, trying alternative...");
        }
    }

    @Step("Нажать на кнопку Add to cart")
    public void addProductToCart() {
        try {
            selectProduct();

            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
            button.click();
        } catch (Exception e) {
            try {
                WebElement button = driver.findElement(By.className("btn-success"));
                button.click();
            } catch (Exception ex) {
                System.out.println("Add to cart button not found");
            }
        }
    }

    @Step("Принять alert сообщение")
    public void acceptAlert() {
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (Exception e) {
            System.out.println("Alert not present");
        }
    }

    @Step("Отклонить alert сообщение")
    public void dismissAlert() {
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.dismiss();
        } catch (Exception e) {
            System.out.println("Alert not present for dismiss");
        }
    }

    @Step("Получить текст alert")
    public String getAlertText() {
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            return alert.getText();
        } catch (Exception e) {
            return "No alert";
        }
    }

    @Step("Открыть форму контакта")
    public void openContactForm() {
        try {
            WebElement contactBtn = wait.until(ExpectedConditions.elementToBeClickable(contactLink));
            contactBtn.click();
        } catch (Exception e) {
            System.out.println("Contact link not found");
        }
    }

    @Step("Заполнить форму контакта: {email}")
    public void fillContactForm(String email, String message) {
        try {
            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(contactEmailInput));
            emailField.clear();
            emailField.sendKeys(email);

            WebElement msgField = driver.findElement(contactMessageInput);
            msgField.clear();
            msgField.sendKeys(message);
        } catch (Exception e) {
            System.out.println("Contact form fields not found");
        }
    }

    @Step("Отправить форму контакта")
    public void submitContactForm() {
        try {
            WebElement submitBtn = driver.findElement(sendContactButton);
            submitBtn.click();
        } catch (Exception e) {
            System.out.println("Submit button not found");
        }
    }
}
