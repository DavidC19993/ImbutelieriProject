package imbutelieriTests;

import imbutHooks.Hooks;
import imbutModels.ProductModel;
import imbutPages.ProductPageImbut;
import imbutUtils.JsonUtils;
import imbutUtils.LoggerUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductFlowTest extends Hooks {

    @Test(groups = {SuiteType.SMOKE, SuiteType.PRODUCT, SuiteType.REGRESSION})
    public void addProductToCartFlow() {
        ProductModel product = JsonUtils.getTestData().getProductData();
        acceptCookiesIfPresent();

        ProductPageImbut productPage = new ProductPageImbut(driver);

        productPage.clickCategoriiElement();
        productPage.clickBorcaneElement();
        productPage.clickAmforaElement();
        productPage.setQuantityElement(product.getQuantity());

        LoggerUtil.infoLog("Validating quantity");
        Assert.assertEquals(productPage.getQuantityValue(), product.getQuantity(),
                "Cantitatea NU a fost introdusa corect");

        productPage.clickAddToCartElement();

        LoggerUtil.infoLog("Validating product added to cart");
        Assert.assertTrue(productPage.getCartTotalText().contains("1"),
                "Produsul NU a fost adaugat in cos");

        productPage.openCartElement();

        LoggerUtil.infoLog("Validating cart content");
        Assert.assertTrue(productPage.isProductInCart(product.getProductName()),
                "Produsul NU este prezent in cos");

        productPage.deleteProductElement();

        LoggerUtil.infoLog("Validating product removed from cart");
        Assert.assertTrue(productPage.isCartEmpty(),
                "Produsul NU a fost eliminat din cos");

        LoggerUtil.infoLog("Product flow completed successfully");
    }
}
