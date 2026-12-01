package co.com.choucair.saucedemo.tasks;

import co.com.choucair.saucedemo.models.SortOrder;
import co.com.choucair.saucedemo.userinterfaces.InventoryPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

public class SortProducts {

    private SortProducts() {
    }

    public static Performable by(SortOrder order) {
        return Task.where("{0} ordena los productos por " + order.visibleText(),
                SelectFromOptions.byVisibleText(order.visibleText()).from(InventoryPage.SORT_DROPDOWN));
    }
}
