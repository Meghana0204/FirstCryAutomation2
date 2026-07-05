package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import page.ProductPage;

public class ProductTest extends BaseClass {

    @Test
    public void addProductToCartTest() throws InterruptedException {

        ProductPage product = new ProductPage(driver);

        product.searchProduct("wet wipe");

        product.addFirstProduct();
        Assert.assertEquals(product.getCartCount(), "1");

        product.addSecondProduct();
        Assert.assertEquals(product.getCartCount(), "2");

        product.addThirdProduct();
        Assert.assertEquals(product.getCartCount(), "3");
        
        Thread.sleep(10000);

        String cartCount = product.getCartCount();

        System.out.println("Returned Cart Count = " + cartCount);

        Assert.assertEquals(cartCount, "3");
        
        product.openCart();
        
        Thread.sleep(3000);
        
        product.removeFirstProduct();
        
        product.clickProceed();
    }
}