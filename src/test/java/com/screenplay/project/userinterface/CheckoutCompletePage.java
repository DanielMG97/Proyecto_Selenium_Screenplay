package com.screenplay.project.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class CheckoutCompletePage extends PageObject {
    public static final Target TITLE_COMPLETE = Target.the("Checkout: Complete!").located(By.cssSelector("span.title"));
    public static final Target LABEL_THANK_YOU = Target.the("Thank you for your order!").located(By.cssSelector(".complete-header"));
    public static final Target BUTTON_BACK_HOME = Target.the("Back Home").located(By.id("back-to-products"));

}
