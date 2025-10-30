package com.demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestDemo {

	@Test
	
	public void Automation() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
	

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://dev.enalytix.com/login");
        //driver.get("https://omayo.blogspot.com/");
        System.out.println("Title: " + driver.getTitle());

        driver.findElement(By.id("email")).sendKeys("test100123@yopmail.com");
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("India@1");

        driver.findElement(By.xpath("//button[@class='btn btn-block btn-primary btn-lg font-weight-medium auth-form-btn email_button']")).click();
        Thread.sleep(2000);

        try {
            WebElement errormsg = driver.findElement(By.xpath("//strong[normalize-space()='These credentials do not match our records.']"));
            if (errormsg.isDisplayed()) {
                throw new ArithmeticException("Wrong input");
            }
        } catch (ArithmeticException e) {
            System.out.println("Wrong Password. Trying to login again...");
            Thread.sleep(2000);
            WebElement newPass = driver.findElement(By.id("password"));
            newPass.clear(); // clear old password before typing
            newPass.sendKeys("India@123");
            driver.findElement(By.xpath("//button[@class='btn btn-block btn-primary btn-lg font-weight-medium auth-form-btn email_button']")).click();
            Thread.sleep(2000);
            System.out.println("Login Successful");
        }

        Thread.sleep(2000);
        driver.quit();
    }
}
	
	
