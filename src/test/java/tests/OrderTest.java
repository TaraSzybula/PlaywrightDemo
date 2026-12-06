package tests;

import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class OrderTest extends BaseTest {

    @Test
    public void testOne() {
        page.setContent("<h1>Order page</h1>");

        assertThat(page.getByRole(AriaRole.HEADING)).hasText("Order page");
    }

    @Test
    public void testTwo() {
        page.setContent("<button>Submit</submit>");

        assertThat(page.getByRole(AriaRole.BUTTON)).isVisible();
    }
}
