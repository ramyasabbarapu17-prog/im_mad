package Seleniumpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

	
	public class Shopperstack1 {
			
	public static WebDriver driver;
	public static String url="https://www.shoppersstack.com/";
	
	public static void launchbrowser()
	{
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
	}
public static void login()
	
	{
	
     WebDriverWait Wait = new WebDriverWait (driver,Duration.ofSeconds(20));
    
     WebElement loginbutton=Wait.until(ExpectedConditions.elementToBeClickable(By.id("loginBtn")));
     
     loginbutton.click();
    
	}
	public static void createaccount()
	{
	driver.findElement(By.id("Create Account")).click();
		//id="Create Account"
	}
	public static void name()
	{
		driver.findElement(By.id("First Name")).sendKeys("Ramya");
		//id="First Name"
    }
	public static void lastname()
	{
		driver.findElement(By.id("Last Name")).sendKeys("sabbarapu");
	}
	//id="Last Name"
	public static void gender()
	{
		driver.findElement(By.id("Female")).click();
	}
	public static void phonenumber()
	{
		driver.findElement(By.id("Phone Number")).sendKeys("6301775959");
	}
	public static void enteremail()
	{
		driver.findElement(By.id("Email Address")).sendKeys("ramyasabbarapu20@gmail.com");
	}
	
	public static void  password()
	{
		driver.findElement(By.id("Password")).sendKeys("Ramya@595900");
	}
	public static void confirmpassword()
	{
		//id="Confirm Password"
		driver.findElement(By.id("Confirm Password")).sendKeys("Ramya@595900");
	}
	public static void agree()
	{
		driver.findElement(By.id("Terms and Conditions")).click();
	}
	public static void register()
	{
		driver.findElement(By.id("btnDisabled")).click();
		driver.navigate().back();
	}
	public static void email1()
	{
		driver.findElement(By.id("Email")).sendKeys("ramyasabbarapu20@gmail.com");
	}
	public static void password1()
	{
		driver.findElement(By.id("Password")).sendKeys("Ramya@595900");
	}
	public static void loginn()
	{
		driver.findElement(By.id("Login")).click();
	}
	public static void search()
	{
WebElement Search= driver.findElement(By.xpath("//input[@id='search']"));
Search.sendKeys("dresses");
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
WebElement searchbutton=wait.until(ExpectedConditions.elementToBeClickable(By.name("searchBtn")));
Search.click();

		//id="search"
				//input[@id="search"]
	}
//	public static void all()
//	{
//		driver.findElement(By.id("category")).click();
//	}
//	//name="category"
//	public static void all1()
//	{
//		driver.findElement(By.name("category")).click();
//	}
	public static void women()
	{
	    WebElement dropdown = driver.findElement(By.id("category"));

	    Select s = new Select(dropdown);

	    System.out.println("Dropdown options:");

	    for(WebElement option : s.getOptions())
	    {
	        System.out.println(option.getText() + 
	                           " | " + option.getAttribute("value"));
	    }
	
	
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub 
		
		launchbrowser();
		Thread.sleep(3000);
		login();
		Thread.sleep(4000);
		createaccount();
		name();
		lastname();
		gender();
		phonenumber();
	    enteremail();
		password();
		confirmpassword();
		agree();
		register();
		Thread.sleep(2000);
		email1();
		Thread.sleep(5000);
		password();
		loginn();
		search();
		women();
		 

	
		
		}

}
