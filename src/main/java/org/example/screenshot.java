package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import java.io.IOException;

import java.io.File;

public class screenshot {
    public static void main(String[] args)throws IOException {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.github.com/login");
        driver.findElement(By.id("login_field")).sendKeys("Jashvanthsai14");
        driver.findElement(By.id("password")).sendKeys("Jashvanth@14");
        driver.findElement(By.name("commit")).submit();
        TakesScreenshot ts = (TakesScreenshot) driver;
        File file = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file, new File("./screenshots/Image2.png"));
    }
}