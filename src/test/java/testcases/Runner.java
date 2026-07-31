package testcases;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src\\test\\resources\\feature",
		glue = {"testcases","testcase2"},
		//tags = "@uid or @pwd",
		//tags = "@shop",
		//tags = " (@shop and @uid) or (@shop and @pwd)",
		tags = "@shop and not (@shop and @data1)",
		dryRun = false,
		monochrome = true,
		plugin = {"pretty",
					"junit:src/test/java/reports/report.xml",
					"json:src/test/java/reports/report.json",
					"html:src/test/java/reports/report.html",
					"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
					},
		publish = true  
		
		        )
public class Runner 
{
   // empty
}
