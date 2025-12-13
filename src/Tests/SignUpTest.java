package Tests;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SignUpTest extends ParameterClass{
	
	
	
	
	 @BeforeTest
	 public void SetUp() throws SQLException {
		TheSetUp();
	 }
	 @BeforeMethod
	 public void ThisIsSomthingThatRunBeforeEachTest() throws SQLException {
		 stmt = con.createStatement();
	 }
	 
	 @Test(priority = 1)
	  public void ReadFromDataBase() throws SQLException, IOException, InterruptedException {
		 
		
		 rs = stmt.executeQuery(QueryToRead);
		 
		 while(rs.next()) {
			 FirstName = rs.getString("contactFirstName").trim();
			 LastName = rs.getString("contactLastName").trim();
			 email =FirstName+LastName+RandomNumberForEmail+"@gmail.com";
			 address1 = rs.getString("addressLine1");
			 city = rs.getString("city");
			 postalCode = rs.getString("postalCode");
			 country = rs.getString("country");
			
		 }
	 }
	 @Test (priority = 2)
	public void FillTheData() throws InterruptedException, IOException {
		 //we will fill the mandatory inputs
		 WebElement firstNameField = driver.findElement(By.xpath("//input[@id='AccountFrm_firstname']"));
		 WebElement lastNameField = driver.findElement(By.xpath("//input[@id='AccountFrm_lastname']"));
		 WebElement emailField = driver.findElement(By.xpath("//input[@id='AccountFrm_email']"));
		 WebElement addressField = driver.findElement(By.xpath("//input[@id='AccountFrm_address_1']"));
		 WebElement cityField = driver.findElement(By.xpath("//input[@id='AccountFrm_city']"));
		 WebElement zoneDropdown = driver.findElement(By.xpath("//select[@id='AccountFrm_zone_id']"));
		 WebElement postcodeField = driver.findElement(By.xpath("//input[@id='AccountFrm_postcode']"));
		 WebElement countryDropdown = driver.findElement(By.xpath("//select[@id='AccountFrm_country_id']"));
		 WebElement usernameField = driver.findElement(By.xpath("//input[@id='AccountFrm_loginname']"));
		 WebElement passwordField = driver.findElement(By.xpath("//input[@id='AccountFrm_password']"));
		 WebElement confirmPasswordField = driver.findElement(By.xpath("//input[@id='AccountFrm_confirm']"));
		 WebElement PolicyAgreementBtn = driver.findElement(By.id("AccountFrm_agree"));
		 WebElement ContinueBtn = driver.findElement(By.xpath("//button[@title='Continue']"));
		 
		 firstNameField.sendKeys(FirstName);
		 lastNameField.sendKeys(LastName);
		 emailField.sendKeys(email);
		 
		 ScrollPageAndScreenShot(100,"1");
		 addressField.sendKeys(address1);
		 cityField.sendKeys(city);
		 postcodeField.sendKeys(postalCode);
		//For Country 
		 //The country input first because there is UI false
		 Select CountrySelector = new Select(countryDropdown);
		 CountrySelector.selectByIndex(3);
		 Thread.sleep(3000);
		 //For Region 
		 Select ZoneSelector = new Select(zoneDropdown);
		 List<WebElement> options = zoneDropdown.findElements(By.tagName("option"));
		int RandomOption =  rand.nextInt(1,options.size());
		options.get(RandomOption).click();
		ScrollPageAndScreenShot(600,"2");
		
		username= FirstName+LastName+RandomNumberForUserName;
		 usernameField.sendKeys(username);
		 passwordField.sendKeys(password);
		 confirmPasswordField.sendKeys(password);
		 ScrollPageAndScreenShot(1000,"3");
		 PolicyAgreementBtn.click();
		 ContinueBtn.click();
		 
		 boolean ActualResult = driver.getPageSource().contains("Welcome back");
		 Assert.assertEquals(ActualResult, expectedValueForSignUp);
		 
		
	 }
		
		
		 
		 
	
	
	
	 @AfterTest
	 public void AfterFinishTheTest() {}

}
