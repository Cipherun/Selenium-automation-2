package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App 
{
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://practicetestautomation.com/practice-test-login/");

        Thread.sleep(2000);

        driver.findElement(By.id("username")).sendKeys("student");

        Thread.sleep(2000);

        driver.findElement(By.id("password")).sendKeys("Password123");

        Thread.sleep(2000);

        driver.findElement(By.id("submit")).click();

        Thread.sleep(4000);

        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}
