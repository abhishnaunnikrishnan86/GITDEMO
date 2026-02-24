	package library;
	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.BeforeMethod;
	public class browser {
	
		protected static WebDriver driver;
		
		@BeforeMethod
		 public void setup() {
			
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://the-internet.herokuapp.com/login");
		}
		
	
	}
