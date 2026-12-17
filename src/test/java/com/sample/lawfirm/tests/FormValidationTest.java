package com.sample.lawfirm.tests;
import com.sample.lawfirm.base.BaseTest;import com.sample.lawfirm.data.CsvDataProvider;import com.sample.lawfirm.pages.ClientIntakePage;
import org.testng.Assert;import org.testng.annotations.Test;
public class FormValidationTest extends BaseTest {
 @Test(dataProvider="validationData",dataProviderClass=CsvDataProvider.class)
 public void validateCsvCases(String id,String name,String email,String phone,String matter,String summary,boolean consent,String expected){
  ClientIntakePage p=new ClientIntakePage(driver);p.open(formUrl);p.fill(name,email,phone,matter,summary,consent);p.submit();
  if("NONE".equals(expected))Assert.assertTrue(p.success().contains("submitted successfully"),id+" valid submission expected");
  else{String[] parts=expected.split(":",2);Assert.assertTrue(p.errorVisible(parts[0]),id+" error should be visible");Assert.assertEquals(p.error(parts[0]),parts[1],id+" message mismatch");Assert.assertEquals(p.element(parts[0]).getAttribute("aria-invalid"),"true");}
 }
 @Test public void validFormSubmits(){ClientIntakePage p=new ClientIntakePage(driver);p.open(formUrl);p.fill("Priya Sharma","priya@example.com","9876543210","Corporate","Need advice about a commercial agreement.",true);p.submit();Assert.assertTrue(p.success().contains("submitted successfully"));}
}