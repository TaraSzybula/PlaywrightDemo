package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DynamicallyLoadedPageTest extends BaseTest {

    private static final String RESULT_TEXT = "Hello World!";

    @Test
    void shouldShowResultAfterClickingStartButton() {
        page.navigate("https://the-internet.herokuapp.com/dynamic_loading/2");

        Locator startButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Start"));

        startButton.click();
        Locator result = page.locator("#finish");
//        result.waitFor();


        long locatorResolveStartTime = System.nanoTime();
        String resultText = result.innerText();
        long locatorResolveEndTime = System.nanoTime();

        System.out.println(locatorResolveEndTime - locatorResolveStartTime);
        System.out.println(resultText);

        Assertions.assertThat(resultText).isEqualTo(RESULT_TEXT);

//        Locator result = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(RESULT_TEXT).setExact(true));
//        result.waitFor();
//
//        String resultText = result.innerText();
    }

}
