package com.seleniumpractice.adactin.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BookHotelPage {
    private static final By FIRST_NAME = By.id("first_name");
    private static final By LAST_NAME = By.id("last_name");
    private static final By ADDRESS = By.className("txtarea");
    private static final By CARD_NUMBER = By.id("cc_num");
    private static final By CARD_TYPE = By.id("cc_type");
    private static final By EXPIRY_MONTH = By.id("cc_exp_month");
    private static final By EXPIRY_YEAR = By.id("cc_exp_year");
    private static final By CVV = By.id("cc_cvv");
    private static final By BOOK_NOW_BUTTON = By.id("book_now");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public BookHotelPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME));
    }

    public BookingConfirmationPage book(String firstName, String lastName, String address,
                                        String cardNumber, String cardType, String expiryMonth,
                                        String expiryYear, String cvv) 
    {
        driver.findElement(FIRST_NAME).sendKeys(firstName);
        driver.findElement(LAST_NAME).sendKeys(lastName);
        driver.findElement(ADDRESS).sendKeys(address);
        driver.findElement(CARD_NUMBER).sendKeys(cardNumber);
        new Select(driver.findElement(CARD_TYPE)).selectByVisibleText(cardType);
        new Select(driver.findElement(EXPIRY_MONTH)).selectByVisibleText(expiryMonth);
        new Select(driver.findElement(EXPIRY_YEAR)).selectByVisibleText(expiryYear);
        driver.findElement(CVV).sendKeys(cvv);
        driver.findElement(BOOK_NOW_BUTTON).click();
        return new BookingConfirmationPage(driver);
    }
}
