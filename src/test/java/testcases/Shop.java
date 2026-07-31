package testcases;

import java.util.Iterator;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import core.LoginHook;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Shop extends LoginHook
{
	
	@Given("i am logged in")
	public void i_am_logged_in() 
	{
	    Assert.assertEquals(true, Login.login);
	}
	@When("^i search for (.*) in (.*)")
	public void i_search_for_in(String prod,Integer price) 
	{
		searchbox.clear();
		searchbox.sendKeys(prod+" in range "+price);
		
		Actions a = new Actions(driver);
		a.sendKeys(Keys.ENTER).perform();
	}
	@Then("shows result")
	public void shows_result() 
	{
		    /*
		Iterator <WebElement> it1 = heading.iterator();
		Iterator <WebElement> it2 =   price.iterator();
		
		//while(it1.hasNext() && it2.hasNext())
		for(int x = 1; x <= 2; x++)   // to print only 2 products
		{
			System.out.println(it1.next().getText() +" - "+it2.next().getText());
			System.out.println("--------------------------------");
		}   */
	}

}
