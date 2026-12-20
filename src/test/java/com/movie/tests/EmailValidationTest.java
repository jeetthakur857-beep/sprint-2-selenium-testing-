package com.movie.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class EmailValidationTest extends BaseTest {

    @DataProvider(name = "emailData")
    public Object[][] getEmailData() {
        return new Object[][] {
            {"rahul@gmail.com"},
            {"priya@yahoo.com"}
        };
    }

    @Test(dataProvider = "emailData")
    public void emailDataTest(String email) {
        System.out.println("Testing email: " + email);
        WebElement emailBox = driver.findElement(By.id("custEmail"));
        emailBox.sendKeys(email);

        Assert.assertEquals(emailBox.getAttribute("value"), email);
    }
}