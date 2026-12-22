package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class NewsletterSubscriptionPageTest extends BaseTest {

    private static final String NOT_SUBMITTED = "Not submitted";
    private static final String SUBMITTED = "Subscription submitted";
    private static final String VALID_EMAIL = "sibel5757@uberip.com";
    private static final String INVALID_EMAIL = "s";

    @Test
    void shouldNotSubmitFormWhenEmailIsEmpty() {

        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Subscribe Our Newsletter</title>
                    </head>
                    <body>
                        <div>
                           <form id="subscribenewsletterform" aria-label="Subscribe Newsletter Form">
                                <div>
                                    <div>
                                        <label for="email">Email</label>
                                        <input id="email" type="email" name="email" required>
                                    </div>
                                </div>
                                <button id="subscribe" type="submit">Subscribe</button>
                           </form>
                        </div>
                        <div>
                            <p id="result" role="status">Not submitted</p>
                        </div>
                        <script>
                            const subscribeNewsletterForm = document.getElementById('subscribenewsletterform');
                            const subscribeStatusElement = document.getElementById('result');
                            
                            subscribeNewsletterForm.addEventListener('submit', (event) => {
                                event.preventDefault();
                                subscribeStatusElement.textContent = "Subscription submitted";
                            });
                        </script>
                   </body>
                </html>
                """);

        Locator form = page.getByRole(AriaRole.FORM, new Page.GetByRoleOptions().setName("Subscribe Newsletter Form"));
        Locator emailInput = form.getByLabel("Email");
        Locator invalidEmailInput = emailInput.and(page.locator(":invalid"));
        Locator subscribeButton = form.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Subscribe"));

        Locator statusField = page.getByRole(AriaRole.STATUS);

        assertThat(emailInput).isEmpty();

        subscribeButton.click();

        assertThat(invalidEmailInput).hasCount(1);
        assertThat(subscribeButton).isEnabled();
        assertThat(statusField).hasText(NOT_SUBMITTED);
    }

    @Test
    void shouldNotSubmitFormWhenEmailIsInvalid() {

        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Subscribe Our Newsletter</title>
                    </head>
                    <body>
                        <div>
                           <form id="subscribenewsletterform" aria-label="Subscribe Newsletter Form">
                                <div>
                                    <div>
                                        <label for="email">Email</label>
                                        <input id="email" type="email" name="email" required>
                                    </div>
                                </div>
                                <button id="subscribe" type="submit">Subscribe</button>
                           </form>
                        </div>
                        <div>
                            <p id="result" role="status">Not submitted</p>
                        </div>
                        <script>
                            const subscribeNewsletterForm = document.getElementById('subscribenewsletterform');
                            const subscribeStatusElement = document.getElementById('result');
                            
                            subscribeNewsletterForm.addEventListener('submit', (event) => {
                                event.preventDefault();
                                subscribeStatusElement.textContent = "Subscription submitted";
                            });
                        </script>
                   </body>
                </html>
                """);

        Locator form = page.getByRole(AriaRole.FORM, new Page.GetByRoleOptions().setName("Subscribe Newsletter Form"));
        Locator emailInput = form.getByLabel("Email");
        Locator invalidEmailInput = emailInput.and(page.locator(":invalid"));
        Locator subscribeButton = form.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Subscribe"));

        Locator statusField = page.getByRole(AriaRole.STATUS);

        emailInput.fill(INVALID_EMAIL);
        subscribeButton.click();

        assertThat(emailInput).hasValue(INVALID_EMAIL);
        assertThat(invalidEmailInput).hasCount(1);
        assertThat(statusField).hasText(NOT_SUBMITTED);
    }

    @Test
    void shouldSubmitFormWhenEmailIsValid() {

        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Subscribe Our Newsletter</title>
                    </head>
                    <body>
                        <div>
                           <form id="subscribenewsletterform" aria-label="Subscribe Newsletter Form">
                                <div>
                                    <div>
                                        <label for="email">Email</label>
                                        <input id="email" type="email" name="email" required>
                                    </div>
                                </div>
                                <button id="subscribe" type="submit">Subscribe</button>
                           </form>
                        </div>
                        <div>
                            <p id="result" role="status">Not submitted</p>
                        </div>
                        <script>
                            const subscribeNewsletterForm = document.getElementById('subscribenewsletterform');
                            const subscribeStatusElement = document.getElementById('result');
                            
                            subscribeNewsletterForm.addEventListener('submit', (event) => {
                                event.preventDefault();
                                subscribeStatusElement.textContent = "Subscription submitted";
                            });
                        </script>
                   </body>
                </html>
                """);

        Locator form = page.getByRole(AriaRole.FORM, new Page.GetByRoleOptions().setName("Subscribe Newsletter Form"));
        Locator emailInput = form.getByLabel("Email");
        Locator validEmailInput = emailInput.and(page.locator(":valid"));
        Locator subscribeButton = form.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Subscribe"));

        Locator statusField = page.getByRole(AriaRole.STATUS);

        emailInput.fill(VALID_EMAIL);
        subscribeButton.click();

        assertThat(validEmailInput).hasCount(1);
        assertThat(statusField).hasText(SUBMITTED);
    }
}
