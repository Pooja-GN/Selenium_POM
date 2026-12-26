package com.seleniumpractice.adactin.tests;

import com.seleniumpractice.adactin.pages.BookHotelPage;
import com.seleniumpractice.adactin.pages.BookingConfirmationPage;
import com.seleniumpractice.adactin.pages.LoginPage;
import com.seleniumpractice.adactin.pages.LogoutPage;
import com.seleniumpractice.adactin.pages.SearchHotelPage;
import com.seleniumpractice.adactin.pages.SelectHotelPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;

public class AdactinBookingTest extends BaseTest {
    private static final String USERNAME = "flmtesting2026";
    private static final String PASSWORD = "12345678";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Test
    public void userCanBookHotel() {
        LoginPage loginPage = new LoginPage(driver).open();
        SearchHotelPage searchPage = loginPage.login(USERNAME, PASSWORD);

        LocalDate checkInDate = LocalDate.now().plusDays(7);
        String checkIn = checkInDate.format(DATE_FORMAT);
        String checkOut = checkInDate.plusDays(1).format(DATE_FORMAT);
        SelectHotelPage selectHotelPage = searchPage.search(
                "Melbourne", "Hotel Sunshine", 2, "1 - One",
                checkIn, checkOut, "2 - Two", "1 - One");

        BookHotelPage bookHotelPage = selectHotelPage.selectFirstHotelAndContinue();
        BookingConfirmationPage confirmationPage = bookHotelPage.book(
                "Pooja", "GN", "Bangalore", "1234567891234560",
                "VISA", "August", Integer.toString(Year.now().plusYears(1).getValue()), "123");

        String orderNumber = confirmationPage.getOrderNumber();
        Assert.assertNotNull(orderNumber, "The booking confirmation should contain an order number.");
        Assert.assertFalse(orderNumber.isBlank(),
                "A booking confirmation should contain an order number.");

        LogoutPage logoutPage = confirmationPage.logout();
        Assert.assertTrue(logoutPage.isDisplayed(),
                "The logout confirmation should be displayed.");
    }

    @Test
    public void userCanLogOutAfterLogin() {
        SearchHotelPage searchPage = new LoginPage(driver)
                .open()
                .login(USERNAME, PASSWORD);

        LogoutPage logoutPage = searchPage.logout();
        Assert.assertTrue(logoutPage.isDisplayed(),
                "The logout confirmation should be displayed.");
    }
}
