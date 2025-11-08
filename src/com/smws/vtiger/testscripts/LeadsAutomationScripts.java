package com.smws.vtiger.testscripts;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import net.bytebuddy.asm.Advice.Argument;

public class LeadsAutomationScripts {
	
	
	
	
	 public void testLeadCreationWithRequiredFieldsOnly() throws InterruptedException  {
				
		 		WebUtil wu=new WebUtil();	
		 		WebDriver driver=wu.launchBrower("chrome");
		
				wu.OpenUrl(driver, "http://localhost:8888/");
				
				
			//UserName	
				
				WebElement weUserName =wu.searchElement(driver, "//input[@name='user_name']");
				wu.sendKeys(driver, weUserName, "admin");
			
			//	PassWord
				
				WebElement wePassword=wu.searchElement(driver, "//input[@name='user_password']");
				wu.sendKeys(driver, wePassword, "admin");
				
				
			// submit	driver.findElement(By.id("submitButton")).click();
								
				WebElement weLoginButton=wu.searchElement(driver, "//input[@id='submitButton']");
				wu.click(driver, weLoginButton);
				
			//Leads
				
			//	driver.findElement(By.linkText("Leads")).click();
				WebElement weLeadLink=wu.searchElement(driver, "//a[text()='Leads']");
				wu.click(driver, weLeadLink);
				
				
				
			//	driver.findElement(By.linkText("Leads")).click();
				WebElement weCreateLeadButton=wu.searchElement(driver, "//img[@alt=\"Create Lead...\"]");
				wu.click(driver, weCreateLeadButton);
				
				WebElement weFirstNameTitle=wu.searchElement(driver, "//select[@name='salutationtype']");
				wu.selectTextFromListBox(weFirstNameTitle, "Mr.");
				
				WebElement weFirstName=wu.searchElement(driver, "//input[@name='firstname']");
				wu.sendKeys(driver, weFirstName, "Raam");
				
				
				WebElement weLastName=wu.searchElement(driver, "//input[@name='lastname']");
				wu.sendKeys(driver, weLastName, "Singh");
				
				WebElement weCompany=wu.searchElement(driver, "//input[@name='company']");
				wu.sendKeys(driver, weCompany, "SM Web Solution");
				
				
				WebElement weLeadSource=wu.searchElement(driver, "//select[@name='leadsource']");
				wu.selectTextFromListBox(weLeadSource,"Employee");
				
				
				
				WebElement weIndustry=wu.searchElement(driver, "//select[@name='industry']");
				wu.selectTextFromListBox(weIndustry,"Media");
				
				
				
				WebElement weSaveButton=wu.searchElement(driver, "//input[@title='Save [Alt+S]']");
				wu.click(driver, weSaveButton);
			
					
			// code
			//driver.quit();
	 }
	
	  public void testLeadCreationWithoutRequiredFields() {
		
			ChromeDriver driver=new ChromeDriver();
			
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
					
					driver.get("http://localhost:8888/");
					
					driver.findElement(By.name("user_name")).sendKeys("admin");
					driver.findElement(By.name("user_password")).sendKeys("admin");   // wrong xpath
					driver.findElement(By.id("submitButton")).click();
					
					driver.findElement(By.linkText("Leads")).click();
					
			
				
	  }	
	

}
