package com.screenplay.project.userinterface;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

@DefaultUrl("page:webdriver.base.url")
public class SauceLoginPage extends PageObject {

    public static final Target INPUT_USERNAME = Target.the("Username").located(By.id("user-name"));
    public static final Target INPUT_PASSWORD = Target.the("Password").located(By.id("password"));
    public static final Target BUTTON_LOGIN = Target.the("Login").located(By.id("login-button"));
    public static final Target LABEL_ERROR = Target.the("Mensaje de error").located(By.cssSelector("[data-test='error']"));


}
