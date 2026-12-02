package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver d=new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
		
		WebDriverWait w=new WebDriverWait(d, Duration.ofMinutes(1));
		
		//WEB
		//WAITS ARE OF THREE TYPES
		//1.IMPLICIT WAIT
		//EXPLICIT WAIT-THREAD.SLEEP(200)
		//FLUENT WAIT
		
		WebElement username=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		username.sendKeys("Admin");
		//Expectedcondition is predefine class from org.openqa.selenium package
		//it will until the webelement get displayed 
		
		WebElement password =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
		password.sendKeys("admin123");
		
		WebElement login =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Login')]")));
		login.click();
		
		WebElement pim =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(.,'PIM')]")));
		pim.click();
		
		WebElement add =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Add')]")));
		add.click();
		
		WebElement fname =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstName']")));
		fname.sendKeys("shahin");
		
		WebElement midname =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='middleName']")));
		midname.sendKeys("mansoori");
		
		WebElement lname =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='lastName']")));
		lname.sendKeys("qa");
		
		WebElement save =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Save')]")));
		save.click();
		//WebElement password =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));

	}

}
