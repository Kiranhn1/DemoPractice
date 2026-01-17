package activities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Activity3 {
	
	    public static void main(String[] args) throws IOException {
	        // Initialize the Firefox driver
	        WebDriver driver = new FirefoxDriver();

	        // Open the page
	        driver.get("https://training-support.net/webelements/login-form");
	        // Print the title of the page
	        System.out.println("Home page title: " + driver.getTitle());

	        // Find the username field and enter the username
	        driver.findElement(By.xpath("//input[@id='username']")).sendKeys("admin");
	        // Find the password field and enter the password
	        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("password");
	        // Find the login button and click it
	        driver.findElement(By.xpath("//button[text()='Submit']")).click();

	        // Print the confirmation message
	       // String message = driver.findElement(By.xpath("//h1[contains(text(), 'Success')]")).getText();
	       // System.out.println(message);

	        // Close the browser
	        
	        FileInputStream exl = new FileInputStream("C://Users/KiranNageshwar/Downloads/excel.xlsx");
	        Workbook wb= new XSSFWorkbook(exl);
	        Sheet sht = wb.getSheet("Sheet1");
	        DataFormatter formatter = new DataFormatter();
	        
	        int rows = sht.getPhysicalNumberOfRows();
	        System.out.println(rows);
	        
	        for(int i =0; i<rows; i++) {
	        	Row rw = sht.getRow(i);
	        	if (rw == null) continue;
	        	String usr = formatter.formatCellValue(rw.getCell(0));
	            String pass = formatter.formatCellValue(rw.getCell(1));
	        	System.out.println(usr + "  |  " + pass );
	        	
	        }
	        wb.close();
	        exl.close();
	        
	        driver.quit();
	    }
	}


