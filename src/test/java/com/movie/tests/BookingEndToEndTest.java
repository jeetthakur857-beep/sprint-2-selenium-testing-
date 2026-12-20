package com.movie.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class BookingEndToEndTest extends BaseTest {

    @Test
    public void completeBookingFlow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Wait for movie section and select a movie
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("movies")));
        driver.findElement(By.cssSelector(".movie-card button")).click();

        // 2. Enter customer details and seats
        driver.findElement(By.id("custName")).sendKeys("Amit Verma");
        driver.findElement(By.id("custEmail")).sendKeys("amit@gmail.com");
        driver.findElement(By.id("custPhone")).sendKeys("9876543210");
        new Select(driver.findElement(By.id("seats"))).selectByValue("2");

        // 3. Submit booking and verify confirmation
        driver.findElement(By.id("bookBtn")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("bookingMsg")));

        String confirmation = driver.findElement(By.id("bookingMsg")).getText();
        Assert.assertEquals(confirmation, "Booking Confirmed!");
        System.out.println("End-to-End booking flow completed");
    }
}