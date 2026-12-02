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

		
		WebDriver d = new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
		
		
		WebDriverWait w= new WebDriverWait(d,Duration.ofMinutes(2));
		
		WebElement username=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		username.sendKeys("Admin");
		

		WebElement password=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
	    password.sendKeys("admin123");
		

		WebElement loginbtn=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));
		loginbtn.click();
		
		
		
		WebElement pim=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(.,'PIM')]")));
		pim.click();
		
		

		WebElement add=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='oxd-icon bi-plus oxd-button-icon']")));
		add.click();
		

		WebElement firstname=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstName']")));
		firstname.sendKeys("Priya");
	       
		

		WebElement mname=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='middleName']")));
		mname.sendKeys("Rajesh");
		

		WebElement lname=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='lastName']")));
		lname.sendKeys("D");
		
		

		WebElement save=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Save')]")));
	       save.click();
		
		
		
		
		
		
	}

}
