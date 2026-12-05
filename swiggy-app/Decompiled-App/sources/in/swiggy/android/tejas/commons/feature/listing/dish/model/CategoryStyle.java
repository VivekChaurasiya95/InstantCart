package in.swiggy.android.tejas.commons.feature.listing.dish.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/dish/model/CategoryStyle;", "", "layout", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "widgetType", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "supportsEvenItemsOnly", "", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;Z)V", "getLayout", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "getWidgetType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "getSupportsEvenItemsOnly", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CategoryStyle {

    @NotNull
    private final GridLayout layout;

    @NotNull
    private final FavouriteItemStyle style;
    private final boolean supportsEvenItemsOnly;

    @NotNull
    private final WidgetType widgetType;

    public CategoryStyle(@NotNull GridLayout gridLayout, @NotNull WidgetType widgetType, @NotNull FavouriteItemStyle favouriteItemStyle, boolean z) {
        gridLayout.getClass();
        widgetType.getClass();
        favouriteItemStyle.getClass();
        this.layout = gridLayout;
        this.widgetType = widgetType;
        this.style = favouriteItemStyle;
        this.supportsEvenItemsOnly = z;
    }

    public static /* synthetic */ CategoryStyle copy$default(CategoryStyle categoryStyle, GridLayout gridLayout, WidgetType widgetType, FavouriteItemStyle favouriteItemStyle, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gridLayout = categoryStyle.layout;
        }
        if ((i2 & 2) != 0) {
            widgetType = categoryStyle.widgetType;
        }
        if ((i2 & 4) != 0) {
            favouriteItemStyle = categoryStyle.style;
        }
        if ((i2 & 8) != 0) {
            z = categoryStyle.supportsEvenItemsOnly;
        }
        return categoryStyle.copy(gridLayout, widgetType, favouriteItemStyle, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GridLayout getLayout() {
        return this.layout;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSupportsEvenItemsOnly() {
        return this.supportsEvenItemsOnly;
    }

    @NotNull
    public final CategoryStyle copy(@NotNull GridLayout layout, @NotNull WidgetType widgetType, @NotNull FavouriteItemStyle style, boolean supportsEvenItemsOnly) {
        layout.getClass();
        widgetType.getClass();
        style.getClass();
        return new CategoryStyle(layout, widgetType, style, supportsEvenItemsOnly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryStyle)) {
            return false;
        }
        CategoryStyle categoryStyle = (CategoryStyle) other;
        return Intrinsics.e(this.layout, categoryStyle.layout) && this.widgetType == categoryStyle.widgetType && Intrinsics.e(this.style, categoryStyle.style) && this.supportsEvenItemsOnly == categoryStyle.supportsEvenItemsOnly;
    }

    @NotNull
    public final GridLayout getLayout() {
        return this.layout;
    }

    @NotNull
    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    public final boolean getSupportsEvenItemsOnly() {
        return this.supportsEvenItemsOnly;
    }

    @NotNull
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    public int hashCode() {
        return Boolean.hashCode(this.supportsEvenItemsOnly) + ((this.style.hashCode() + ((this.widgetType.hashCode() + (this.layout.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "CategoryStyle(layout=" + this.layout + ", widgetType=" + this.widgetType + ", style=" + this.style + ", supportsEvenItemsOnly=" + this.supportsEvenItemsOnly + ")";
    }

    public /* synthetic */ CategoryStyle(GridLayout gridLayout, WidgetType widgetType, FavouriteItemStyle favouriteItemStyle, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(gridLayout, widgetType, favouriteItemStyle, (i2 & 8) != 0 ? false : z);
    }
}
