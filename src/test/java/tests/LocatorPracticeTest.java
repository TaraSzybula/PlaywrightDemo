package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;

public class LocatorPracticeTest extends BaseTest {

    private static final String USER_NAME = "Alex";
    private static final String EMAIL = "exampleemail@mail.tm";

    @Test
    void shouldDisplayGreetingAfterClick() {

        //arrange
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                <body>

                    <label>
                        Full Name
                        <input id="name" type="text" />
                    </label>
                
                    <button type="button">Sign In</button>
                
                    <button type="button"
                        onclick="document.getElementById('result').textContent = 'Hello, ' + document.querySelector('label').control.value">
                        Greet
                    </button>
                
                    <span>Welcome, John</span>
                
                    <p id="result" role="status"></p>
                </body>
                </html>
                """);

        //act
        page.getByLabel("Name").fill(USER_NAME);
//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Greet")).click();
        page.getByRole(AriaRole.BUTTON).click();

        //assert
        assertThat(page.getByRole(AriaRole.STATUS)).hasText(String.format("Hello, %s", USER_NAME));
        assertThat(page.getByText("Welcome, John")).isVisible();
    }

    @Test
    void shouldDisplaySpecifiedEmailAfterClick() {
        //arrange
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                <body>

                    <label for="email">Email</label>
                    <input type="email" id="email" name="email">
                
                    <button type="button"
                        onclick="document.getElementById('result').textContent = 'Your email is ' + document.getElementById('email').value">
                        Show Email
                    </button>
                
                    <p id="result" role="status"></p>
                </body>
                </html>
                """);
        page.getByLabel("Email").fill(EMAIL);

        //act
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Show Email")).click();

        //assert
        assertThat(page.getByRole(AriaRole.STATUS)).hasText(String.format("Your email is %s", EMAIL));
    }
}
