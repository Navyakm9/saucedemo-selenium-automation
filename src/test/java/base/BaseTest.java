package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class BaseTest {
	public WebDriver driver;
	protected ConfigReader config;
	
	@BeforeMethod
	
	public void setup()
	{
		config = new ConfigReader();
		
		String browser = config.getProperty("browser");
		String url = config.getProperty("url");
		
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			
			ChromeOptions options= new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			options.addArguments("--disable-notifications");
			options.addArguments("--disable-infobars");
			options.addArguments("--disable-gpu");
			options.addArguments("--no-sandbox");
			
			//Disables Chrome's password breach detection popup, which was intermittently
			//interfering with test execution(popup steals focus, blocks subsequent actions)
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			options.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(options);
			
		}else {
			throw new RuntimeException("Browser not supported:" + browser);
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.get(url);
	}
		
		@AfterMethod
		
		public void teardown() {
			if(driver!=null) {
				driver.quit();
			}
		}
	}


