package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;

public class NotificationsTest extends BaseTest {

    @Test(description = "")
    void checkNotificationStates() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Notifications</title>
                         <style>
                            #notificationb {
                                display: none
                            }
                            #notificationc {
                                visibility: hidden
                            }
                            #notificationd {
                                opacity: 0
                            }
                        </style>
                    </head>
                    <body>
                        <div id="container">
                            <div class="notification" id="notificationa">
                                <h3>Notification A</h3>
                                <span>Notification A text</span>
                                <button type="button">Dismiss</button>
                            </div>
                            <div class="notification" id="notificationb">
                                <h3>Notification B</h3>
                                <span>Notification B text</span>
                                <button type="button">Dismiss</button>
                            </div>
                            <div class="notification" id="notificationc">
                                <h3>Notification C</h3>
                                <span>Notification C text</span>
                                <button type="button">Dismiss</button>
                            </div>
                            <div class="notification" id="notificationd">
                                <h3>Notification D</h3>
                                <span>Notification D text</span>
                                <button type="button">Dismiss</button>
                            </div>
                            <div class="notification" id="notificatione">
                                <h3>Notification E</h3>
                                <span>Notification E text</span>
                                <button type="button">Dismiss</button>
                            </div>
                        </div>
                        <script>
                            let notificatione = document.getElementById('notificatione');
                            notificatione.remove();
                        </script>
                   </body>
                </html>
                """);

        var notifications = page.locator(".notification");
        var notificationA = page.locator("#notificationa");
        var notificationB = page.locator("#notificationb");
        var notificationC = page.locator("#notificationc");
        var notificationD = page.locator("#notificationd");
        var notificationE = page.locator("#notificatione");

        System.out.println(notifications.count());

        System.out.println("Notification A");
        System.out.println(notificationA.isVisible());
        System.out.println(notificationA.isHidden());
        System.out.println("");
        PlaywrightAssertions.assertThat(notificationA).isAttached();
        PlaywrightAssertions.assertThat(notificationA).isVisible();

        System.out.println("Notification B");
        System.out.println(notificationB.isVisible());
        System.out.println(notificationB.isHidden());
        System.out.println("");
        PlaywrightAssertions.assertThat(notificationB).isAttached();
        PlaywrightAssertions.assertThat(notificationB).isHidden();

        System.out.println("Notification C");
        System.out.println(notificationC.isVisible());
        System.out.println(notificationC.isHidden());
        System.out.println("");
        PlaywrightAssertions.assertThat(notificationC).isAttached();
        PlaywrightAssertions.assertThat(notificationC).isHidden();

        System.out.println("Notification D");
        System.out.println(notificationD.isVisible());
        System.out.println(notificationD.isHidden());
        System.out.println("");
        PlaywrightAssertions.assertThat(notificationD).isAttached();
        PlaywrightAssertions.assertThat(notificationD).isVisible();

        System.out.println("Notification E");
        System.out.println(notificationE.isVisible());
        System.out.println(notificationE.isHidden());
        System.out.println("");
        PlaywrightAssertions.assertThat(notificationE).not().isAttached();
        PlaywrightAssertions.assertThat(notificationE).isHidden();
    }

    @Test
    void checkNotificationIsClosedAfterClickingClose() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Notifications</title>
                        <style>
                            .details {
                                font-size: 12px;
                            }
                        </style>
                    </head>
                    <body>
                        <div id="container">
                            <div class="notification" id="notificationa">
                                <span>Notification A</span>
                                <span><button type="button" onclick="notificationa.style.visibility='hidden'">x</button></span>
                                <p class="details"><span>Notification A text</span></p>
                            </div>
                            <div class="notification" id="notificationb">
                                <span>Notification B</span>
                                <button type="button" onclick="notificationb.remove()">x</button>
                                <p class="details"><span>Notification B text</span></p>
                            </div>
                        </div>
                   </body>
                </html>
                """);

        Locator notificationA = page.locator("#notificationa");
        Locator notificationACloseButton = notificationA.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("x"));

        Locator notificationB = page.locator("#notificationb");
        Locator notificationBCloseButton = notificationB.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("x"));

        //act
        notificationACloseButton.click();
        notificationBCloseButton.click();

        //assert
        PlaywrightAssertions.assertThat(notificationA).isAttached();
        PlaywrightAssertions.assertThat(notificationA).isHidden();

        PlaywrightAssertions.assertThat(notificationB).not().isAttached();
        PlaywrightAssertions.assertThat(notificationB).isHidden();
    }
}
