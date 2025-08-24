package com.spicejet;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SpiceJetCalendarAutomation {

	public static void main(String[] args) {
		
		//Launch the Browser
		
		ChromeOptions chromeoptions = new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
		
		WebDriver wd =new ChromeDriver(chromeoptions);
		wd.get("https://www.spicejet.com/");
		
		
		WebDriverWait wait = new WebDriverWait(wd,Duration.ofSeconds(30));
		
		
		By fromCityTextBoxLocator = By.xpath("//div[text()='From']/following-sibling::div/input");
		
		WebElement fromCityTextBox =  wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityTextBoxLocator));
		
		fromCityTextBox.sendKeys("Del");
		
		By toCityTextBoxLocator = By.xpath("//div[text()='To']/following-sibling::div/input");
		
		
		WebElement toCityTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityTextBoxLocator));
		
		toCityTextBox.sendKeys("Ahm");
		
		
		By calendarPickerLocator = By.xpath("//div[@data-testid=\"undefined-calendar-picker\"]");	
		WebElement calendarPicker = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarPickerLocator));
		
		By nextbuttonLocator = By.xpath(".//*[local-name()='svg' and @data-testid=\"svg-img\"]");
		WebElement nextButton = calendarPicker.findElement(nextbuttonLocator);
		nextButton.click();
		
		LocalDate localdate= LocalDate.now();		
		localdate = localdate.plusMonths(2);
		System.out.println(localdate);
		//System.out.println(localdate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH));
		String month = localdate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int year = localdate.getYear();
		System.out.println(month);
		System.out.println(year);
		
		
		sleepFor(2);
		
		
		By monthCalendarLocator= By.xpath("//div[@data-testid='undefined-month-" + month + "-" + year + "']");
		
		//By monthCalendarLocator = By.xpath("//div[@data-testid='undefined-month-" + month + "-" + year + "']");
		
		WebElement monthCalendar = wait.until(ExpectedConditions.visibilityOfElementLocated(monthCalendarLocator));
		
		By dateLocator = By.xpath(".//div[contains(text(),'24')]");
		monthCalendar.findElement(dateLocator).click();
				
	  //wd.quit();
	
	}
		public static void sleepFor(int timeInSec) {
			
			
				try {
					Thread.sleep(timeInSec*1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			
		}
	
	

}
