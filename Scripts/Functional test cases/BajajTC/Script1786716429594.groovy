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

WebUI.navigateToUrl('bi.bajajlife.com/SIS/Need.aspx')

WebUI.maximizeWindow()

WebUI.verifyElementPresent(findTestObject('Page_/What are you planning for heading validation'), 20)

WebUI.click(findTestObject('Page_/Lets Go_Saving and Investment'))

WebUI.verifyElementPresent(findTestObject('Page_/Next Step button'), 20)

WebUI.setText(findTestObject('Page_/What is your date of birth_txtDOB'), '10-12-1994')

WebUI.click(findTestObject('Page_/click outside'))

WebUI.setText(findTestObject('Page_/What is your annual income textfield'), '50000')

WebUI.setText(findTestObject('Page_/Your existing life insurance cover_txtAmt textfield'), '1000000')

WebUI.click(findTestObject('Page_/Youth button'))

WebUI.verifyElementPresent(findTestObject('Page_/Dream Car button'), 10)

WebUI.click(findTestObject('Page_/Dream Car button'))

WebUI.click(findTestObject('Page_/Low button'))

WebUI.click(findTestObject('Page_/Next Step button'))

