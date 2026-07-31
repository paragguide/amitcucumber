package testcase2;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Forget 
{
	
	@Given("open {string} browser with url {string}")
	public void open_browser_with_url(String string, String string2) 
	{
	    System.out.println("open browser");
	}
	@When("I do some thing")
	public void i_do_some_thing() 
	{
	    System.out.println("done task");
	}
	@Then("I validate the outcomes")
	public void i_validate_the_outcomes() 
	{
	    System.out.println("validated..");
	}




}
