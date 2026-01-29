package com.seleniumScenarios.scripts;
//import org.junit.jupiter.api.Assertions;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

//import com.ListMethods.Libtest.listMethods;
import com.seleniumSenarios.lib1.seleniumScenarios1;

public class seleniumScenarios2_Access {
	WebDriver driver=new FirefoxDriver();
    seleniumScenarios1 ssc=new  seleniumScenarios1();
 // @Test
//  public void f()throws InterruptedException{
//  	ssc.init(driver);
//  	List<String>FinalOptions=ssc.searchOptions();
//  	System.out.println(FinalOptions);
//  };
//  @Test
//  public void f1()throws InterruptedException{
//  	ssc.init(driver);
//  	List<String>FinalOptions=ssc.columnData();
//  	System.out.println(FinalOptions);
//  };
 // @Test
//  public void f2()throws InterruptedException{
//  	ssc.init(driver);
//  	List<String>FinalOptions=ssc.rowData();
//  	System.out.println(FinalOptions);
//  };
    //@Test
//  public void Extract_Drop_Down_Data()throws InterruptedException{
//	ssc.init(driver);
//	List<WebElement>FinalOptions=ssc.Select_Drop_List_Data();
//	System.out.println(FinalOptions);
//};
//public void f() throws InterruptedException{
//	ssc.init(driver);
//	ssc.SelectByIndexTest();
//	
//};
//    @Test
//    public void ExtractAlert() throws InterruptedException{
//    	ssc.init(driver);
//    	String actAlert=ssc.Extract_HandleAlert();
//    	System.out.println("alert message is:"+actAlert);
//    }
    @Test
    public void dragsToElement() throws InterruptedException  {
        driver.get("https://jqueryui.com/droppable/");
        Thread.sleep(2000);
        driver.switchTo().frame(0);
        WebElement draggable = driver.findElement(By.id("draggable"));
        WebElement droppable = driver.findElement(By.id("droppable"));
        Actions act1=new Actions(driver);
        Thread.sleep(2000);
       
              //  act1.dragAndDrop(draggable, droppable).perform();

    //    Assertions.assertEquals("dropped", driver.findElement(By.id("drop-status")).getText());
                act1.clickAndHold(draggable).moveToElement(droppable).release().perform();  
        //act1.clickAndHold(draggable).moveToElement(droppable).release().build().perform();  
                }
  } 

