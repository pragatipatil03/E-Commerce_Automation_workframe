package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {
public Properties p;
public WebDriver driver;
	
	@BeforeClass(groups= {"Sanity","Regression","Master","DataDriven"})
	@Parameters({"os","browser"})
	public void Setup(@Optional("chrome") String os, @Optional("chrome") String br ) throws IOException {
		FileReader file=new FileReader("./src/test/resources/confic.properties");
		p=new Properties();
		p.load(file);
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")){

		    DesiredCapabilities cap = new DesiredCapabilities();

		    if(os.equalsIgnoreCase("windows")) {
		        cap.setPlatform(Platform.WIN10);
		    }
		    else if(os.equalsIgnoreCase("mac")) {
		        cap.setPlatform(Platform.MAC);
		    }
		    else {
		        System.out.println("no matching os");
		        return;
		    }

		    switch(br.toLowerCase()) {

		    case "chrome":
		        cap.setBrowserName("chrome");
		        break;

		    case "edge":
		        cap.setBrowserName("MicrosoftEdge");
		        break;

		    case "firefox":
		        cap.setBrowserName("firefox");
		        break;

		    default:
		        System.out.println("no such browser");
		        return;
		    }

		    driver = new RemoteWebDriver(new URL("http://192.168.1.7:4444"), cap);
		}
		if(p.getProperty("execution_env").equalsIgnoreCase("local")){
			switch(br.toLowerCase()) {
			case "chrome":driver=new ChromeDriver(); break;
			case "edge" : driver=new EdgeDriver(); break;
			case "firefox" : driver=new FirefoxDriver(); break;
			default : System.out.println("no such browser");
			return;
			}
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.get(p.getProperty("url"));
	}
	
	@AfterClass(groups= {"Sanity","Regression","Master","DataDriven"})
	public void TearDown() {
		driver.quit();
	}
	
	public String RandomAlph() {
		String random=RandomStringUtils.randomAlphabetic(5);
		return random;
	}
	
	public String RandomNum() {
		String random=RandomStringUtils.randomNumeric(10);
		return random;
	}
	
	public String RandomAlphNum() {
		String random=RandomStringUtils.randomAlphabetic(3);
		String randomnum=RandomStringUtils.randomNumeric(3);
		return (random+randomnum);
	}
	
	public String captureScreen(String tname) throws IOException {

	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);

	    String targetFilePath = System.getProperty("user.dir") + "/Screenshot/" 
	            + tname + "_" + System.currentTimeMillis() + ".png";

	    File target = new File(targetFilePath);

	    FileUtils.copyFile(source, target);

	    return targetFilePath;
	}


}
