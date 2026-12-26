package com.seleniumpractice.adactin.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SelectHotelPage {
    private static final By FIRST_HOTEL = By.name("radiobutton_0");
    private static final By CONTINUE_BUTTON = By.id("continue");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SelectHotelPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_HOTEL));
    }

    public BookHotelPage selectFirstHotelAndContinue() {
        driver.findElement(FIRST_HOTEL).click();
        driver.findElement(CONTINUE_BUTTON).click();
        return new BookHotelPage(driver);
    }
}
