package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductLocatorTest extends BaseTest {

    private static final String PRODUCT = "Headphones Pro";

    @Test
    void shouldUpdateStatusMessageAfterClick() {
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <body>
                        <div id="products">
                            <ul>
                                <li>
                                    <img src="https://images.rawpixel.com/image_png_400/cHJpdmF0ZS9sci9pbWFnZXMvd2Vic2l0ZS8yMDIzLTA4L3Jhd3BpeGVsb2ZmaWNlMV9jdXRlXzNkX2lsbHVzdHJhdGlvbl9vZl9hX3N0YWNrX29mX2Jvb2tzX2lzb2xhdF81MjhhNmU5Ni0zZjllLTRlOGQtYmEyNy1lZGU3OWU0NTg0YTAucG5n.png" height=100 width=100 alt="notebook image"/>
                                    <h3>Notebook</h3>
                                    <p>$12</p>
                                    <button type="button" class="addtocart" onclick="document.getElementById('result').textContent = document.getElementsByTagName('h3')[0].innerText + ' is added to cart'">
                                        Add to cart
                                    </button>
                                </li>
                                <li>
                                    <img src="https://images.rawpixel.com/image_800/cHJpdmF0ZS9sci9pbWFnZXMvd2Vic2l0ZS8yMDIzLTAzL3B4MTU5NTE5OS1pbWFnZS0wMS1qb2IxNzc1LWxmNjcxdmJ3LmpwZw.jpg" height=100 width=100 alt="headphones image"/>
                                    <h3>Headphones</h3>
                                    <p>$89</p>
                                    <button type="button" class="addtocart" onclick="document.getElementById('result').textContent = document.getElementsByTagName('h3')[1].innerText + ' is added to cart'">
                                        Add to cart
                                    </button>
                                </li>
                                <li>
                                    <img src="https://images.rawpixel.com/image_800/cHJpdmF0ZS9sci9pbWFnZXMvd2Vic2l0ZS8yMDIzLTAzL3B4MTU5NTE5OS1pbWFnZS0wMS1qb2IxNzc1LWxmNjcxdmJ3LmpwZw.jpg" height=100 width=100 alt="headphones image"/>
                                    <h3>Headphones Pro</h3>
                                    <p>$189</p>
                                    <button style="opacity: 0" type="button" class="addtocart" onclick="document.getElementById('result').textContent = document.getElementsByTagName('h3')[2].innerText + ' is added to cart'">
                                        Add to cart
                                    </button>
                                </li>
                            </ul>
                        </div>
                        <div>
                            <p id="result" role="status"></p>
                        </div>
                    </body>
                </html>
                """);

        Locator buttonProductAddToCart = page.getByRole(AriaRole.LISTITEM)
                .filter(new Locator.FilterOptions().setHas(page.getByText(PRODUCT, new Page.GetByTextOptions().setExact(true))))
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add to cart"));
        buttonProductAddToCart.click();

        assertThat(page.getByRole(AriaRole.STATUS)).hasText(String.format("%s is added to cart", PRODUCT));
    }
}
