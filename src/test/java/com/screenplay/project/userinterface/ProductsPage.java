package com.screenplay.project.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class ProductsPage extends PageObject  {

    public static final Target TITLE_PRODUCTS = Target.the("Products").located(By.cssSelector("span.title"));
    public static final Target CART_BADGE = Target.the("Password").located(By.cssSelector(".shopping_cart_badge"));
    public static final Target BUTTON_CART = Target.the("Password").located(By.id("shopping_cart_container"));
    public static final Target BUTTON_ADD_BACKPACK = Target.the("Add to cart").located(By.id("add-to-cart-sauce-labs-backpack"));
    public static final Target BUTTON_REMOVE_BACKPACK = Target.the("Remove").located(By.id("remove-sauce-labs-backpack"));
    public static final Target MENU_BUTTON = Target.the("Open Menu").located(By.id("react-burger-menu-btn"));
    public static final Target LOGOUT_LINK = Target.the("Logout").located(By.id("logout_sidebar_link"));


}
