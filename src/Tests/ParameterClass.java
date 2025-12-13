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
import java.util.Random;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParameterClass {
	
	WebDriver driver = new ChromeDriver();
	String theUrl = "https://automationteststore.com/index.php?rt=account/create";
	String FirstName,LastName,email,address1,city,postalCode,country;
	Random rand = new Random ();
	int RandomNumberForEmail = rand.nextInt(23456);
	
	//For DataBase 
	Connection con ;
	Statement stmt;
	ResultSet rs;//for read Query
	 String [] CusomerId = {"103","114","112","119","121"};
	 int RandomID = rand.nextInt(CusomerId.length);
	 String SelectedCustomer = CusomerId[RandomID];
	 String QueryToRead = "select * from customers where customerNumber = "+SelectedCustomer;
	 String username;
	 int RandomNumberForUserName = rand.nextInt(23456);
	 String password = "Test123@#$";
	 boolean expectedValueForSignUp = true;
	 Date timeStamp = new Date();
	public void TheSetUp() throws SQLException {
		 driver.get(theUrl);
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels","root","abc123");
	}
	 public void ScrollPageAndScreenShot(int TheValueWhereToStop,String screenShotOrder) throws IOException, InterruptedException {
		 JavascriptExecutor js =(JavascriptExecutor)driver;
		 js.executeScript("window.scrollTo(0,arguments[0])",TheValueWhereToStop);
		 Thread.sleep(3000);
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 File Myscreenshots = ts.getScreenshotAs(OutputType.FILE);
		 String FileName = timeStamp.toString().replace(":", "-")+screenShotOrder;
		 FileUtils.copyFile(Myscreenshots, new File("src/screenShot/"+FileName+".jpg"));
		 
	 }

}
