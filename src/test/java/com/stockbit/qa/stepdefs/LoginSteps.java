package com.stockbit.qa.stepdefs;

import com.stockbit.qa.pages.CartPage;
import com.stockbit.qa.pages.LoginPage;
import com.stockbit.qa.pages.ProductsPage;
import com.stockbit.qa.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class LoginSteps { // Tetap menggunakan nama LoginSteps agar Runner tidak perlu diubah
    private ProductsPage productsPage;
    private CartPage cartPage;
    private LoginPage loginPage;

    // Hook untuk setup driver sebelum setiap skenario
    @Before
    public void setup() {
        productsPage = new ProductsPage(DriverFactory.setupDriver());
        cartPage = new CartPage(DriverFactory.setupDriver());
        loginPage = new LoginPage(DriverFactory.setupDriver());
    }

    @Given("User is on the Home Screen")
    public void user_is_on_the_home_screen() {
        // Verifikasi bahwa aplikasi berada di halaman Produk (Home Screen)
        Assert.assertTrue("Products list page did not load after launch.", productsPage.isProductsTitleDisplayed());
    }
    
    @When("User adds an item to the cart")
    public void user_adds_an_item_to_the_cart() {
        productsPage.clickAddToCart();
    }

    @When("User navigates to the Cart page")
    public void user_navigates_to_the_cart_page() {
        productsPage.clickCartIcon();
    }

    @When("User proceeds to Checkout")
    public void user_proceeds_to_checkout() {
        cartPage.clickCheckout();
    }
    
    @When("User logs in with valid custom credentials")
    public void user_logs_in_with_valid_custom_credentials() {
        Assert.assertTrue("Login Page did not appear after clicking Checkout.", loginPage.isLoginPageDisplayed());
        
        // Menggunakan data kustom yang Anda berikan
        loginPage.inputUsername("bod@example.com");
        loginPage.inputPassword("10203040");
        loginPage.clickLoginButton();
    }

    @Then("The cart count should be {string}")
    public void the_cart_count_should_be(String expectedCount) {
        // Verifikasi count (Asumsi cart page tidak langsung terbuka, jadi klik icon lagi)
        productsPage.clickCartIcon();
        Assert.assertEquals("Cart item count is incorrect.", expectedCount, cartPage.getCartCount());
    }

    @Then("User should be redirected to the Products title screen")
    public void user_should_be_redirected_to_the_products_title_screen() {
         Assert.assertTrue("User was not redirected back to Products page after action.", productsPage.isProductsTitleDisplayed());
    }

    // Hook untuk teardown driver setelah setiap skenario
    @After
    public void tearDown() {
        DriverFactory.tearDown();
    }
}