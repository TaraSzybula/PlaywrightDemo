package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.SelectOption;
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
                            <option value="pl" selected>Polska</option>
                            <option value="de">Niemcy</option>
                            <option value="fr">Francja</option>
                            <option value="es">Hiszpania</option>
                        </select>
                    </body>
                </html>
                """);

        Locator shippingCountrySelect = page.getByLabel("Shipping country");

        shippingCountrySelect.selectOption(
                new SelectOption().setValue("de")
        );
        assertThat(shippingCountrySelect).hasValue("de");
        shippingCountrySelect.selectOption(
                new SelectOption().setValue("pl")
        );

        shippingCountrySelect.selectOption(
                new SelectOption().setLabel("Germany")
        );
        assertThat(shippingCountrySelect).hasValue("de");
        shippingCountrySelect.selectOption(
                new SelectOption().setValue("pl")
        );

        shippingCountrySelect.selectOption(
                new SelectOption().setIndex(1)
        );
        assertThat(shippingCountrySelect).hasValue("de");
    }
}
