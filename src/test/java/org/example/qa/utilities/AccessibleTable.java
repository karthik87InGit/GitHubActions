package org.example.qa.utilities;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class AccessibleTable {
    private final Page page;
    private final Locator table;

    public AccessibleTable(Page page, Locator table) {
        this.page = page;
        this.table = table;
    }

    public String cellText(String rowName, String columnName) {
        Locator headers = table.getByRole(AriaRole.COLUMNHEADER);
        assertThat(table.getByRole(AriaRole.COLUMNHEADER,
                new Locator.GetByRoleOptions().setName(columnName).setExact(true))).hasCount(1);
        List<String> names = headers.allTextContents().stream().map(String::strip).toList();
        int index = names.indexOf(columnName);
        if (index < 0) {
            throw new AssertionError("Column '" + columnName + "' missing from headers " + names);
        }

        Locator row = table.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHas(
                page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName(rowName).setExact(true))));
        assertThat(row).hasCount(1);
        return row.getByRole(AriaRole.CELL).nth(index).innerText().strip();
    }
}
