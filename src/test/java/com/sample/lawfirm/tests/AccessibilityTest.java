package com.sample.lawfirm.tests;
import com.sample.lawfirm.base.BaseTest;import com.sample.lawfirm.pages.ClientIntakePage;
import org.openqa.selenium.Keys;import org.testng.Assert;import org.testng.annotations.Test;
public class AccessibilityTest extends BaseTest {
 @Test public void controlsHaveLabelsAndKeyboardOrder(){ClientIntakePage p=new ClientIntakePage(driver);p.open(formUrl);
  String[][] fields={{"fullName","Full name (required)"},{"email","Email address (required)"},{"phone","Phone number (10 digits, required)"},{"matterType","Matter type (required)"},{"summary","Matter summary (10–1,000 characters, required)"}};
  for(String[] f:fields){String text=driver.findElement(org.openqa.selenium.By.cssSelector("label[for='"+f[0]+"']")).getText();Assert.assertEquals(text,f[1]);}
  p.element("fullName").click();Assert.assertEquals(driver.switchTo().activeElement().getAttribute("id"),"fullName");driver.switchTo().activeElement().sendKeys(Keys.TAB);Assert.assertEquals(driver.switchTo().activeElement().getAttribute("id"),"email");
 }
 @Test public void invalidStateHasAriaDescription(){ClientIntakePage p=new ClientIntakePage(driver);p.open(formUrl);p.submit();Assert.assertEquals(p.element("email").getAttribute("aria-invalid"),"true");Assert.assertTrue(p.element("email").getAttribute("aria-describedby").contains("emailError"));}
}