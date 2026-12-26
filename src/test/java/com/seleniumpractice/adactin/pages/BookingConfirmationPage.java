package com.seleniumpractice.adactin.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BookingConfirmationPage {
    private static final By ORDER_NUMBER = By.id("order_no");
    private static final By LOGOUT_BUTTON = By.linkText("Logout");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public BookingConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ORDER_NUMBER));
    }

    public String getOrderNumber() {
        return driver.findElement(ORDER_NUMBER).getAttribute("value");
    }

    public LogoutPage logout() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON)).click();
        return new LogoutPage(driver);
    }
}
