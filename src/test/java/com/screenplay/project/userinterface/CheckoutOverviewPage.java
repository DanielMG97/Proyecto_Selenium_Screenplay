package com.screenplay.project.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class CheckoutOverviewPage extends PageObject {
    public static final Target TITLE_OVERVIEW = Target.the("Checkout: Overview").located(By.cssSelector("span.title"));
    public static final Target SUMMARY_TOTAL = Target.the("Total: $").located(By.cssSelector(".summary_total_label"));
    public static final Target BUTTON_FINISH = Target.the("Finish").located(By.id("finish"));
    public static final Target BUTTON_CANCEL = Target.the("Cancel").located(By.id("cancel"));
}
