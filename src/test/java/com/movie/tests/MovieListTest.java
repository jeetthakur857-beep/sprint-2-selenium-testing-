package com.movie.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class MovieListTest extends BaseTest {

    @Test(priority = 1)
    public void verifyMovieCards() {
        List<WebElement> movies = driver.findElements(By.cssSelector(".movie-card"));
        System.out.println("Total movies displayed: " + movies.size());
        Assert.assertEquals(movies.size(), 3, "Expected 3 movie cards");
    }

    @Test(priority = 2)
    public void verifyMovieNames() {
        List<WebElement> movieNames = driver.findElements(By.cssSelector(".movie-card h3"));
        for (WebElement movie : movieNames) {
            System.out.println("Movie Name: " + movie.getText());
        }
        Assert.assertTrue(movieNames.size() > 0, "Movie names not displayed");
    }
}