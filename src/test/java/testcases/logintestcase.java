package testcases;

import Baseclass.baseClass;
import PageObjectModel.*;
import org.testng.annotations.Test;

public class logintestcase extends baseClass {

    @Test(priority = 1)
    public void login() {

        loginFunctionality logintab = new loginFunctionality(driver, loginFunctionality.class);
        logintab.setloginFunctionality("standard_user", "secret_sauce");

    }

    @Test(priority = 2)
    public void addcart(){
        addtoCartFunctionality addtocart =  new addtoCartFunctionality(driver);
        addtocart.scrollToPageEnd();
        addtocart.setaddtocart();
    }

    @Test(priority = 3)
    public void shoppingcart(){
        goToShoppingCartFunctionality shop = new goToShoppingCartFunctionality(driver, goToShoppingCartFunctionality.class);
        shop.setgoToShoppingCartFunctionality();
        shop.detailsfill("jyotishna","rawat","122001");
    }


    @Test(priority = 4)
    public void paymentcart(){
      paymentFunctionality payment = new paymentFunctionality(driver);
      payment.setpaymentfunctionality();
    }

    @Test(priority = 5)
    public void aboutcart(){
     aboutFunctionality about = new aboutFunctionality(driver);
     about.setaboutFunctionality();
    }
}
