package stepDefinationTest;



import java.io.IOException;
import java.time.Duration;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import pomClass.LoginPageClass;
import utilities.Utility;

public class LogInStepDefination extends Base {
	
	@Before
	public void setup() throws IOException {
		log = Logger.getLogger("BDDFramework");
		PropertyConfigurator.configure("log4j.properties");
		
	  String browserName =Utility.getPropertyFileData("browser");
	//	 String browserName =Base.browserName;
		   System.out.println(browserName);
		   
		if (browserName.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			log.info("Chrome browser setup");
			driver = new ChromeDriver();
			log.info("Chrome browser open");
		}

		else if (browserName.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			log.info("Firefox browser setup");
			driver = new FirefoxDriver();
			log.info("Firefox browser open");
		}

		else if (browserName.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			log.info("Edge browser setup");
			driver = new EdgeDriver();
			log.info("Edge browser open");
		}

		else {
			log.info("Provide correct browser name");
		}

		driver.manage().window().maximize();
		log.info("Window maximised");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		log.info("Implicit wait applied");
	}
	
	

	@After
	public void tearDown(/*Scenario sc*/) throws Throwable {

//		if (sc.isFailed() == true) {
//			TakesScreenshot ts = (TakesScreenshot) driver;
//			File srcFile = ts.getScreenshotAs(OutputType.FILE);
//			File trgFile = new File(".//Screenshot//" + sc.getName() + ".png");
//			FileHandler.copy(srcFile, trgFile);
//			log.info("Screenshot taken for: " + sc.getName());

	//	}
		if (driver != null) {
			driver.quit();
		}
		log.info("Browser tabs are closed------------------------------------------------------------");
	}
	

	@Given("User launch the chrome browser")
	public void user_launch_the_chrome_browser() {

		loginObj = new LoginPageClass(driver);
		
	}

	@When("user navigate to the url {string}")
	public void user_navigate_to_the_url(String Url) {
		driver.get(Url);
		log.info("Url open");

	}

	@And("User enter the valid username {string}")
	public void user_enter_the_valid_username(String string) {
		loginObj.enterUserName(string);
		log.info("Enter username");
	}

	@And("User enter the valid password {string}")
	public void user_enter_the_valid_password(String string) {
		loginObj.enterPassword(string);
		log.info("Enter password");
	}

	@And("User click on login button")
	public void user_click_on_login_button() {
		loginObj.clickOnLoginButton();
		log.info("Click login button");
	}

	@SuppressWarnings("deprecation")
	@Then("Page title should be {string}")
	public void page_title_should_be(String string) {

		String actualPageTitle = driver.getTitle();
		String expectedPageTitle = string;
		log.info("actual Page Title: " + actualPageTitle);
		log.info("expected Page Title:" + expectedPageTitle);

		if (actualPageTitle.equals(expectedPageTitle)) {
			Assert.assertTrue(true);
			log.info("Page title matched");
		} else {
			Assert.assertTrue(false);
			log.info("Page title not matched");
		}
	}

	@And("User click on menu button")
	public void user_click_on_menu_button() {
		loginObj.clickOnMenuButton();
		log.info("Click on menu button");
	}

	@And("User click on logout button")
	public void user_click_on_logout_button() {
		loginObj.clickOnLogOutButton();
		log.info("Click on logout button");
	}

	@And("User close the browser")
	public void user_close_the_browser() throws IOException {

		// driver.close();
		log.info("Browser tabs are closed");

	}

}
