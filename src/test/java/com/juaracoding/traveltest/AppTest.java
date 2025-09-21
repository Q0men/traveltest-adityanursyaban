package com.juaracoding.traveltest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AppTest {
     private WebDriver driver;

    @BeforeMethod
    public void beforeMethod(){
        driver = new FirefoxDriver();
        driver.get("https://demo.guru99.com/test/newtours/register.php");
    }


    @Test
    public void  registerUserTest() {
        // WebElement firstname = driver.findElement(By.name("firstName"));
        //      firstname.sendKeys("Aditya");
        driver.findElement(By.name("firstName")).sendKeys("Aditya");
        driver.findElement(By.name("lastName")).sendKeys("Nursyaban");
        driver.findElement(By.name("phone")).sendKeys("08533706751");
        driver.findElement(By.name("userName")).sendKeys("adityanurs@mail.com");
        driver.findElement(By.name("address1")).sendKeys("Pondok Cina");
        driver.findElement(By.name("city")).sendKeys("depok");
        driver.findElement(By.name("state")).sendKeys("Jawa Barat");
        driver.findElement(By.name("postalCode")).sendKeys("29291");
        Select select = new Select(driver.findElement(By.name("country")));
        select.selectByVisibleText("INDONESIA");
        driver.findElement(By.name("email")).sendKeys("Adit");
        driver.findElement(By.name("password")).sendKeys("Aditya");
        driver.findElement(By.name("confirmPassword")).sendKeys("Aditya");
        WebElement button = driver.findElement(By.name("submit"));
        button.click();

        WebElement element1 = driver.findElement(By.xpath("//b[contains(text(),' Dear ')]"));
        String actual1 = element1.getText();
        String expected1 = "Dear Aditya Nursyaban,";

        WebElement element2 = driver.findElement(By.xpath("//b[contains(text(),' Note: Your user name is ')]"));
        String actual2 = element2.getText();
        String expected2 = "Note: Your user name is Adit.";

        Assert.assertTrue(actual1.contains(expected1));
        Assert.assertTrue(actual2.contains(expected2));
    }

    @AfterMethod
  public void afterMethod() {
    driver.quit();
}
}



