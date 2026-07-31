package core;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import static amazonXpath.AmazonLoginXPath.signin;

public class LoginHook extends Page
{
    @FindBy(xpath = amazonXpath.AmazonLoginXPath.signin)
    public static WebElement signin;
    
    @FindBy(xpath = amazonXpath.AmazonLoginXPath.uid)
    public static WebElement uid;
    
    @FindBy(xpath = amazonXpath.AmazonLoginXPath.ctnbtn)
    public static WebElement ctnbtn;
    
    @FindBy(xpath = amazonXpath.AmazonLoginXPath.passtxt)
    public static WebElement passtxt;
    
    @FindBy(xpath = amazonXpath.AmazonLoginXPath.searchbox)
    public static WebElement searchbox;
    
    @FindBy(xpath = amazonXpath.AmazonLoginXPath.heading)
    public static List<WebElement> heading;
    
    @FindBy(xpath = amazonXpath.AmazonLoginXPath.price)
    public static List<WebElement> price;
    
    
    
}
