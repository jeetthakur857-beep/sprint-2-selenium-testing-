package com.movie.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingFormTest extends BaseTest {

    @Test(priority = 1)
    public void enterCustomerDetails() {
        WebElement name = driver.findElement(By.cssSelector("input[name='name']"));
        WebElement email = driver.findElement(By.cssSelector("input[name='email']"));
        WebElement phone = driver.findElement(By.cssSelector("input[name='phone']"));

        name.sendKeys("Rahul Sharma");
        email.sendKeys("rahul@gmail.com");
        phone.sendKeys("9876543210");

        Assert.assertEquals(name.getAttribute("value"), "Rahul Sharma");
        Assert.assertEquals(email.getAttribute("value"), "rahul@gmail.com");
        Assert.assertEquals(phone.getAttribute("value"), "9876543210");
        System.out.println("Customer details verified");
    }

    @Test(priority = 2)
    public void verifyEmptyMandatoryFields() {
        // check empty form submit
        driver.findElement(By.id("bookBtn")).click();

        String actualMsg = driver.findElement(By.id("bookingMsg")).getText();
        Assert.assertEquals(actualMsg, "Please fill all mandatory fields",
                "Bug Found: Booking confirmed even with empty fields");
    }

    @Test(priority = 3)
    public void verifyPromoCodeDiscount() {
        // check SAVE50 promo discount
        driver.findElement(By.cssSelector(".movie-card button")).click();
        new Select(driver.findElement(By.id("seats"))).selectByValue("2");
        driver.findElement(By.id("promo")).sendKeys("SAVE50");
        driver.findElement(By.id("calcBtn")).click();

        String actualTotal = driver.findElement(By.id("totalPrice")).getText();
        Assert.assertEquals(actualTotal, "350",
                "Bug Found: Promo code SAVE50 did not deduct Rs. 50");
    }
}