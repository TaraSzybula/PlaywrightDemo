package tests;

import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.Locator;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import framework.BaseTest;
import org.testng.annotations.Test;

public class UpdateUserNameTest extends BaseTest {

    private static final String NAME = "Alex";

    @Test(description = "User name preview update")
    void shouldUpdatePreviewNameOnInput() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <script>
                            let name;
                        
                            function updateUserNamePreview() {
                                name = document.getElementById('name').value;
                
                                if (name.length === 0) {
                                    document.getElementById('currentusernameoutput').textContent = 'Please, enter your name';
                                } else {
                                    document.getElementById('currentusernameoutput').textContent = 'Hello, ' + name;
                                }
                            }
                            
                            function updatePreviousUserNameView() {
                                if (name) {
                                    document.getElementById('previoususernameoutput').textContent = name;
                                }
                            }
                        </script>
                    </head>
                    <body>
                        <form>
                            <div id="username">
                                <label for="name">Name: </label>
                                <input id="name" type="text" oninput="updateUserNamePreview()" onchange="updatePreviousUserNameView()">
                                <p id="keydowneventcounter" role="status"><code>keydown</code> counter: <span id="keydowneventcountervalue">0</span></p>
                            </div>
                        </form>
                        <div id="currentusernamepreview">
                            <p id="currentusernamedynamicparagraph">Preview: <span id="currentusernameoutput">Please, enter your name</span></p>
                        </div>
                        <div id="previoususernameview">
                            <p id="previoususernamedynamicparagraph">Previous name: <span id="previoususernameoutput">Please, provide at least one name</span></p>
                        </div>
                        <script>
                            const nameInput = document.getElementById('name');
                            
                            function increaseKeyDownCounter() {
                                let counterValue = document.getElementById('keydowneventcountervalue').textContent;
                                counterValue++;
                                document.getElementById('keydowneventcountervalue').textContent = counterValue;
                            }
    
                            nameInput.addEventListener('keydown', (event) => {
                                increaseKeyDownCounter();
                            });
                        </script>
                    </body>
                </html>
                """);

        Locator nameInput = page.getByLabel("Name");
        Locator currentNameSpan = page.getByRole(AriaRole.PARAGRAPH)
                .filter(new Locator.FilterOptions().setHasText("Preview"))
                .locator("#currentusernameoutput");

        nameInput.fill(NAME);

        assertThat(nameInput).hasValue(NAME);
        assertThat(currentNameSpan).hasText(String.format("Hello, %s", NAME));
    }

    @Test(description = "Previously provided user name is kept on change")
    void shouldStorePreviousNameOnChange() {
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <script>
                            let name;
                        
                            function updateUserNamePreview() {
                                name = document.getElementById('name').value;
                
                                if (name === '') {
                                    document.getElementById('currentusernameoutput').textContent = 'Please, enter your name';
                                } else {
                                    document.getElementById('currentusernameoutput').textContent = 'Hello, ' + name;
                                }
                            }
                            
                            function updatePreviousUserNameView() {
                                if (name) {
                                    document.getElementById('previoususernameoutput').textContent = name;
                                }
                            }
                        </script>
                    </head>
                    <body>
                        <form onsubmit="event.preventDefault()">
                            <div id="username">
                                <label for="name">Name: </label>
                                <input id="name" type="text" oninput="updateUserNamePreview()" onchange="updatePreviousUserNameView()">
                            </div>
                        </form>
                        <div id="currentusernamepreview">
                            <p id="currentusernamedynamicparagraph">Preview: <span id="currentusernameoutput">Please, enter your name</span></p>
                        </div>
                        <div id="previoususernameview">
                            <p id="previoususernamedynamicparagraph">Previous name: <span id="previoususernameoutput">Please, provide at least one name</span></p>
                        </div>
                    </body>
                </html>
                """);

        Locator nameInput = page.getByLabel("Name");
        Locator previousNameSpan = page.getByRole(AriaRole.PARAGRAPH)
                .filter(new Locator.FilterOptions().setHasText("Previous"))
                .locator("#previoususernameoutput");

        nameInput.fill(NAME);
        nameInput.press("Tab");

        nameInput.fill(NAME + NAME);

        assertThat(previousNameSpan).hasText(NAME);
    }
}
