import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/*
========================================================
TEST CASE : CURA HEALTHCARE LOGIN
FRAMEWORK  : KATALON
APPROACH   : DYNAMIC TEST OBJECT
========================================================
*/

try {

	/******************************************************************************
	 * 📦 STEP 1 - OPEN BROWSER
	 ******************************************************************************/

	WebUI.openBrowser('')

	WebUI.maximizeWindow()

	WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

	/******************************************************************************
	 * 📦 DEFINE TEST OBJECT
	 ******************************************************************************/

	TestObject btn_MakeAppointment = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//a[@id='btn-make-appointment']")
	TestObject input_Username = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//input[@id='txt-username']")
	TestObject input_Password = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//input[@id='txt-password']")
	TestObject btn_Login = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//button[@id='btn-login']")
	TestObject txt_Appointment = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//h2[normalize-space()='Make Appointment']")
	TestObject menu_Toggle = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//a[@id='menu-toggle']")
	TestObject btn_Logout = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//a[@href='authenticate.php?logout'] | //a[normalize-space()='Logout']")
	TestObject txt_Homepage = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//h1[normalize-space()='CURA Healthcare Service']")
	TestObject lbl_DemoUsername = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//input[@placeholder='Username' and @readonly='']")
	TestObject lbl_DemoPassword = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//input[@placeholder='Password' and @readonly='']")

	/******************************************************************************
	 * 📦 STEP 2 - VERIFY HOMEPAGE
	 ******************************************************************************/

	WebUI.waitForElementVisible(btn_MakeAppointment, 10)

	WebUI.verifyElementVisible(btn_MakeAppointment)

	/******************************************************************************
	 * 📦 STEP 3 - CLICK MAKE APPOINTMENT
	 ******************************************************************************/

	WebUI.waitForElementClickable(btn_MakeAppointment, 10)

	WebUI.click(btn_MakeAppointment)

	/******************************************************************************
	 * 📦 STEP 4 - GET DEMO USERNAME & PASSWORD
	 ******************************************************************************/

	String demoUsername = WebUI.getAttribute(lbl_DemoUsername, 'value')

	String demoPassword = WebUI.getAttribute(lbl_DemoPassword, 'value')

	println("Demo Username : " + demoUsername)

	println("Demo Password : " + demoPassword)

	WebUI.comment("Demo Username : " + demoUsername)

	WebUI.comment("Demo Password : " + demoPassword)

	/******************************************************************************
	 * 📦 STEP 5 - INPUT USERNAME
	 ******************************************************************************/

	WebUI.waitForElementVisible(input_Username, 5)

	WebUI.setText(input_Username, demoUsername)

	/******************************************************************************
	 * 📦 STEP 6 - INPUT PASSWORD
	 ******************************************************************************/

	WebUI.waitForElementVisible(input_Password, 5)

	WebUI.setText(input_Password, demoPassword)

	/******************************************************************************
	 * 📦 STEP 7 - CLICK LOGIN
	 ******************************************************************************/

	WebUI.waitForElementClickable(btn_Login, 10)

	WebUI.click(btn_Login)

	/******************************************************************************
	 * 📦 STEP 8 - VERIFY LOGIN SUCCESS
	 ******************************************************************************/

	WebUI.waitForElementVisible(txt_Appointment, 15)

	WebUI.verifyElementVisible(txt_Appointment)

	WebUI.verifyTextPresent('Make Appointment', false)

	/******************************************************************************
	 * 📦 STEP 9 - HANDLE SLOW RENDERING
	 ******************************************************************************/

	boolean isPageLoaded = false

	for(int i = 1; i <= 5; i++) {

		if(WebUI.verifyElementVisible(txt_Appointment, FailureHandling.OPTIONAL)) {

			isPageLoaded = true

			println("Appointment page loaded")

			break

		}
		else {

			println("Waiting page rendering attempt : " + i)

			WebUI.delay(2)
		}
	}

	if(!isPageLoaded) {

		WebUI.takeScreenshot()

		WebUI.comment('Appointment page failed to load')

		assert false
	}

	/******************************************************************************
	 * 📦 STEP 10 - LOGOUT
	 ******************************************************************************/

	WebUI.waitForElementClickable(menu_Toggle, 10)

	WebUI.click(menu_Toggle)

	WebUI.waitForElementClickable(btn_Logout, 10)

	WebUI.click(btn_Logout)

	/******************************************************************************
	 * 📦 STEP 11 - VERIFY LOGOUT SUCCESS
	 ******************************************************************************/

	WebUI.waitForElementVisible(txt_Homepage, 10)

	WebUI.verifyElementVisible(txt_Homepage)

	WebUI.verifyTextPresent('CURA Healthcare Service', false)

	println("TEST CASE PASSED")

	WebUI.comment("TEST CASE PASSED")

}
catch (Exception e) {

	WebUI.takeScreenshot()

	WebUI.comment("TEST CASE FAILED")

	println("TEST CASE FAILED")

	WebUI.comment("TEST CASE FAILED : " + e.getMessage())

	println(e.getMessage())

	throw e

}
finally {

	WebUI.closeBrowser()
}