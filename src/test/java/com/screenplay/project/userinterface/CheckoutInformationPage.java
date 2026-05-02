package com.screenplay.project.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutInformationPage extends PageObject {
    public static final Target INPUT_FIRST_NAME = Target.the("First Name").located(By.id("first-name"));
    public static final Target INPUT_LAST_NAME = Target.the("Last Name").located(By.id("last-name"));
    public static final Target INPUT_POSTAL_CODE = Target.the("Zip/Postal Code").located(By.id("postal-code"));
    public static final Target BUTTON_CONTINUE = Target.the("Continue").located(By.id("continue"));
    public static final Target LABEL_ERROR = Target.the("Error: First Name is required").located(By.cssSelector("[data-test='error']"));
}