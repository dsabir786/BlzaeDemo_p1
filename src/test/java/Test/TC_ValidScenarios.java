package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Pages.Pages;

public class TC_ValidScenarios extends TestBase {

	@Test
	void TC_HOME() {
		Pages pb = new Pages();		
		WebElement ele= driver.findElement(By.name("fromPort"));
		Select sel = new Select(ele);
		sel.selectByVisibleText("Boston");
		
		WebElement ele2= driver.findElement(By.name("toPort"));
		Select sel2= new Select(ele2);
		sel2.selectByVisibleText("New York");
		
		driver.findElement(By.cssSelector("input[class=\"btn btn-primary\"]")).click();		
		WebElement chf = driver.findElement(By.xpath("(//input[@class=\"btn btn-small\"])[1]"));
		pb.Click(chf);
		
		WebElement fn= driver.findElement(By.id("inputName"));
		pb.type(fn, "shabir khan");
		
		WebElement ad= driver.findElement(By.id("address"));
		pb.type(ad, "15-1646");
		
		WebElement ct= driver.findElement(By.id("city"));
		pb.type(ct, "chittoor");
		
		WebElement st= driver.findElement(By.id("state"));
		pb.type(st, "AP");
		
		WebElement zip= driver.findElement(By.id("zipCode"));
		pb.type(zip, "517001");
		
		WebElement visa= driver.findElement(By.id("cardType"));
		Select card = new Select(visa);
		card.selectByVisibleText("American Express");
		
		WebElement cardn= driver.findElement(By.id("creditCardNumber"));
		pb.type(cardn, "976521221232");
		
		WebElement month=driver.findElement(By.id("creditCardMonth"));
		month.clear();
		month.sendKeys("06");
		
		WebElement year=driver.findElement(By.id("creditCardYear"));
		year.clear();
		year.sendKeys("2025");

		WebElement nc= driver.findElement(By.id("nameOnCard"));
		pb.type(nc, "D.SHABIR KHAN");
		
		WebElement checkbox= driver.findElement(By.id("rememberMe"));
		checkbox.click();
		
		driver.findElement(By.xpath("//input[@class=\"btn btn-primary\"]")).click();

		
		
	}
	@Test
	void TC_ChooseFlight() {
		Pages pb = new Pages();
		
	}
}
