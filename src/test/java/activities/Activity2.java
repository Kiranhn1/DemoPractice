package activities;

import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Activity2 {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriver driver = new FirefoxDriver();
		
		driver.get(" https://training-support.net/webelements/login-form/");
		
		System.out.println("Title of the webpage: "+ driver.getTitle());
		
		WebElement username= driver.findElement(By.id("username"));
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File sec = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("Kiranss.png");
		FileUtils.copyFile(sec, dest);
		
		File sc= username.getScreenshotAs(OutputType.FILE);
		File des = new File("jay.png");
		FileUtils.copyFile(sc, des);
		
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}
