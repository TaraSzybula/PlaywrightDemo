package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import org.assertj.core.api.Assertions;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.*;

public class CustomerTableTest extends BaseTest {

    private static final String CUSTOMER_EMAIL = "jdoe@hotmail.com";

    @Test
    void shouldDisplayFourCustomers() {

        page.navigate("https://the-internet.herokuapp.com/tables");

        Locator customerTable = page.locator("#table2");

        Locator customerTableRows = customerTable.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHas(page.getByRole(AriaRole.CELL))
                );

        assertThat(customerTableRows).hasCount(4);
    }

    @Test
    void shouldContainUniqueCustomerByEmail() {

        page.navigate("https://the-internet.herokuapp.com/tables");

        Locator customerTable = page.locator("#table2");

        Locator targetCustomerRow = customerTable.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHas(page
                                .getByRole(AriaRole.CELL)
                                .getByText(CUSTOMER_EMAIL, new Locator.GetByTextOptions().setExact(true))
                        )
                );

        assertThat(targetCustomerRow).hasCount(1);
    }

    @Test
    void shouldDisplayExpectedCustomerDetails() {

        page.navigate("https://the-internet.herokuapp.com/tables");

        Locator customerTable = page.locator("#table2");

        Locator targetCustomerRow = customerTable.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHas(page
                                .getByRole(AriaRole.CELL)
                                .getByText(CUSTOMER_EMAIL, new Locator.GetByTextOptions().setExact(true))
                        )
                );

        List<String> targetCustomerRowData = List.of(
                targetCustomerRow.locator(".last-name").textContent(),
                targetCustomerRow.locator(".first-name").textContent(),
                targetCustomerRow.locator(".email").textContent(),
                targetCustomerRow.locator(".dues").textContent()
        );

        Assertions.assertThat(targetCustomerRowData).containsExactly(
                "Doe",
                "Jason",
                "jdoe@hotmail.com",
                "$100.00"
        );

        assertThat(targetCustomerRow.locator(".last-name")).hasText("Doe");
        assertThat(targetCustomerRow.locator(".first-name")).hasText("Jason");
        assertThat(targetCustomerRow.locator(".email")).hasText("jdoe@hotmail.com");
        assertThat(targetCustomerRow.locator(".dues")).hasText("$100.00");
    }

    @Test
    void shouldDisplayExpectedCustomerEmails() {
        page.navigate("https://the-internet.herokuapp.com/tables");

        Locator customerTable = page.locator("#table2");

        Locator customerTableRows = customerTable.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHas(page.getByRole(AriaRole.CELL))
                );

        List<String> customerTableEmails = customerTableRows.locator(".email")
                .allTextContents();

        Assertions.assertThat(customerTableEmails).hasSize(4);
        Assertions.assertThat(customerTableEmails).containsExactlyInAnyOrder(
                "jsmith@gmail.com",
                "fbach@yahoo.com",
                "jdoe@hotmail.com",
                "tconway@earthlink.net"
        );
    }

    @Test
    void shouldHaveExpectedCustomerEditLink() {

        page.navigate("https://the-internet.herokuapp.com/tables");

        Locator customerTable = page.locator("#table2");

        Locator targetCustomerRow = customerTable.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHasText(CUSTOMER_EMAIL)
                );

        String targetCustomerRowEdit = targetCustomerRow.getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Edit"))
                .getAttribute("href");

        Assertions.assertThat(targetCustomerRowEdit).isEqualTo("#edit");
    }

    @Test
    void shouldHaveSortedByDuesAscending() throws ParseException {

        page.navigate("https://the-internet.herokuapp.com/tables");

        Locator customerTable = page.locator("#table2");

        Locator customerTableDueHeader = customerTable.getByRole(AriaRole.ROW)
                .getByRole(AriaRole.COLUMNHEADER)
                .filter(
                        new Locator.FilterOptions().setHasText("Due")
                        );

        Locator customerTableRows = customerTable.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHas(page.getByRole(AriaRole.CELL))
                );

        List<String> customerTableDueAmounts = customerTableRows.locator(".dues")
                .allTextContents();

        customerTableDueHeader.click();

        assertThat(customerTableDueHeader).containsClass("headerSortDown");

        List<String> customerTableDueSortedAmounts = customerTableRows.locator(".dues")
                .allTextContents();

        List<BigDecimal> actualAmounts = new ArrayList<>();

        DecimalFormat format = (DecimalFormat) NumberFormat.getCurrencyInstance(Locale.US);
        format.setParseBigDecimal(true);

        for (var amount : customerTableDueSortedAmounts) {
            actualAmounts.add((BigDecimal) format.parse(amount));
        }

        BigDecimal actualTotal = actualAmounts.stream().reduce(BigDecimal.ZERO, BigDecimal::add);

        Assertions.assertThat(actualAmounts).isSorted();
        Assertions.assertThat(customerTableDueSortedAmounts).containsExactlyInAnyOrderElementsOf(customerTableDueAmounts);
        Assertions.assertThat(actualTotal).isEqualByComparingTo("251.00");
    }

    @Test
    void shouldHaveSortedByDuesDescending() throws ParseException {

        page.navigate("https://the-internet.herokuapp.com/tables");

        Locator customerTable = page.locator("#table2");

        Locator customerTableDueHeader = customerTable.getByRole(AriaRole.ROW)
                .getByRole(AriaRole.COLUMNHEADER)
                .filter(
                        new Locator.FilterOptions().setHasText("Due")
                );

        Locator customerTableRows = customerTable.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHas(page.getByRole(AriaRole.CELL))
                );

        List<String> customerTableDueAmounts = customerTableRows.locator(".dues")
                .allTextContents();

        customerTableDueHeader.click();
        assertThat(customerTableDueHeader).containsClass("headerSortDown");

        customerTableDueHeader.click();
        assertThat(customerTableDueHeader).containsClass("headerSortUp");

        List<String> customerTableDueSortedAmounts = customerTableRows.locator(".dues")
                .allTextContents();

        List<BigDecimal> actualAmounts = new ArrayList<>();

        DecimalFormat format = (DecimalFormat) NumberFormat.getCurrencyInstance(Locale.US);
        format.setParseBigDecimal(true);

        for (var amount : customerTableDueSortedAmounts) {
            actualAmounts.add((BigDecimal) format.parse(amount));
        }

        BigDecimal actualTotal = actualAmounts.stream().reduce(BigDecimal.ZERO, BigDecimal::add);

        Assertions.assertThat(actualAmounts).isSortedAccordingTo(Comparator.reverseOrder());
        Assertions.assertThat(customerTableDueSortedAmounts).containsExactlyInAnyOrderElementsOf(customerTableDueAmounts);
        Assertions.assertThat(actualTotal).isEqualByComparingTo("251.00");
    }
}
