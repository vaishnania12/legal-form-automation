package com.sample.lawfirm.base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
import java.io.File;
import java.nio.file.Path;
@Listeners(com.sample.lawfirm.listeners.ExtentTestListener.class)
public class BaseTest {
 public WebDriver driver; protected String formUrl;
 @BeforeMethod public void setUp(){new File("reports").mkdirs();new File("screenshots").mkdirs();ChromeOptions o=new ChromeOptions();if(Boolean.getBoolean("headless"))o.addArguments("--headless=new");o.addArguments("--window-size=1440,1000");driver=new ChromeDriver(o);driver.manage().window().maximize();formUrl=System.getProperty("baseUrl",Path.of("demo-app","client-intake.html").toAbsolutePath().toUri().toString());}
 @AfterMethod(alwaysRun=true) public void tearDown(){if(driver!=null)driver.quit();}
}