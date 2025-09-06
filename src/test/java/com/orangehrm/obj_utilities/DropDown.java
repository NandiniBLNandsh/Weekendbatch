package com.orangehrm.obj_utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDown 
{
	//selectOptions
	public static void selectDropdown(WebElement element, Object val)
	{
		if(val instanceof String)
		{
			try
			{
				Objects_Utilities.HandlingDropdown(element).selectByValue((String) val);
			}
			catch(Exception e)
			{
				Objects_Utilities.HandlingDropdown(element).selectByVisibleText((String) val);
			}
		}
		else if(val instanceof Integer)
		{
			Objects_Utilities.HandlingDropdown(element).selectByIndex((int) val);
		}
	}
	//deselectOptions
	public static void deSelect(WebElement element)
	{
		Objects_Utilities.HandlingDropdown(element).deselectAll();
	}
	public static void deSelect(WebElement element, Object val)
	{
		if(val instanceof String)
		{
			try
			{
				Objects_Utilities.HandlingDropdown(element).deselectByValue((String) val);
			}
			catch(Exception e)
			{
				Objects_Utilities.HandlingDropdown(element).deselectByVisibleText((String) val);
			}
		}
		else if(val instanceof Integer)
		{
			Objects_Utilities.HandlingDropdown(element).deselectByIndex((int) val);
		}
	}
	//fetchOptions
	//getOptions()
	//getFirstSelectedOption()
	//getAllSelectedOption()
	public static void readOptions(WebElement element, String operation)
	{
		 // Get the dropdown handling utility object
	     Select dropdown = Objects_Utilities.HandlingDropdown(element);
	    
	    switch (operation.toLowerCase()) 
	    {
	        case "getallselected":
	            // Get all selected options from the dropdown
	        	System.out.println("Get All Selected option");
			for(WebElement opt: dropdown.getAllSelectedOptions()) 
	            {
	                System.out.println(opt.getText());
	            };
	            break;
	        case "getfirstselected":
	        	System.out.println("Get First Selected option");
	            // Get the first selected option
	            System.out.println(dropdown.getFirstSelectedOption().getText());
	            break;
	        case "getoptions":	// Get all options in the dropdown
	        	System.out.println("Get options");
	            dropdown.getOptions().forEach(option -> {
	                System.out.println(option.getText());
	            });
	            break;
	        default:
	            System.out.println("Invalid operation. Please use 'getAllSelected', 'getFirstSelected', or 'getOptions'.");
	            break;
	    }
	}
}

