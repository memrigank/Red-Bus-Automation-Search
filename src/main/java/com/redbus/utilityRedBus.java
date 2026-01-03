package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class utilityRedBus extends baseClass {

	public static WebDriver openAndMaximizeBrowserWithURL(String URL) {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(chromeOptions);
		driver.get("https://www.redbus.in/");
		return driver;
	}

	public static WebDriverWait syncThePagesUsingWait(WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		return wait;
	}

	public static WebElement syncThePagesUsingWait(WebDriver driver, By element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement returnElement = wait.until(ExpectedConditions.visibilityOfElementLocated(element));
		return returnElement;
	}
	
	public static boolean syncThePagesUsingWait(WebDriver driver, By element, String textToBePresent) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		boolean status = wait.until(ExpectedConditions.textToBePresentInElementLocated(element, textToBePresent));
		return status; 
	}

	public static void clickLookUpDropdownOnHOmepage(WebDriverWait wait, WebDriver driver) {

		By sourceDestinationLocator = By.xpath("//label[text()='From']/../../../../.");
		wait.until(ExpectedConditions.visibilityOfElementLocated(sourceDestinationLocator));
		WebElement sourceDectinationElement = driver.findElement(sourceDestinationLocator);
		sourceDectinationElement.click();
		By dropDownPopupLocator = By.xpath("(//div[contains(@class,'searchCategory')])[1]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownPopupLocator));

	}

	public static void clickButton(WebDriver driver, By Button) {
		WebElement searchButton = syncThePagesUsingWait(driver, Button);
		searchButton.click();
	}
	
	public static void selectFilters(WebDriver driver, String filterBy) {
	    String filterByXpath = "//div[contains(text(), '" + filterBy + "')]";
	    By filter = By.xpath(filterByXpath);
	    clickButton(driver, filter);
	}

	public static void selectCityFromTheLookUpDropdown(WebDriver driver, WebDriverWait wait, String City) {

		WebElement toStationTextBox = driver.switchTo().activeElement();
		toStationTextBox.sendKeys(City);

		By searchCategory = By.xpath("//div[contains(@class,'searchCategory')]");
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategory, 2));

		List<WebElement> searchCategoryList = driver.findElements(searchCategory);
		System.out.println(searchCategoryList.size());

		By optionsLocator = By.xpath(".//div[@role='heading']");

		List<WebElement> searchOptionsList = searchCategoryList.get(0).findElements(optionsLocator);

		for (WebElement elements : searchOptionsList) {
			System.out.println(elements.getText());
			if (elements.getText().equalsIgnoreCase(City)) {
				elements.click();
				break;
			}
		}
	}

}
