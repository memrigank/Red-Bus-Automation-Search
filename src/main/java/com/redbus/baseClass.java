package com.redbus;

import org.openqa.selenium.By;

public class baseClass {
	
	public static final String URL = "https://www.redbus.in/";
	public static final String FILTERBYPRIMOBUS = "Primo Bus";
	public static final String ACFILTER = "AC";
	public static final String SLEEPERFILTER = "SLEEPER";
	public static final String NONACFILTER = "NONAC";

	
	
	
	public static final By SearchBusesButton = By.xpath("//button[@aria-label='Search buses']");
	public static final By proceedButton = By.xpath("//button[@aria-label='Proceed']");
	public static final By BUSCOUNTXPATH = By.xpath("//span[contains(@class,'subtitle')]");

}
