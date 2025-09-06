package com.orangehrm.runnerscripts;


	import org.testng.Assert;
	import org.testng.annotations.Test;

	import com.orangehrm.genericscripts.BasePage;
	import com.orangehrm.utilities.ReadExcel;

	public class FailureTest extends BasePage
	{
		@Test(dataProvider = "UserData", dataProviderClass = ReadExcel.class)
		public void testcase1(String fn,String mn,String ln)
		{
			db.PimBtn();
			pim.addEmpBtn();
			pim.enterfnTf(fn);
			pim.clearfnTf();
			pim.entermnTf(mn);
			pim.clearmnTf();
			pim.enterlnTf(ln);
			pim.clearlnTf();
			pim.SaveBtn();
			System.out.println("Runner");
		}
		@Test(dataProvider = "UserData", dataProviderClass = ReadExcel.class)
		public void testcase2(String fn,String mn,String ln)
		{
			db.PimBtn();
			pim.addEmpBtn();
			pim.enterfnTf(fn);
			pim.clearfnTf();
			pim.entermnTf(mn);
			pim.clearmnTf();
			pim.enterlnTf(ln);
			pim.clearlnTf();
			pim.SaveBtn();
			Assert.fail();
			System.out.println("Runner");
		}
//		@Test(dataProvider = "UserData", dataProviderClass = ReadExcel.class)
//		public void testcase3(String fn,String mn,String ln)
//		{
//			db.PimBtn();
//			pim.addEmpBtn();
//			pim.enterfnTf(fn);
//			pim.clearfnTf();
//			pim.entermnTf(mn);
//			pim.clearmnTf();
//			pim.enterlnTf(ln);
//			pim.clearlnTf();
//			pim.SaveBtn();
//			System.out.println("Runner");
//		}
	}
