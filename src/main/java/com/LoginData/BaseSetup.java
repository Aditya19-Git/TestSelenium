package com.LoginData;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseSetup {

	WebDriver driver; // now this will work as global
	public Properties prop; // now will work in all test cases (globally) to avoid hard coding

	public WebDriver initializeDriver() throws IOException {

		prop = new Properties();

		String Path = System.getProperty("user.dir") + "\\src\\test\\java\\com\\demo\\data.properties";
		// will get system path directly - no need to worry if i give this code to
		// someone

		FileInputStream fis = new FileInputStream(Path);

		prop.load(fis);

		String browsername = prop.getProperty("browser");

		if (browsername.equalsIgnoreCase("Chrome")) {

			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();

		} else if (browsername.equalsIgnoreCase("firefox")) {

			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		return driver;
	}

}
