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
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SignUpTest {
	
	WebDriver driver = new ChromeDriver();
	String theUrl = "https://automationteststore.com/index.php?rt=account/create";
	
	String FirstName,LastName,email,address1,city,postalCode,country;
	Random rand = new Random ();
	int RandomNumberForEmail = rand.nextInt(23456);
	
	//For DataBase 
	Connection con ;
	Statement stmt;
	ResultSet rs;//for read Query
	
	
	 @BeforeTest
	 public void SetUp() throws SQLException {
		 driver.get(theUrl);
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels","root","abc123");
	 }
	 
	 @Test()
	  public void signUp() throws SQLException, IOException, InterruptedException {
		 //Read The Data From DataBase
		 //We will Fill The mandetory Filds
		 String [] CusomerId = {"103","114","112","119","121"};
		 int RandomID = rand.nextInt(CusomerId.length);
		 String SelectedCustomer = CusomerId[RandomID];
		 String Query = "select * from customers where customerNumber = "+SelectedCustomer;
		 stmt = con.createStatement();
		 rs = stmt.executeQuery(Query);
		 while(rs.next()) {
			 FirstName = rs.getString("contactFirstName");
			 LastName = rs.getString("contactLastName");
			 address1 = rs.getString("addressLine1");
			 city = rs.getString("city");
			 postalCode = rs.getString("postalCode");
			 country = rs.getString("country");
			
		 }
		 email =FirstName+LastName+RandomNumberForEmail+"@gmail.com";
		email= email.replace(" ", "");
		 
		 WebElement firstNameField = driver.findElement(By.xpath("//input[@id='AccountFrm_firstname']"));
		 WebElement lastNameField = driver.findElement(By.xpath("//input[@id='AccountFrm_lastname']"));
		 WebElement emailField = driver.findElement(By.xpath("//input[@id='AccountFrm_email']"));

		 firstNameField.sendKeys(FirstName);
		 lastNameField.sendKeys(LastName);
		 emailField.sendKeys(email);
		 
		 ScreenShotFun();
		 Thread.sleep(1000);
		 
		 
		 WebElement addressField = driver.findElement(By.xpath("//input[@id='AccountFrm_address_1']"));
		 WebElement cityField = driver.findElement(By.xpath("//input[@id='AccountFrm_city']"));
		 WebElement zoneDropdown = driver.findElement(By.xpath("//select[@id='AccountFrm_zone_id']"));
		 WebElement postcodeField = driver.findElement(By.xpath("//input[@id='AccountFrm_postcode']"));
		 WebElement countryDropdown = driver.findElement(By.xpath("//select[@id='AccountFrm_country_id']"));
		 
		 addressField.sendKeys(address1);
		 cityField.sendKeys(city);
		 postcodeField.sendKeys(postalCode);
		//For Country 
		 Select CountrySelector = new Select(countryDropdown);
		 CountrySelector.selectByVisibleText(country);
		 Thread.sleep(3000);
		 //For Region 
		 Select ZoneSelector = new Select(zoneDropdown);
		 List<WebElement> options = zoneDropdown.findElements(By.tagName("option"));
		int RandomOption =  rand.nextInt(1,options.size());
		options.get(RandomOption).click();
		
		
		 
		 
		 ScreenShotFun();
		 Thread.sleep(1000);
		 
		 WebElement usernameField = driver.findElement(By.xpath("//input[@id='AccountFrm_loginname']"));
		 WebElement passwordField = driver.findElement(By.xpath("//input[@id='AccountFrm_password']"));
		 WebElement confirmPasswordField = driver.findElement(By.xpath("//input[@id='AccountFrm_confirm']"));
		 
		 String username = FirstName.replace(" ", "") + rand.nextInt(99999);
		 usernameField.sendKeys(username);
		 passwordField.sendKeys("Test@12345");
		 confirmPasswordField.sendKeys("Test@12345");
		 
		 ScreenShotFun();
		 
		 
		
		 
		 }
	
	 public void ScreenShotFun() throws IOException {
		 Date timeStamp = new Date();
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 File Myscreenshots = ts.getScreenshotAs(OutputType.FILE);
		 String FileName = timeStamp.toString().replace(":", "-");
		 FileUtils.copyFile(Myscreenshots, new File("src/screenShot/"+FileName+".jpg"));
		 
	 }
	
	 @AfterTest
	 public void AfterFinishTheTest() {}

}
