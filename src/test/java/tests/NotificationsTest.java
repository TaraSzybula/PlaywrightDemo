package tests;

import com.microsoft.playwright.Locator;
import framework.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class NotificationsTest extends BaseTest {

    @Test(description = "")
    void checkNotificationStates() {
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
                                <button>Dismiss</button>
                            </div>
                            <div class="notification" id="notificationb">
                                <h3>Notification B</h3>
                                <span>Notification B text</span>
                                <button>Dismiss</button>
                            </div>
                            <div class="notification" id="notificationc">
                                <h3>Notification C</h3>
                                <span>Notification C text</span>
                                <button>Dismiss</button>
                            </div>
                            <div class="notification" id="notificationd">
                                <h3>Notification D</h3>
                                <span>Notification D text</span>
                                <button>Dismiss</button>
                            </div>
                            <div class="notification" id="notificatione">
                                <h3>Notification E</h3>
                                <span>Notification E text</span>
                                <button>Dismiss</button>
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

        Locator[] notificationsArray = new Locator[] {
                notificationA,
                notificationB,
                notificationC,
                notificationD,
                notificationE
        };

        System.out.println(notifications.count());

        checkDOMAvailability(notificationsArray);
        checkVisibility(notificationsArray);
    }

    private void checkDOMAvailability(Locator[] locators) {
        for (var locator : locators) {
            if (locator.isVisible()) {
                assertThat(locator).isAttached();
            }
            assertThat(locator).not().isAttached();
        }
    }

    private void checkVisibility(Locator[] locators) {
        for (var locator : locators) {
            if (locator.isVisible()) {
                assertThat(locator).isVisible();
            }
            assertThat(locator).isHidden();
        }
    }
}
