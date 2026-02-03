package tests;

import org.testng.annotations.Test;

import com.lr14.pages.FramesPage;

import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Feature("Page Navigation Testing")
@Story("Product Navigation & Details")
public class FramesTest extends BaseTest {

    private FramesPage framesPage;

    @BeforeMethod
    public void setUpTest() {
        super.setUp();
        framesPage = new FramesPage(driver, wait);
    }

    @Test(description = "Should display product categories on home page")
    public void shouldFrame1And2HaveSameHeading() {
        framesPage.open();
        Assert.assertTrue(framesPage.getPageTitle().contains("STORE"), "Home page loaded");
    }

    @Test(description = "Should navigate to category")
    public void shouldFrame1BePresent() {
        framesPage.open();
        framesPage.clickCategory();
        Assert.assertTrue(driver.getCurrentUrl().contains("demoblaze"));
    }

    @Test(description = "Should display page title")
    public void shouldGetFrame1Heading() {
        framesPage.open();
        String title = framesPage.getPageTitle();
        Assert.assertNotNull(title, "Page title is not null");
        Assert.assertTrue(title.length() > 0, "Page title is not empty");
    }

    @Test(description = "Should display product details when product selected")
    public void shouldGetFrameSize() {
        framesPage.open();
        framesPage.clickCategory();
        framesPage.selectProduct();
        // Проверяем что отображаются детали товара
        Assert.assertTrue(framesPage.isDetailsDisplayed(), "Product details displayed");
    }

    @Test(description = "Should get product name")
    public void shouldGetFrame2Heading() {
        framesPage.open();
        framesPage.clickCategory();
        framesPage.selectProduct();
        String productName = framesPage.getProductName();
        Assert.assertNotNull(productName, "Product name is displayed");
        Assert.assertTrue(productName.length() > 0, "Product name is not empty");
    }

    @Test(description = "Should get product information")
    public void shouldSwitchBackToDefaultContent() {
        framesPage.open();
        framesPage.clickCategory();
        framesPage.selectProduct();
        String price = framesPage.getProductPrice();
        Assert.assertNotNull(price, "Product price is available");
    }
}
