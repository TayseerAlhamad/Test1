package tests;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class SelectCountryTest {

	WebDriver driver = new ChromeDriver();

    @BeforeMethod
    public void setUp() {
       
        
        driver.get("https://automationteststore.com/index.php?rt=account/create");
        driver.manage().window().maximize();
    }

    @Test
   
    public void Test1() throws InterruptedException {
        WebElement CountrySelect = driver.findElement(By.xpath("//select[@id='AccountFrm_country_id']"));
        WebElement RegionSelect = driver.findElement(By.xpath("//select[@id='AccountFrm_zone_id']"));
        Random rand = new Random();

        /*Select country = new Select(CountrySelect);
        int randomCountry = rand.nextInt(country.getOptions().size());
        country.selectByIndex(randomCountry);

        Thread.sleep(1500);

        // Select random region if available
        Select region = new Select(RegionSelect);
        if (region.getOptions().size() > 1) {
            int randomRegion = rand.nextInt(region.getOptions().size());
            region.selectByIndex(randomRegion);*/
        
        
        Select Country = new Select(CountrySelect);
        int randomCountry = rand.nextInt(Country.getOptions().size());
        Country.selectByIndex(randomCountry);
        
        Thread.sleep(2000);
        
        Select Region = new Select(RegionSelect);
        if(Region.getOptions().size()>1) {
        	int RandomRegion = rand.nextInt(Region.getOptions().size());
        	Region.selectByIndex(RandomRegion);
        	
        }
        
            
        }
    }


