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
    public void beforeMethod() throws InterruptedException{
        driver = new FirefoxDriver();
        driver.get("https://demo.guru99.com/test/newtours/register.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);
    }


    @Test
    public void  registerUserTest() {

        //Code untuk memasukan data user 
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

        //Validate apakah register berhasil dan membawa ke halaman register berhasi 
        String actual1 = driver.getCurrentUrl();
        String expected1 = "https://demo.guru99.com/test/newtours/register_sucess.php";
        Assert.assertEquals(actual1, expected1);

        //code apakah pesan yang muncul sesuai dengan data yang di masukan 
        String actual2 = driver.findElement(By.xpath("//b[contains(text(),' Dear ')]")).getText();;
        String expected2 = "Dear Aditya Nursyaban,";

        String actual3 = driver.findElement(By.xpath("//b[contains(text(),' Note: Your user name is ')]")).getText();;
        String expected3 = "Note: Your user name is Adit.";

        Assert.assertEquals(actual2, expected2);
        Assert.assertEquals(actual3, expected3);
    }

    @AfterMethod
  public void afterMethod() {
    driver.quit();
}
}



