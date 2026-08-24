import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl(testURL)

WebUI.maximizeWindow()

WebUI.verifyElementPresent(findTestObject('DDT/Page_/Financial Need Analysis_Landinpage1 Heading validation'), 10)

WebUI.click(findTestObject('DDT/Page_/Savings and investment_Lets Go Button'))

WebUI.verifyElementPresent(findTestObject('DDT/Page_/Enter the details of the Policy Holder_landingpage2 heading validation'),
	10)

WebUI.setText(findTestObject('DDT/Page_/What is your date of birth_txtDOB'), DOB)

WebUI.click(findTestObject('DDT/Page_/Click outside'))

WebUI.setText(findTestObject('DDT/Page_/What is your annual income_incomeInp_textfield'), Annual_Income)

WebUI.setText(findTestObject('DDT/Page_/Your existing life insurance cover_txtAmt_textfield'), insurance_cover)

WebUI.click(findTestObject('DDT/Page_/Youth_button'))

WebUI.verifyElementPresent(findTestObject('DDT/Page_/What is your life goal_heading'), 10)

WebUI.click(findTestObject('DDT/Page_/Dream Home_button'))

WebUI.click(findTestObject('DDT/Page_/Low_button'))

WebUI.click(findTestObject('DDT/Page_/Next Step_button'))

WebUI.verifyElementPresent(findTestObject('DDT/Page_/Recommended Products_landing page3 heading validation'), 10)

WebUI.click(findTestObject('DDT/Page_/Select_button Goal suraksha'))

WebUI.verifyElementPresent(findTestObject('DDT/Page_/Goal Suraksha_landing page 4 heading validation'), 10)

WebUI.setText(findTestObject('DDT/Page_/First name_txtProposerFirstName_textfield'), firstName)

WebUI.setText(findTestObject('DDT/Page_/Middle name_txtProposerMiddleName_textfield'), middleName)

WebUI.setText(findTestObject('DDT/Page_/Last name_txtProposerLastName_textfield'), lastName)

if (Gender == 'Male') {
	WebUI.click(findTestObject('DDT/Page_/div_Male_button'))
} else {
	WebUI.click(findTestObject('Object Repository/Page_/div_female'))
}

//WebUI.click(findTestObject('DDT/Page_/div_Male_button'))

WebUI.click(findTestObject('DDT/Page_/residence status dropdown_click'))

if (Residence_status=='Indian') {
	WebUI.click(findTestObject('Object Repository/Page_/li_select2-ResidenceStatus-Indian'))
}
else if (Residence_status=='NRI') {
	WebUI.click(findTestObject('Object Repository/Page_/li_select2-ResidenceStatus-NRI'))
}


//WebUI.selectOptionByValue(findTestObject('DDT/Page_/residence status dropdown_click'), dropdown, false)

WebUI.click(findTestObject('DDT/Page_/residence status dropdown_click'))

