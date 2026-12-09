package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DeliveryOptionsTest extends BaseTest {

    @Test(description = "Check of delivery methods choosing")
    void checkNotificationOptionsStateChange() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Delivery Method</title>
                        <style>
                            .details {
                                font-size:12px;
                            }
                            .price {
                                float:right;
                            }
                        </style>
                    </head>
                    <body>
                        <fieldset>
                            <legend>Delivery method</legend>
                            <div>
                                <input type="radio" name="options" id="standard" value="standard" checked />
                                <label for="standard">Standard delivery</label>
                                <span class="details">3-5 business days</span>
                                <span class="price">$5</span>
                            </div>
                            <div>
                                <input type="radio" name="options" id="express" value="express" />
                                <label for="express">Express delivery</label>
                                <span class="details">1 business day</span>
                                <span class="price">$15</span>
                            </div>
                            <div>
                                <input type="radio" name="options" id="pickup" value="pickup" />
                                <label for="pickup">Pickup notifications</label>
                                <span class="details">Collect in store</span>
                                <span class="price">Free</span>
                            </div>
                        </fieldset>
                    </body>
                </html>
                """);

        //act
        Locator standardOption = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Standard"));
        Locator expressOption = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Express"));
        Locator pickupOption = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Pickup"));

        assertThat(standardOption).isChecked();
        expressOption.check();
        expressOption.uncheck();

        //assert
        assertThat(standardOption).not().isChecked();
        assertThat(expressOption).isChecked();
        assertThat(pickupOption).not().isChecked();
    }
}
