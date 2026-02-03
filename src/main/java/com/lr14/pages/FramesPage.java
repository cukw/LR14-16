package com.lr14.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.qameta.allure.Step;

public class FramesPage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Исправлены селекторы для demoblaze.com
    private By categoryLink = By.xpath("//a[contains(text(), 'Phones')]");
    private By firstProduct = By.xpath("//a[contains(text(), 'Samsung galaxy s6')]");
    private By productName = By.xpath("//h2[@class='name']");
    private By productPrice = By.xpath("//h3[@class='price-container']");
    private By productDescription = By.id("more-information");

    public FramesPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        this.driver = driver;
        this.wait = wait;
    }

    @Step("Открыть страницу демоблейз")
    public void open() {
        driver.get("https://www.demoblaze.com/");
    }

    @Step("Кликнуть на категорию Phones")
    public void clickCategory() {
        WebElement category = wait.until(ExpectedConditions.elementToBeClickable(categoryLink));
        category.click();
    }

    @Step("Выбрать первый товар")
    public void selectProduct() {
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
        product.click();
    }

    @Step("Проверить видимость названия товара")
    public boolean isDetailsDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Получить название товара")
    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    @Step("Получить цену товара")
    public String getProductPrice() {
        try {
            return driver.findElement(productPrice).getText();
        } catch (Exception e) {
            return "Price not found";
        }
    }

    @Step("Получить заголовок страницы")
    public String getPageTitle() {
        return driver.getTitle();
    }

    @Step("Получить текущий URL")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Проверить видимость элемента по ID: {elementId}")
    public boolean isElementVisible(String elementId) {
        try {
            return driver.findElement(By.id(elementId)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
