package com.screenplay.project.userinterface;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("page:webdriver.base.url")
public class CartPage extends PageObject {
    public static final Target TITLE_YOUR_CART = Target.the("boton de mi cuenta").located(By.cssSelector("span.title"));
    public static final Target ITEM_NAME = Target.the("boton de mi cuenta").located(By.cssSelector(".inventory_item_name"));
    public static final Target BUTTON_CHECKOUT = Target.the("Enlace de Register").located(By.id("checkout"));
    public static final Target BUTTON_CONTINUE_SHOPPING = Target.the("Enlace de login").located(By.id("continue-shopping"));
}
