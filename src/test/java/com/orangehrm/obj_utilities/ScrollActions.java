package com.orangehrm.obj_utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScrollActions 
{
	public static void ScrollIntoElement(WebDriver driver, WebElement ele)
	{
		Objects_Utilities.javaScriptExecutor(driver).executeScript("arguments[0].scrollIntoview()", ele);
	}
	public static void ScrollIntoElement(WebDriver driver, WebElement ele, int x, int y)
	{
		Objects_Utilities.javaScriptExecutor(driver).executeScript("window.scrollBy("+x+","+y+")");
	}
	public static void ScrollBottomOfPage(WebDriver driver)
	{
		Objects_Utilities.javaScriptExecutor(driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}
	public static void ScrollTopOfPage(WebDriver driver)
	{
		Objects_Utilities.javaScriptExecutor(driver).executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	}
}
