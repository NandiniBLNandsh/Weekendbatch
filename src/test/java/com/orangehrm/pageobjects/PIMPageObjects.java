package com.orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.orangehrm.utilities.PageInitializer;

public class PIMPageObjects extends PageInitializer
{
	@FindBy(xpath = "//a[text()='Add Employee']")
	private WebElement addEmpBtn;
	@FindBy(name = "firstName" )
	private WebElement fnTf;
	@FindBy(name = "middleName")
	private WebElement mnTf;
	@FindBy(name = "lastName")
	private WebElement lnTf;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement SaveBtn;
	
	public PIMPageObjects(WebDriver driver)
	{
		super(driver);
	}
	
	public void addEmpBtn()
	{
		addEmpBtn.click();
	}
	public void enterfnTf(String fn)
	{
		fnTf.sendKeys(fn);
	}
	public void clearfnTf()
	{
		fnTf.clear();
	}
	public void entermnTf(String mn)
	{
		mnTf.sendKeys(mn);
	}
	public void clearmnTf()
	{
		mnTf.clear();
	}
	public void enterlnTf(String ln)
	{
		lnTf.sendKeys(ln);
	}
	public void clearlnTf()
	{
		lnTf.clear();
	}
	public void SaveBtn()
	{
		SaveBtn.click();
	}
}
