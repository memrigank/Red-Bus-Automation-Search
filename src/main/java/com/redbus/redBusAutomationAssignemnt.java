package com.redbus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class redBusAutomationAssignemnt extends baseClass{

	public static void main(String[] args) {

		WebDriver driver = utilityRedBus.openAndMaximizeBrowserWithURL(URL);
		WebDriverWait wait = utilityRedBus.syncThePagesUsingWait(driver);
		utilityRedBus.clickLookUpDropdownOnHOmepage(wait, driver);
		utilityRedBus.selectCityFromTheLookUpDropdown(driver, wait, "Mumbai");
		utilityRedBus.selectCityFromTheLookUpDropdown(driver, wait, "Pune");
		utilityRedBus.clickButton(driver, SearchBusesButton);
		utilityRedBus.clickButton(driver, proceedButton);
		utilityRedBus.selectFilters(driver, FILTERBYPRIMOBUS);
		utilityRedBus.selectFilters(driver, ACFILTER);
		if(utilityRedBus.syncThePagesUsingWait(driver, BUSCOUNTXPATH, "buses")) {
			System.out.println(utilityRedBus.syncThePagesUsingWait(driver, BUSCOUNTXPATH).getText());
		}

	}

}
