package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class credintials {
    public static void main(String[] args){
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.github.com/login");
        driver.findElement(By.id("login_field")).sendKeys("2300090376@kluniversity.in");
        driver.findElement(By.id("password")).sendKeys("Jashvanth@14");
        driver.findElement(By.name("commit")).submit();

    }
}