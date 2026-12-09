package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;

import org.testng.annotations.Test;

public class NotificationsSettingsTest extends BaseTest {

    @Test(description = "Email=true, SMS=false, Push=true")
    void checkNotificationOptionsStateChange() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Notification Settings page</title>
                    </head>
                    <body>
                        <fieldset>
                            <legend>Notification settings</legend>
                            <div>
                                <input type="checkbox" name="settings" id="email" value="email" />
                                <label for="email">Email notifications</label>
                                
                                <input type="checkbox" name="settings" id="sms" value="sms" checked />
                                <label for="sms">SMS notifications</label>
                                
                                <input type="checkbox" name="settings" id="push" value="push" />
                                <label for="push">Push notifications</label>
                            </div>
                        </fieldset>
                    </body>
                </html>
                """);

        //act
        Locator emailCheckbox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Email"));
        Locator smsCheckbox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("SMS"));
        Locator pushCheckbox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Push"));

        emailCheckbox.check();
        smsCheckbox.uncheck();
        pushCheckbox.check();

        //assert
        assertThat(emailCheckbox).isChecked();
        assertThat(smsCheckbox).not().isChecked();
        assertThat(pushCheckbox).isChecked();
    }

    @Test(description = "Check idempotency of click(), check(), uncheck()")
    void checkNotificationOptionsCheckUncheckClick() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Notification Settings page</title>
                    </head>
                    <body>
                        <fieldset>
                            <legend>Notification settings</legend>
                            <div>
                                <input type="checkbox" name="settings" id="email" value="email" />
                                <label for="email">Email notifications</label>
                
                                <input type="checkbox" name="settings" id="sms" value="sms" checked />
                                <label for="sms">SMS notifications</label>
                
                                <input type="checkbox" name="settings" id="push" value="push" />
                                <label for="push">Push notifications</label>
                            </div>
                        </fieldset>
                    </body>
                </html>
                """);

        //act
        Locator emailCheckbox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Email"));
        Locator smsCheckbox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("SMS"));
        Locator pushCheckbox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Push"));

        emailCheckbox.check();
        emailCheckbox.check();

        smsCheckbox.uncheck();
        smsCheckbox.uncheck();

        pushCheckbox.click();
        pushCheckbox.click();

        //assert
        assertThat(emailCheckbox).isChecked();
        assertThat(smsCheckbox).not().isChecked();
        assertThat(pushCheckbox).not().isChecked();
    }

    @Test(description = "Check checked and disabled checkbox is not accessible")
    void checkNotificationOptionsCheckedDisabledShouldThrowException() {

        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Notification Settings page</title>
                    </head>
                    <body>
                        <fieldset>
                            <legend>Notification settings</legend>
                            <div>
                                <input type="checkbox" name="settings" id="sms" value="sms" checked disabled/>
                                <label for="sms">SMS notifications</label>
                            </div>
                        </fieldset>
                    </body>
                </html>
                """);

        Locator emailCheckbox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("SMS"));

        emailCheckbox.click();


    }
}
