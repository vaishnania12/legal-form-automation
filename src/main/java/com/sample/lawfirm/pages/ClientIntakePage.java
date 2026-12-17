package com.sample.lawfirm.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class ClientIntakePage extends BasePage {
 private final By name=By.id("fullName"), email=By.id("email"), phone=By.id("phone"), matter=By.id("matterType"), summary=By.id("summary"), consent=By.id("consent"), submit=By.cssSelector("button[type='submit']"), success=By.id("success");
 public ClientIntakePage(WebDriver driver){super(driver);}
 public void open(String url){driver.get(url);}
 private void set(By by,String value){WebElement e=driver.findElement(by);e.clear();e.sendKeys(value);}
 public void fill(String n,String em,String ph,String mt,String sm,boolean agree){set(name,n);set(email,em);set(phone,ph);driver.findElement(matter).sendKeys(mt);set(summary,sm);WebElement c=driver.findElement(consent);if(c.isSelected()!=agree)c.click();}
 public void submit(){driver.findElement(submit).click();}
 public String error(String id){return driver.findElement(By.id(id+"Error")).getText();}
 public boolean errorVisible(String id){return driver.findElement(By.id(id+"Error")).isDisplayed();}
 public WebElement element(String id){return driver.findElement(By.id(id));}
 public String success(){return wait.until(ExpectedConditions.visibilityOfElementLocated(success)).getText();}
}