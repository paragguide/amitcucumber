package amazonXpath;

public class AmazonLoginXPath 
{

	public static final String signin = "//*[text() = 'Hello, sign in']";
	public static final String uid = "//input[@type = 'email']";
	public static final String ctnbtn = "//*[@class = 'a-button-input' and @type = 'submit']";

	public static final String passtxt = "//*[text() = 'Password']";
	
    public static final String searchbox = "//*[@id=\"twotabsearchtextbox\"]";
	
	public static final String heading = "//h2[@class = 'a-size-mini s-line-clamp-1']";

	public static final String link = "//a[@class = 'a-link-normal s-line-clamp-2 puis-line-clamp-3-for-col-4-and-8 s-link-style a-text-normal']";
	
	public static final String price = "//div[@class = 'a-section a-spacing-base desktop-grid-content-view']    //span[@class = 'a-price-whole']";


}
