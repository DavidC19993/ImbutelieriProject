package imbutPages;

import imbutUtils.LoggerUtil;
import methodsImbutelieri.ElementsMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPageImbut {
    public WebDriver driver;
    private ElementsMethod elementsMethod;

    public ProductPageImbut(WebDriver driver) {
        this.driver = driver;
        this.elementsMethod = new ElementsMethod(driver);
        PageFactory.initElements(driver, this);
    }

    // Elemente
    // Meniul 'CATEGORII'
    @FindBy(xpath = "//div[contains(@class,'left')]//*[contains(text(),'Categorii')]")
    private WebElement categoriiElement;

    // Submeniul 'Borcane'
    @FindBy(xpath = "//a[contains(@class,'a-top-link a-item')]//span[contains(text(),'Borcane')]")
    private WebElement borcaneElement;

    // Produsul 'Borcan Amfora'
    @FindBy(xpath = "//a[normalize-space()='Borcan 106 ml Amfora']")
    private WebElement amforaElement;

    // Field 'Cantitate'
    @FindBy(id = "input-quantity")
    private WebElement cantitateElement;

    // Buton '+adauga in cos'
    @FindBy(id = "button-cart")
    private WebElement addCosElement;

    // Verificare 'cos'
    @FindBy(id = "cart")
    private WebElement iconCosElement;

    // Stergere produs din Cos
    @FindBy(id = "icon-delete")
    private WebElement buttonDeleteElement;

    // Total afisat langa iconita cosului
    @FindBy(id = "cart-total")
    private WebElement cartTotalElement;

    // Actiuni
    // Click pe meniul 'CATEGORII'
    public void clickCategoriiElement() {
        LoggerUtil.infoLog("Opening Categories menu");
        elementsMethod.clickElement(categoriiElement);
    }

    // Click pe submeniul 'Borcane'
    public void clickBorcaneElement() {LoggerUtil.infoLog("Selecting Borcane submenu");
        elementsMethod.clickElement(borcaneElement);
    }

    // Click pe produsul 'Borcan Amfora'
    public void clickAmforaElement() {LoggerUtil.infoLog("Opening product page");
        elementsMethod.clickElement(amforaElement);
    }

    // Completare in field 'Cantitate'
    public void setQuantityElement(String quantity) {LoggerUtil.infoLog("Updating quantity");
        elementsMethod.fillElement(cantitateElement, quantity);
    }

    // Click pe Buton '+adauga in cos'
    public void clickAddToCartElement() {LoggerUtil.infoLog("Adding product to cart");
        elementsMethod.clickElement(addCosElement);
    }

    // Verific 'cos'
    public void openCartElement() {LoggerUtil.infoLog("Checking products in cart");
        elementsMethod.clickElement(iconCosElement);
    }

    // Sterg produsul din Cos
    public void deleteProductElement() {LoggerUtil.infoLog("Removing product from cart");
        elementsMethod.clickElement(buttonDeleteElement);
    }

    // Citesc valoarea curenta din field-ul 'Cantitate'
    public String getQuantityValue() {
        return cantitateElement.getAttribute("value");
    }

    // Citesc textul afisat pe iconita cosului
    public String getCartTotalText() {
        elementsMethod.waitVisibleElement(cartTotalElement);
        return cartTotalElement.getText();
    }

    // Verific daca produsul cu denumirea data este afisat in lista din cos
    public boolean isProductInCart(String productName) {
        try {
            WebElement productInCart = driver.findElement(
                    By.xpath("//td//a[contains(text(),'" + productName + "')]"));
            return productInCart.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Verific daca cosul a ramas gol dupa stergere
    public boolean isCartEmpty() {
        elementsMethod.waitVisibleElement(cartTotalElement);
        return cartTotalElement.getText().contains("0");
    }
}








