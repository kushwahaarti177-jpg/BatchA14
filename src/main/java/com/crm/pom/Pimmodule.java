package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pimmodule {
	@FindBy(className = "oxd-main-menu-item active");
	private WebElement pim;
	
	
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement empname;
	@FindBy(className = "oxd-input oxd-input--active")
	private WebElement empid;
	
	public Pimmodule(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement empname() {
		return empname;
	}
	
	public WebElement empid() {
		return empid;
	}
	public WebElement pim() {
		return pim;
	}

	
}
	

