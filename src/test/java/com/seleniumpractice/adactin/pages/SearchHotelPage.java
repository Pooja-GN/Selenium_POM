package com.seleniumpractice.adactin.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchHotelPage {
    private static final By LOCATION = By.id("location");
    private static final By HOTEL = By.id("hotels");
    private static final By ROOM_TYPE = By.id("room_type");
    private static final By ROOM_COUNT = By.id("room_nos");
    private static final By CHECK_IN = By.id("datepick_in");
    private static final By CHECK_OUT = By.id("datepick_out");
    private static final By ADULTS = By.id("adult_room");
    private static final By CHILDREN = By.id("child_room");
    private static final By SEARCH_BUTTON = By.cssSelector("input[value='Search']");
    private static final By LOGOUT_BUTTON = By.linkText("Logout");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SearchHotelPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOCATION));
    }

    public SelectHotelPage search(String location, String hotel, int roomTypeIndex,
                                  String roomCount, String checkIn, String checkOut,
                                  String adults, String children) {
        new Select(driver.findElement(LOCATION)).selectByValue(location);
        new Select(driver.findElement(HOTEL)).selectByVisibleText(hotel);
        new Select(driver.findElement(ROOM_TYPE)).selectByIndex(roomTypeIndex);
        new Select(driver.findElement(ROOM_COUNT)).selectByVisibleText(roomCount);

        driver.findElement(CHECK_IN).clear();
        driver.findElement(CHECK_IN).sendKeys(checkIn);
        driver.findElement(CHECK_OUT).clear();
        driver.findElement(CHECK_OUT).sendKeys(checkOut);

        new Select(driver.findElement(ADULTS)).selectByVisibleText(adults);
        new Select(driver.findElement(CHILDREN)).selectByVisibleText(children);
        driver.findElement(SEARCH_BUTTON).click();
        return new SelectHotelPage(driver);
    }

    public LogoutPage logout() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON)).click();
        return new LogoutPage(driver);
    }
}
