package cricbuzz;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Home_cricbuzz {
	WebDriver driver;
	
	//constructor
	public Home_cricbuzz(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//locator
	By btn_livesrcore=By.xpath("//a[text()='Live Scores']");
	By btn_scorecard=By.xpath("//a[@href=\"/live-cricket-scores/116840/rsa-vs-zim-2nd-test-south-africa-tour-of-zimbabwe-2025\"]/div");
	By btn_squads=By.xpath("//a[text()='Squads']");
	By btn_highlights=By.xpath("//a[text()='Highlights']");
	By btn_fullcommentry=By.xpath("//a[text()=' Full Commentary']");
	By btn_matchfacts=By.xpath("//a[text()='Match Facts']");
	By btn_photos=By.xpath("//a[@title=\"Zimbabwe vs South Africa, 2nd Test Photos\"]");
	
	By btn_logo=By.xpath("//img[@style=\"bottom: 4px; position: relative; vertical-align:middle;\"]");
	
	By btn_shedules=By.xpath("//a[text()='Schedule']");
	By btn_T20Leages=By.xpath("//a[@id='league-tab']");
	
	By btn_all=By.xpath("//span[@class=\"ng-binding\"]");
	By btn_live=By.xpath("//a[@ng-click=\"option='live'\"]");
	
	
	//action class
	public void livesrcore()
	{
		driver.findElement(btn_livesrcore).click();
	}
	
	public void scorecard()
	{
		driver.findElement(btn_scorecard).click();
	}
	
	public void squads()
	{
		driver.findElement(btn_squads).click();
	}
	
	public void highlights()
	{
		driver.findElement(btn_highlights).click();
	}
	
	public void matchfacts()
	{
		driver.findElement(btn_matchfacts).click();
	}
	
	public void photos()
	{
		driver.findElement(btn_photos).click();
	}
	
	public void logo()
	{
		driver.findElement(btn_logo).click();
	}
	
	public void shedule()
	{
		driver.findElement(btn_shedules).click();
	}
	
	public void T20league()
	{
		driver.findElement(btn_T20Leages).click();
	}
	
	public void logoHome()
	{
		driver.findElement(btn_logo).click();
	}
	
	public void all()
	{
		driver.findElement(btn_all).click();
	}
	
	public void live()
	{
		driver.findElement(btn_live).click();
	}
	
	
	
}
