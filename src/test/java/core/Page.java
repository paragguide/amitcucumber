package core;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;

public class Page 
{
	public static WebDriver driver = null;  // global var
	
	public void openBrowser(String browser,String url)  // define
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
			
			driver = new ChromeDriver(); // launch chrome with new tmp profile
			
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("default"))
		{
			ChromeOptions options = new ChromeOptions();

			options.addArguments("user-data-dir=C:\\RoliProfile"); // create empty folder and copy profile here 
			options.addArguments("profile-directory=Default");  // it works

			options.addArguments("--remote-allow-origins=*");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--no-sandbox");

			options.setExperimentalOption("excludeSwitches",
			        Arrays.asList("enable-automation"));

			options.setExperimentalOption("useAutomationExtension", false);
			
			options.addArguments("--disable-extensions");
			options.addArguments("--disable-popup-blocking");
			//options.addArguments("--remote-allow-origins=*");
			
			driver = new ChromeDriver(options);

		}
		driver.get(url);
		
		// to read xpath - add PageFactory
		PageFactory.initElements(driver, this); // register WebDriver in PageFactory
		
		// add implicit wait time.. Implicit wait is unconditional wait time for all elements
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		driver.manage().window().maximize(); // full laptop screen
	}
	
	public void closeBrowser()
	{
		driver.quit();
	}

}
