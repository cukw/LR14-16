package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;

public final class AllureAttachments {

    private AllureAttachments() {
    }

    public static void screenshot(WebDriver driver, String name) {
        byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment(name, new ByteArrayInputStream(bytes));
    }

    public static void pageSource(WebDriver driver, String name) {
        String source = driver.getPageSource();
        Allure.addAttachment(name, "text/html", source, ".html");
    }

    public static void text(String name, String content) {
        Allure.addAttachment(name, "text/plain", content, ".txt");
    }
}
