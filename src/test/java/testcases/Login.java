package testcases;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import core.LoginHook;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login extends LoginHook
{
	public static boolean f = false;  // static compulsory 
	
	public static boolean login = false;

@Given("I open browser {string} with url {string}")
public void i_open_browser_with_url(String browser, String url) 
{
	openBrowser(browser,url);
}
@Given("click on signin link")
public void click_on_signin_link() 
{
	signin.click();
}
@When("I enter valid userid {string}")
public void i_enter_valid_userid(String email) 
{
	uid.sendKeys(email);
}
@When("click submit button")
public void click_submit_button() 
{
	ctnbtn.click();
}
@Then("I should get password textbox")
public void i_should_get_password_textbox() 
{
	 f = passtxt.isDisplayed();
	
	Assert.assertEquals(true, f);
}

// ........ password--------

@Given("userid is valid")
public void userid_is_valid() 
{
	Assert.assertEquals(true, f);
}
@When("entered valid passord {string}")
public void entered_valid_passord(String pd) 
{
	//passtxt.sendKeys(pd);
	
	Actions a = new Actions(driver);
	
	a.moveToElement(passtxt).click().sendKeys(pd).build().perform();
	a.sendKeys(Keys.ENTER).perform();
}
@Then("i should login")
public void i_should_login() 
{
    System.out.println("loged in");
    
    login = true;
}




}
