package org.PageClassLayer;

import org.BaseTestLayer.BaseTestClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import static org.BaseTestLayer.BaseTestClass.driver;

public class loginPageTestClass1 extends BaseTestClass {

    WebElement usernameInput = driver.findElement(By.xpath("//*[@id='user-name']"));
    WebElement passwordInput = driver.findElement(By.id("password"));
    WebElement loginButton = driver.findElement(By.id("login-button"));
}



