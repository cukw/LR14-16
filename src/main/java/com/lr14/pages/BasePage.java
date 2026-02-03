package com.lr14.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.qameta.allure.Step;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    @Step("Найти элемент с ожиданием видимости")
    protected WebElement el(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @Step("Кликнуть на элемент {locator}")
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    @Step("Ввести текст '{text}' в поле {locator}")
    protected void type(By locator, String text) {
        WebElement element = el(locator);
        element.clear();
        element.sendKeys(text);
    }

    @Step("Ввести текст без очистки: '{text}' в {locator}")
    protected void typeWithoutClear(By locator, String text) {
        el(locator).sendKeys(text);
    }

    @Step("Получить текст элемента {locator}")
    protected String getText(By locator) {
        return el(locator).getText();
    }

    @Step("Получить атрибут '{attributeName}' элемента {locator}")
    protected String getAttribute(By locator, String attributeName) {
        return el(locator).getAttribute(attributeName);
    }

    @Step("Проверить видимость элемента {locator}")
    protected boolean isVisible(By locator) {
        try {
            return el(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Дождаться присутствия элемента {locator}")
    protected WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    @Step("Дождаться исчезновения элемента {locator}")
    protected void waitForInvisibility(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
}
