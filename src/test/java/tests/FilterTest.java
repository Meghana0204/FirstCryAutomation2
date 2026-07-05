package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import page.FilterPage;
import page.ProductPage;

public class FilterTest extends BaseClass {

    @Test
    public void verifyFilters() {

        ProductPage product = new ProductPage(driver);

        product.searchProduct("wet wipe");

        FilterPage filter = new FilterPage(driver);
        
        filter.applyBabyDiapersFilter();
        filter.printCurrentURL();
    }
}