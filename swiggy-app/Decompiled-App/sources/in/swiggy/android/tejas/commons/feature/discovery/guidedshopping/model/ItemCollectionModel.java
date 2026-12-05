package in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010=\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010@\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0092\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u0002022\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\fHÖ\u0001J\t\u0010G\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b,\u0010#R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006H"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/ItemCollectionModel;", "", "restaurant", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "menuItems", "", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItem;", "markerComms", "Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MarkerComms;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "totalItemCount", "", "totalItemPriceInPaise", "", "accessibilityInfo", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "menuItemsWithSectionTitle", "Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MenuItemsWithSectionTitle;", "collapseThreshold", "ctaData", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "widgetId", "", "<init>", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MarkerComms;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/Integer;Ljava/lang/Long;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MenuItemsWithSectionTitle;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;)V", "getRestaurant", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "getMenuItems", "()Ljava/util/List;", "getMarkerComms", "()Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MarkerComms;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getTotalItemCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalItemPriceInPaise", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAccessibilityInfo", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "getMenuItemsWithSectionTitle", "()Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MenuItemsWithSectionTitle;", "getCollapseThreshold", "getCtaData", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getWidgetId", "()Ljava/lang/String;", "areAllItemsVisible", "", "getAreAllItemsVisible", "()Z", "setAreAllItemsVisible", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MarkerComms;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/Integer;Ljava/lang/Long;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MenuItemsWithSectionTitle;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/ItemCollectionModel;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ItemCollectionModel {
    private final AccessibilityData accessibilityInfo;
    private final AnalyticsData analyticsData;
    private boolean areAllItemsVisible;
    private final Integer collapseThreshold;
    private final CTA ctaData;

    @NotNull
    private final MarkerComms markerComms;

    @NotNull
    private final List<MenuItem> menuItems;
    private final MenuItemsWithSectionTitle menuItemsWithSectionTitle;

    @NotNull
    private final Restaurant restaurant;
    private final Integer totalItemCount;
    private final Long totalItemPriceInPaise;
    private final String widgetId;

    public /* synthetic */ ItemCollectionModel(Restaurant restaurant, List list, MarkerComms markerComms, AnalyticsData analyticsData, Integer num, Long l2, AccessibilityData accessibilityData, MenuItemsWithSectionTitle menuItemsWithSectionTitle, Integer num2, CTA cta, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(restaurant, list, markerComms, (i2 & 8) != 0 ? null : analyticsData, (i2 & 16) != 0 ? 0 : num, (i2 & 32) != 0 ? 0L : l2, (i2 & 64) != 0 ? null : accessibilityData, (i2 & 128) != 0 ? null : menuItemsWithSectionTitle, (i2 & 256) != 0 ? null : num2, (i2 & 512) != 0 ? null : cta, (i2 & 1024) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemCollectionModel copy$default(ItemCollectionModel itemCollectionModel, Restaurant restaurant, List list, MarkerComms markerComms, AnalyticsData analyticsData, Integer num, Long l2, AccessibilityData accessibilityData, MenuItemsWithSectionTitle menuItemsWithSectionTitle, Integer num2, CTA cta, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            restaurant = itemCollectionModel.restaurant;
        }
        if ((i2 & 2) != 0) {
            list = itemCollectionModel.menuItems;
        }
        if ((i2 & 4) != 0) {
            markerComms = itemCollectionModel.markerComms;
        }
        if ((i2 & 8) != 0) {
            analyticsData = itemCollectionModel.analyticsData;
        }
        if ((i2 & 16) != 0) {
            num = itemCollectionModel.totalItemCount;
        }
        if ((i2 & 32) != 0) {
            l2 = itemCollectionModel.totalItemPriceInPaise;
        }
        if ((i2 & 64) != 0) {
            accessibilityData = itemCollectionModel.accessibilityInfo;
        }
        if ((i2 & 128) != 0) {
            menuItemsWithSectionTitle = itemCollectionModel.menuItemsWithSectionTitle;
        }
        if ((i2 & 256) != 0) {
            num2 = itemCollectionModel.collapseThreshold;
        }
        if ((i2 & 512) != 0) {
            cta = itemCollectionModel.ctaData;
        }
        if ((i2 & 1024) != 0) {
            str = itemCollectionModel.widgetId;
        }
        CTA cta2 = cta;
        String str2 = str;
        MenuItemsWithSectionTitle menuItemsWithSectionTitle2 = menuItemsWithSectionTitle;
        Integer num3 = num2;
        Long l3 = l2;
        AccessibilityData accessibilityData2 = accessibilityData;
        Integer num4 = num;
        MarkerComms markerComms2 = markerComms;
        return itemCollectionModel.copy(restaurant, list, markerComms2, analyticsData, num4, l3, accessibilityData2, menuItemsWithSectionTitle2, num3, cta2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CTA getCtaData() {
        return this.ctaData;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final List<MenuItem> component2() {
        return this.menuItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MarkerComms getMarkerComms() {
        return this.markerComms;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTotalItemCount() {
        return this.totalItemCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getTotalItemPriceInPaise() {
        return this.totalItemPriceInPaise;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AccessibilityData getAccessibilityInfo() {
        return this.accessibilityInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MenuItemsWithSectionTitle getMenuItemsWithSectionTitle() {
        return this.menuItemsWithSectionTitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getCollapseThreshold() {
        return this.collapseThreshold;
    }

    @NotNull
    public final ItemCollectionModel copy(@NotNull Restaurant restaurant, @NotNull List<? extends MenuItem> menuItems, @NotNull MarkerComms markerComms, AnalyticsData analyticsData, Integer totalItemCount, Long totalItemPriceInPaise, AccessibilityData accessibilityInfo, MenuItemsWithSectionTitle menuItemsWithSectionTitle, Integer collapseThreshold, CTA ctaData, String widgetId) {
        restaurant.getClass();
        menuItems.getClass();
        markerComms.getClass();
        return new ItemCollectionModel(restaurant, menuItems, markerComms, analyticsData, totalItemCount, totalItemPriceInPaise, accessibilityInfo, menuItemsWithSectionTitle, collapseThreshold, ctaData, widgetId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemCollectionModel)) {
            return false;
        }
        ItemCollectionModel itemCollectionModel = (ItemCollectionModel) other;
        return Intrinsics.e(this.restaurant, itemCollectionModel.restaurant) && Intrinsics.e(this.menuItems, itemCollectionModel.menuItems) && Intrinsics.e(this.markerComms, itemCollectionModel.markerComms) && Intrinsics.e(this.analyticsData, itemCollectionModel.analyticsData) && Intrinsics.e(this.totalItemCount, itemCollectionModel.totalItemCount) && Intrinsics.e(this.totalItemPriceInPaise, itemCollectionModel.totalItemPriceInPaise) && Intrinsics.e(this.accessibilityInfo, itemCollectionModel.accessibilityInfo) && Intrinsics.e(this.menuItemsWithSectionTitle, itemCollectionModel.menuItemsWithSectionTitle) && Intrinsics.e(this.collapseThreshold, itemCollectionModel.collapseThreshold) && Intrinsics.e(this.ctaData, itemCollectionModel.ctaData) && Intrinsics.e(this.widgetId, itemCollectionModel.widgetId);
    }

    public final AccessibilityData getAccessibilityInfo() {
        return this.accessibilityInfo;
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final boolean getAreAllItemsVisible() {
        return this.areAllItemsVisible;
    }

    public final Integer getCollapseThreshold() {
        return this.collapseThreshold;
    }

    public final CTA getCtaData() {
        return this.ctaData;
    }

    @NotNull
    public final MarkerComms getMarkerComms() {
        return this.markerComms;
    }

    @NotNull
    public final List<MenuItem> getMenuItems() {
        return this.menuItems;
    }

    public final MenuItemsWithSectionTitle getMenuItemsWithSectionTitle() {
        return this.menuItemsWithSectionTitle;
    }

    @NotNull
    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    public final Integer getTotalItemCount() {
        return this.totalItemCount;
    }

    public final Long getTotalItemPriceInPaise() {
        return this.totalItemPriceInPaise;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iHashCode = (this.markerComms.hashCode() + l.d(this.restaurant.hashCode() * 31, 31, this.menuItems)) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        Integer num = this.totalItemCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.totalItemPriceInPaise;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibilityInfo;
        int iHashCode5 = (iHashCode4 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31;
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = this.menuItemsWithSectionTitle;
        int iHashCode6 = (iHashCode5 + (menuItemsWithSectionTitle == null ? 0 : menuItemsWithSectionTitle.hashCode())) * 31;
        Integer num2 = this.collapseThreshold;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        CTA cta = this.ctaData;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.widgetId;
        return iHashCode8 + (str != null ? str.hashCode() : 0);
    }

    public final void setAreAllItemsVisible(boolean z) {
        this.areAllItemsVisible = z;
    }

    @NotNull
    public String toString() {
        Restaurant restaurant = this.restaurant;
        List<MenuItem> list = this.menuItems;
        MarkerComms markerComms = this.markerComms;
        AnalyticsData analyticsData = this.analyticsData;
        Integer num = this.totalItemCount;
        Long l2 = this.totalItemPriceInPaise;
        AccessibilityData accessibilityData = this.accessibilityInfo;
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = this.menuItemsWithSectionTitle;
        Integer num2 = this.collapseThreshold;
        CTA cta = this.ctaData;
        String str = this.widgetId;
        StringBuilder sb = new StringBuilder("ItemCollectionModel(restaurant=");
        sb.append(restaurant);
        sb.append(", menuItems=");
        sb.append(list);
        sb.append(", markerComms=");
        sb.append(markerComms);
        sb.append(", analyticsData=");
        sb.append(analyticsData);
        sb.append(", totalItemCount=");
        sb.append(num);
        sb.append(", totalItemPriceInPaise=");
        sb.append(l2);
        sb.append(", accessibilityInfo=");
        sb.append(accessibilityData);
        sb.append(", menuItemsWithSectionTitle=");
        sb.append(menuItemsWithSectionTitle);
        sb.append(", collapseThreshold=");
        sb.append(num2);
        sb.append(", ctaData=");
        sb.append(cta);
        sb.append(", widgetId=");
        return l.v(sb, str, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ItemCollectionModel(@NotNull Restaurant restaurant, @NotNull List<? extends MenuItem> list, @NotNull MarkerComms markerComms, AnalyticsData analyticsData, Integer num, Long l2, AccessibilityData accessibilityData, MenuItemsWithSectionTitle menuItemsWithSectionTitle, Integer num2, CTA cta, String str) {
        restaurant.getClass();
        list.getClass();
        markerComms.getClass();
        this.restaurant = restaurant;
        this.menuItems = list;
        this.markerComms = markerComms;
        this.analyticsData = analyticsData;
        this.totalItemCount = num;
        this.totalItemPriceInPaise = l2;
        this.accessibilityInfo = accessibilityData;
        this.menuItemsWithSectionTitle = menuItemsWithSectionTitle;
        this.collapseThreshold = num2;
        this.ctaData = cta;
        this.widgetId = str;
    }
}
