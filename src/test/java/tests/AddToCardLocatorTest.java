package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AddToCardLocatorTest extends BaseTest {

    @Test(description = "Auto-waiting в действии")
    void buttonIsClickedAfterIsEnabled() {

        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <style>
                            #cover {
                                height: 500px;
                                width: 500px;
                                position: absolute;
                                top: 0;
                                left: 0;
                            }
                        </style>
                        <script>
                            function changeProductCardState1() {
                                document.getElementById('status').textContent = 'Processing';
                                document.getElementById('process').textContent = 'Checking availability...';
                                document.getElementById('order').disabled = true;
                            }
                            setTimeout(changeProductCardState2, 2000);
                            
                            function changeProductCardState2() {
                                document.getElementById('status').textContent = 'Ready';
                                document.getElementById('process').textContent = 'Order ready for confirmation';
                                document.getElementById('order').disabled = false;
                            }
                            
                            function changeOverlappingDivHeight() {
                                document.getElementById('cover').style.height = '0px';
                            }
                            
                            setTimeout(changeOverlappingDivHeight, 10000);
                            
                            function changeProductCardState3() {
                                document.getElementById('status').textContent = 'Submitted';
                                document.getElementById('process').textContent = 'Order confirmed';
                                document.getElementById('order').disabled = true;
                            }
                        </script>
                    </head>
                    <body>
                        <div inert id="products">
                            <ul>
                                <li>
                                    <!-- <img src="https://images.rawpixel.com/image_png_400/cHJpdmF0ZS9sci9pbWFnZXMvd2Vic2l0ZS8yMDIzLTA4L3Jhd3BpeGVsb2ZmaWNlMV9jdXRlXzNkX2lsbHVzdHJhdGlvbl9vZl9hX3N0YWNrX29mX2Jvb2tzX2lzb2xhdF81MjhhNmU5Ni0zZjllLTRlOGQtYmEyNy1lZGU3OWU0NTg0YTAucG5n.png" height=100 width=100 alt="notebook image"/> -->
                                    <h3>Headphones Pro</h3>
                                    <p>$189</p>
                                    <button type="button" class="addtocart" onclick="document.getElementById('status').textContent = document.getElementsByTagName('h3')[0].innerText + ' is added to cart'">
                                        Add to cart
                                    </button>
                                </li>
                            </ul>
                        </div>
                        <div id="cover">
                        </div>
                        <div>
                            <fieldset>
                                <div>
                                    <table>
                                        <tr>
                                            <th><h2>Checkout</h2></th>
                                            <th><p id="status" class="status" role="status"></p></th>
                                        </tr>
                                        <tr>
                                            <td><label id="name">Headphones Pro</label></td>
                                            <td><label id="price">$189</label></td>
                                        </tr>
                                    </table>
                                </div>
                                <br>
                                <div>
                                    <label id="process" class="status" role="status"></label>
                                    <button disabled id="order" type="button" onclick="changeProductCardState3()">Place order</button>
                                </div>
                            </fieldset>
                        </div>
                    </body>
                </html>
                """);

        Locator buttonToPlaceOrder = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Place order"));
        buttonToPlaceOrder.click();

        assertThat(page.getByRole(AriaRole.STATUS).and(page.locator("#process"))).hasText("Order confirmed");
    }
}
