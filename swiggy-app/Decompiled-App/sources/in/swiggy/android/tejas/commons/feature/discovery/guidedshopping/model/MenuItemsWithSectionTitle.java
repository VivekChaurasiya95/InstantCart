package in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model;

import androidx.activity.a;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MenuItemsWithSectionTitle;", "", EntityTileTextContainer.TITLE, "", "menuItems", "", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getMenuItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MenuItemsWithSectionTitle {

    @NotNull
    private final List<MenuItem> menuItems;

    @NotNull
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public MenuItemsWithSectionTitle(@NotNull String str, @NotNull List<? extends MenuItem> list) {
        str.getClass();
        list.getClass();
        this.title = str;
        this.menuItems = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MenuItemsWithSectionTitle copy$default(MenuItemsWithSectionTitle menuItemsWithSectionTitle, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = menuItemsWithSectionTitle.title;
        }
        if ((i2 & 2) != 0) {
            list = menuItemsWithSectionTitle.menuItems;
        }
        return menuItemsWithSectionTitle.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<MenuItem> component2() {
        return this.menuItems;
    }

    @NotNull
    public final MenuItemsWithSectionTitle copy(@NotNull String title, @NotNull List<? extends MenuItem> menuItems) {
        title.getClass();
        menuItems.getClass();
        return new MenuItemsWithSectionTitle(title, menuItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuItemsWithSectionTitle)) {
            return false;
        }
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = (MenuItemsWithSectionTitle) other;
        return Intrinsics.e(this.title, menuItemsWithSectionTitle.title) && Intrinsics.e(this.menuItems, menuItemsWithSectionTitle.menuItems);
    }

    @NotNull
    public final List<MenuItem> getMenuItems() {
        return this.menuItems;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.menuItems.hashCode() + (this.title.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return a.j("MenuItemsWithSectionTitle(title=", this.title, ", menuItems=", this.menuItems, ")");
    }
}
