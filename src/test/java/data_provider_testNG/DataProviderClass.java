package data_provider_testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderClass {

	@Test(dataProvider = "username")
	public void loginSauceDemo(String user) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.saucedemo.com/v1/");
		driver.findElement(By.id("user-name")).sendKeys(user);
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.className("btn_action")).click();

		boolean success = driver.findElement(By.className("product_label")).isDisplayed();

		Assert.assertTrue(success);

		driver.close();

	}

	@DataProvider(name = "username")
	public Object[] getUsername() {

		return new Object[] { "standard_user", "problem_user", "performance_glitch_user" };
	}

}
