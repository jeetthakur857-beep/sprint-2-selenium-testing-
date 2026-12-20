package com.movie.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyTitle() {
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
        Assert.assertTrue(title.toLowerCase().contains("cinebook"), "Incorrect page title");
    }

    @Test(priority = 2)
    public void verifySectionsDisplayed() {
        boolean moviesVisible = driver.findElement(By.id("movies")).isDisplayed();
        boolean bookingVisible = driver.findElement(By.id("booking")).isDisplayed();
        Assert.assertTrue(moviesVisible && bookingVisible, "Main sections not displayed");
        System.out.println("Movies and Booking sections verified");
    }
}