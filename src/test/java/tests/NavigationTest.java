package tests;

import com.microsoft.playwright.Response;
import framework.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class NavigationTest extends BaseTest {

    private static final String PAGE_1 = "https://example.org/";
    private static final String PAGE_2 = "https://example.com/";
    private static final String PAGE_3 = "https://example.net/";

    @Test
    void shouldNavigateThroughHistoryAndReload() {
        page.navigate(PAGE_1);
        assertThat(page).hasURL(PAGE_1);

        page.navigate(PAGE_2);
        assertThat(page).hasURL(PAGE_2);

        page.goBack();
        assertThat(page).hasURL(PAGE_1);

        page.goForward();
        assertThat(page).hasURL(PAGE_2);

        page.reload();
        assertThat(page).hasURL(PAGE_2);
    }

    @Test
    void shouldReturnNullWhenNoBackHistoryExists() {
        assertThat(page).hasURL("about:blank");
        Response response = page.goBack();
        Assert.assertNull(response);
        assertThat(page).hasURL("about:blank");
    }

    @Test
    void shouldDiscardForwardHistoryAfterNewNavigation() {
        page.navigate(PAGE_1);
        page.navigate(PAGE_2);

        page.goBack();
        assertThat(page).hasURL(PAGE_1);

        page.navigate(PAGE_3);

        Response response = page.goForward();

        Assert.assertNull(response);
        assertThat(page).hasURL(PAGE_3);
    }
}
