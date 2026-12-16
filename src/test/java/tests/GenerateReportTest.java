package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import framework.BaseTest;
import org.testng.annotations.Test;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class GenerateReportTest extends BaseTest {

    @Test
    void checkReportIsReadyAppearsAfterGeneration() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Generate Report</title>
                        <style>
                            .details {
                                font-size:12px;
                            }
                            #result {
                                display: none;
                            }
                        </style>
                    </head>
                    <body>
                        <div>
                           <form>
                                <div>
                                    <h2>Generate report</h2>
                                    <span class="details">Generate a report based on the selected data</span>
                                </div>
                                <button id="generate" type="button">Generate</button>
                           </form>
                        </div>
                        <div>
                            <p id="result" role="status"></p>
                        </div>
                        <script>
                            const generateReportButton = document.getElementById('generate');
                            const generateReportStatus = document.getElementById('result');
                            
                            function updateReportGenerationStatus() {
                               generateReportStatus.style.display = "block";
                               generateReportStatus.textContent = 'Report is ready';
                            }
                            
                            generateReportButton.addEventListener('click', (event) => {
                                setTimeout(updateReportGenerationStatus, 8000);
                            });
                        </script>
                   </body>
                </html>
                """);
        Locator result = page.getByRole(AriaRole.STATUS);
        Locator generateButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Generate"));

        generateButton.click();

//        long startTimeStateQuery = System.nanoTime();
//        result.isVisible();
//        long endTimeStateQuery = System.nanoTime();
//        System.out.println("State query isVisible() took " + (endTimeStateQuery - startTimeStateQuery) + " nanoseconds");

//        long startTimeExplicitWaiting = System.nanoTime();
//        result.waitFor(new Locator.WaitForOptions().setTimeout(1_000));
//        long endTimeExplicitWaiting = System.nanoTime();
//        System.out.println("Explicit waiting waitFor() took " + (endTimeExplicitWaiting - startTimeExplicitWaiting) + " nanoseconds");

//        long startTimeAutoWaitingAssertion = System.nanoTime();
//        PlaywrightAssertions.assertThat(result).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(1_000));
//        long endTimeAutoWaitingAssertion = System.nanoTime();
//        System.out.println("Auto-waiting assertion assertThat().isVisible() took " + (endTimeAutoWaitingAssertion - startTimeAutoWaitingAssertion) + " nanoseconds");

//        PlaywrightAssertions.assertThat(result).isVisible();
        PlaywrightAssertions.assertThat(result).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10_000));
    }
}
