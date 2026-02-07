package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

//Locator

public class PractiseTestAutomation {
	
	//Locators
	By practiseTabLocator = By.xpath("//ul[@id='menu-primary-items']//a[contains(@href, '/practice/')]");

	@Test
	public void PracticeTestAutomation() {
		  WebDriver driver = new ChromeDriver();
		  driver.navigate().to("https://practicetestautomation.com/");
		  System.out.println("Title is " + driver.getTitle());
		  
		  WebElement practiseTab = driver.findElement(practiseTabLocator);
		  Actions navigateTab = new Actions(driver);
		  navigateTab.moveToElement(practiseTab).click().build().perform();		  
		  
	}

}
