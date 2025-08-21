package cricbuzz;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Test_cricbuzz {
	WebDriver driver;
	
	@BeforeClass
	 void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cricbuzz.com/");
		driver.manage().window().maximize();
	}
		@Test
		 void TestFlow() throws InterruptedException
		{
			Home_cricbuzz cb=new Home_cricbuzz(driver);
			
			cb.livesrcore();
			Thread.sleep(2000);
			
			cb.scorecard();
			Thread.sleep(2000);
			cb.squads();
			Thread.sleep(2000);
			cb.highlights();
			Thread.sleep(2000);
			cb.matchfacts();
			Thread.sleep(2000);
			cb.photos();
			Thread.sleep(2000);
			cb.logo();
			Thread.sleep(2000);
			cb.shedule();
			Thread.sleep(2000);
			cb.T20league();
			Thread.sleep(2000);
			cb.logoHome();
			Thread.sleep(2000);
			cb.all();
			Thread.sleep(2000);
			cb.live();
			Thread.sleep(2000);
		}
		
		@AfterClass
		void teardown() {
			
				driver.quit(); 
			}
		
	}


