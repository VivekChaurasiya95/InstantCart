package in.swiggy.android.tejas.commons.feature.dineout.grid.model;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem;", "itemStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "widgetId", "", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "getItemStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getWidgetId", "()Ljava/lang/String;", "isLuxe", "", "()Z", "getItemsCount", "", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantSection extends GridWidgetItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final float DEFAULT_ITEM_HEIGHT_DP = 174.0f;
    private static final float DEFAULT_ITEM_WIDTH_DP = 160.0f;
    private static final float PRIMARY_BUTTON_ITEM_HEIGHT_DP = 228.0f;

    @NotNull
    private final ItemStyle itemStyle;

    @NotNull
    private final List<DineoutRestaurantSectionItem> items;

    @NotNull
    private final String widgetId;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSection$Companion;", "", "<init>", "()V", "DEFAULT_ITEM_WIDTH_DP", "", "DEFAULT_ITEM_HEIGHT_DP", "PRIMARY_BUTTON_ITEM_HEIGHT_DP", "defaultItemStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "hasPrimaryButton", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ItemStyle defaultItemStyle$default(Companion companion, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = false;
            }
            return companion.defaultItemStyle(z);
        }

        @NotNull
        public final ItemStyle defaultItemStyle(boolean hasPrimaryButton) {
            DimensionType dimensionType = DimensionType.TYPE_ABSOLUTE;
            DimensionReference dimensionReference = DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID;
            return new ItemStyle(new Dimension(dimensionType, DineoutRestaurantSection.DEFAULT_ITEM_WIDTH_DP, dimensionReference), new Dimension(dimensionType, hasPrimaryButton ? DineoutRestaurantSection.PRIMARY_BUTTON_ITEM_HEIGHT_DP : DineoutRestaurantSection.DEFAULT_ITEM_HEIGHT_DP, dimensionReference), null, null, null, null, 60, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ DineoutRestaurantSection(List list, ItemStyle itemStyle, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? Companion.defaultItemStyle$default(INSTANCE, false, 1, null) : itemStyle, (i2 & 4) != 0 ? "" : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DineoutRestaurantSection copy$default(DineoutRestaurantSection dineoutRestaurantSection, List list, ItemStyle itemStyle, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = dineoutRestaurantSection.items;
        }
        if ((i2 & 2) != 0) {
            itemStyle = dineoutRestaurantSection.itemStyle;
        }
        if ((i2 & 4) != 0) {
            str = dineoutRestaurantSection.widgetId;
        }
        return dineoutRestaurantSection.copy(list, itemStyle, str);
    }

    @NotNull
    public final List<DineoutRestaurantSectionItem> component1() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final DineoutRestaurantSection copy(@NotNull List<? extends DineoutRestaurantSectionItem> items, @NotNull ItemStyle itemStyle, @NotNull String widgetId) {
        items.getClass();
        itemStyle.getClass();
        widgetId.getClass();
        return new DineoutRestaurantSection(items, itemStyle, widgetId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantSection)) {
            return false;
        }
        DineoutRestaurantSection dineoutRestaurantSection = (DineoutRestaurantSection) other;
        return Intrinsics.e(this.items, dineoutRestaurantSection.items) && Intrinsics.e(this.itemStyle, dineoutRestaurantSection.itemStyle) && Intrinsics.e(this.widgetId, dineoutRestaurantSection.widgetId);
    }

    @NotNull
    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    public final List<DineoutRestaurantSectionItem> getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.items.size();
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        return this.widgetId.hashCode() + ((this.itemStyle.hashCode() + (this.items.hashCode() * 31)) * 31);
    }

    public final boolean isLuxe() {
        List<DineoutRestaurantSectionItem> list = this.items;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (DineoutRestaurantSectionItem dineoutRestaurantSectionItem : list) {
            if ((dineoutRestaurantSectionItem instanceof DineoutRestaurantSectionItem.Restaurant) && !StringsKt.T(((DineoutRestaurantSectionItem.Restaurant) dineoutRestaurantSectionItem).getLuxeEntity().getData().getId())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        List<DineoutRestaurantSectionItem> list = this.items;
        ItemStyle itemStyle = this.itemStyle;
        String str = this.widgetId;
        StringBuilder sb = new StringBuilder("DineoutRestaurantSection(items=");
        sb.append(list);
        sb.append(", itemStyle=");
        sb.append(itemStyle);
        sb.append(", widgetId=");
        return l.v(sb, str, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DineoutRestaurantSection(@NotNull List<? extends DineoutRestaurantSectionItem> list, @NotNull ItemStyle itemStyle, @NotNull String str) {
        list.getClass();
        itemStyle.getClass();
        str.getClass();
        this.items = list;
        this.itemStyle = itemStyle;
        this.widgetId = str;
    }
}
