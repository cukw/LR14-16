package tests;

import org.testng.annotations.Test;

import com.lr14.pages.AlertsPage;

import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Feature("Alert & Modal Testing")
@Story("E-commerce Interactions")
public class AlertsTest extends BaseTest {

    private AlertsPage alertsPage;

    @BeforeMethod
    public void setUpTest() {
        super.setUp();
        alertsPage = new AlertsPage(driver, wait);
    }

    @Test(description = "Should accept confirmation")
    public void shouldAcceptConfirm() {
        alertsPage.open();
        alertsPage.addProductToCart();
        alertsPage.acceptAlert();
        Assert.assertTrue(driver.getCurrentUrl().contains("demoblaze"));
    }

    @Test(description = "Should handle prompt with text")
    public void shouldAcceptPromptWithText() {
        alertsPage.open();
        alertsPage.openContactForm();
        alertsPage.fillContactForm("test@example.com", "Test message");
        alertsPage.submitContactForm();
    }

    @Test(description = "Should handle prompt with numbers")
    public void shouldAcceptPromptWithNumbers() {
        alertsPage.open();
        alertsPage.openContactForm();
        alertsPage.fillContactForm("123@test.com", "12345");
        alertsPage.submitContactForm();
    }

    @Test(description = "Should accept simple alert")
    public void shouldAcceptSimpleAlert() {
        alertsPage.open();
        alertsPage.addProductToCart();
        String alertText = alertsPage.getAlertText();
        alertsPage.acceptAlert();
        Assert.assertNotNull(alertText, "Alert text received");
    }

    @Test(description = "Should dismiss prompt")
    public void shouldDismissPrompt() {
        alertsPage.open();
        alertsPage.addProductToCart();
        alertsPage.dismissAlert();
        Assert.assertTrue(driver.getCurrentUrl().contains("demoblaze"));
    }

    @Test(description = "Should handle special characters in alert")
    public void shouldHandleSpecialCharactersInAlert() {
        alertsPage.open();
        alertsPage.openContactForm();
        alertsPage.fillContactForm("test+tag@example.com", "Message with special chars: !@#$%");
        alertsPage.submitContactForm();
    }
}
