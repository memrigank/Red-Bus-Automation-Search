package com.redbus;

import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class redBusAutomationAssignemnt extends baseClass {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = utilityRedBus.openAndMaximizeBrowserWithURL(URL);
		WebDriverWait wait = utilityRedBus.syncThePagesUsingWait(driver);
		utilityRedBus.clickLookUpDropdownOnHOmepage(wait, driver);
		utilityRedBus.selectCityFromTheLookUpDropdown(driver, wait, "Mumbai");
		utilityRedBus.selectCityFromTheLookUpDropdown(driver, wait, "Pune");
		utilityRedBus.clickButton(driver, SearchBusesButton);
		// utilityRedBus.clickButton(driver, proceedButton);
		utilityRedBus.selectFilters(driver, FILTERBYPRIMOBUS);
		utilityRedBus.selectFilters(driver, ACFILTER);
		//utilityRedBus.selectFilters(driver, NONACFILTER);

		Thread.sleep(3000);
		String busCountWithString = null;
		if (utilityRedBus.syncThePagesUsingWait(driver, BUSCOUNTXPATH, "buses")) {
			busCountWithString = utilityRedBus.syncThePagesUsingWait(driver, BUSCOUNTXPATH).getText();
			System.out.println(busCountWithString);
		}

		String[] busCountWithOutString = busCountWithString.split(" ");
		int busCount = Integer.parseInt(busCountWithOutString[0]);
		System.out.println(busCount);

		By BusesListLocator = By.xpath("//div[contains(@class,'travelsName')]");
		List<WebElement> busesList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(BusesListLocator));
		HashSet<String> busSet = new HashSet<String>();

		while (true) {

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView({behavior:'smooth'})", busesList.get(busesList.size() - 3));
			busesList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(BusesListLocator, busesList.size()));
			By endOfListLocator = By.xpath("//span[contains(text(),'End of list')]");
			List<WebElement> endOfList = driver.findElements(endOfListLocator);

			if (!endOfList.isEmpty()) {
				break;
			}
					}
		busesList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(BusesListLocator));
		for(WebElement buses: busesList) {
			System.out.println(buses.getText());
		}
		}

}
