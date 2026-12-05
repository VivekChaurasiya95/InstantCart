package in.swiggy.android.tejas.commons.feature.listing.dish.model;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010$\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "Ljava/io/Serializable;", "menuItem", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItem;", "restaurant", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "itemAnalyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "restaurantAnalyticsData", "addButtonConfiguration", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/AddButtonConfiguration;", "<init>", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItem;Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/listing/dish/model/AddButtonConfiguration;)V", "getMenuItem", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItem;", "getRestaurant", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "setRestaurant", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;)V", "getItemAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getRestaurantAnalyticsData", "getAddButtonConfiguration", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/AddButtonConfiguration;", "parentHasTags", "", "getParentHasTags", "()Z", "setParentHasTags", "(Z)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ListingMenuItem implements Serializable {
    private final AddButtonConfiguration addButtonConfiguration;
    private final AnalyticsData itemAnalyticsData;

    @NotNull
    private final MenuItem menuItem;
    private boolean parentHasTags;

    @NotNull
    private Restaurant restaurant;
    private final AnalyticsData restaurantAnalyticsData;

    public ListingMenuItem(@NotNull MenuItem menuItem, @NotNull Restaurant restaurant, AnalyticsData analyticsData, AnalyticsData analyticsData2, AddButtonConfiguration addButtonConfiguration) {
        menuItem.getClass();
        restaurant.getClass();
        this.menuItem = menuItem;
        this.restaurant = restaurant;
        this.itemAnalyticsData = analyticsData;
        this.restaurantAnalyticsData = analyticsData2;
        this.addButtonConfiguration = addButtonConfiguration;
    }

    public static /* synthetic */ ListingMenuItem copy$default(ListingMenuItem listingMenuItem, MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, AnalyticsData analyticsData2, AddButtonConfiguration addButtonConfiguration, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            menuItem = listingMenuItem.menuItem;
        }
        if ((i2 & 2) != 0) {
            restaurant = listingMenuItem.restaurant;
        }
        if ((i2 & 4) != 0) {
            analyticsData = listingMenuItem.itemAnalyticsData;
        }
        if ((i2 & 8) != 0) {
            analyticsData2 = listingMenuItem.restaurantAnalyticsData;
        }
        if ((i2 & 16) != 0) {
            addButtonConfiguration = listingMenuItem.addButtonConfiguration;
        }
        AddButtonConfiguration addButtonConfiguration2 = addButtonConfiguration;
        AnalyticsData analyticsData3 = analyticsData;
        return listingMenuItem.copy(menuItem, restaurant, analyticsData3, analyticsData2, addButtonConfiguration2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MenuItem getMenuItem() {
        return this.menuItem;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AnalyticsData getItemAnalyticsData() {
        return this.itemAnalyticsData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnalyticsData getRestaurantAnalyticsData() {
        return this.restaurantAnalyticsData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AddButtonConfiguration getAddButtonConfiguration() {
        return this.addButtonConfiguration;
    }

    @NotNull
    public final ListingMenuItem copy(@NotNull MenuItem menuItem, @NotNull Restaurant restaurant, AnalyticsData itemAnalyticsData, AnalyticsData restaurantAnalyticsData, AddButtonConfiguration addButtonConfiguration) {
        menuItem.getClass();
        restaurant.getClass();
        return new ListingMenuItem(menuItem, restaurant, itemAnalyticsData, restaurantAnalyticsData, addButtonConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListingMenuItem)) {
            return false;
        }
        ListingMenuItem listingMenuItem = (ListingMenuItem) other;
        return Intrinsics.e(this.menuItem, listingMenuItem.menuItem) && Intrinsics.e(this.restaurant, listingMenuItem.restaurant) && Intrinsics.e(this.itemAnalyticsData, listingMenuItem.itemAnalyticsData) && Intrinsics.e(this.restaurantAnalyticsData, listingMenuItem.restaurantAnalyticsData) && Intrinsics.e(this.addButtonConfiguration, listingMenuItem.addButtonConfiguration);
    }

    public final AddButtonConfiguration getAddButtonConfiguration() {
        return this.addButtonConfiguration;
    }

    public final AnalyticsData getItemAnalyticsData() {
        return this.itemAnalyticsData;
    }

    @NotNull
    public final MenuItem getMenuItem() {
        return this.menuItem;
    }

    public final boolean getParentHasTags() {
        return this.parentHasTags;
    }

    @NotNull
    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    public final AnalyticsData getRestaurantAnalyticsData() {
        return this.restaurantAnalyticsData;
    }

    public int hashCode() {
        int iB = o6.b(this.restaurant, this.menuItem.hashCode() * 31, 31);
        AnalyticsData analyticsData = this.itemAnalyticsData;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        AnalyticsData analyticsData2 = this.restaurantAnalyticsData;
        int iHashCode2 = (iHashCode + (analyticsData2 == null ? 0 : analyticsData2.hashCode())) * 31;
        AddButtonConfiguration addButtonConfiguration = this.addButtonConfiguration;
        return iHashCode2 + (addButtonConfiguration != null ? addButtonConfiguration.hashCode() : 0);
    }

    public final void setParentHasTags(boolean z) {
        this.parentHasTags = z;
    }

    public final void setRestaurant(@NotNull Restaurant restaurant) {
        restaurant.getClass();
        this.restaurant = restaurant;
    }

    @NotNull
    public String toString() {
        return "ListingMenuItem(menuItem=" + this.menuItem + ", restaurant=" + this.restaurant + ", itemAnalyticsData=" + this.itemAnalyticsData + ", restaurantAnalyticsData=" + this.restaurantAnalyticsData + ", addButtonConfiguration=" + this.addButtonConfiguration + ")";
    }

    public /* synthetic */ ListingMenuItem(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, AnalyticsData analyticsData2, AddButtonConfiguration addButtonConfiguration, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(menuItem, restaurant, (i2 & 4) != 0 ? null : analyticsData, (i2 & 8) != 0 ? null : analyticsData2, (i2 & 16) != 0 ? null : addButtonConfiguration);
    }
}
