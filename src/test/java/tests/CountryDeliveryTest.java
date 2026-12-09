package tests;

import com.microsoft.playwright.Locator;
import framework.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CountryDeliveryTest extends BaseTest {

    @Test(description = "Choosing different option in shipping country selector")
    void checkShippingSelectChangesOption() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Shipping address</title>
                    </head>
                    <body>
                        <label for="shippingcountry">Shipping country</label>
                        <select id="shippingcountry" name="shippingcountry">
                            <option value="pl" selected>Poland</option>
                            <option value="de">Germany</option>
                            <option value="fr">France</option>
                            <option value="es">Spain</option>
                        </select>
                    </body>
                </html>
                """);

        Locator shippingCountrySelect = page.getByLabel("Shipping country");
        shippingCountrySelect.selectOption("de");

        assertThat(shippingCountrySelect).hasValue("de");
    }
}
