package in.swiggy.android.tejas.commons.listing.grid.model;

import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/AssetStyle;", "", "position", "Lin/swiggy/android/tejas/commons/listing/grid/model/AssetPosition;", "margin", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "borderStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/AssetPosition;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;)V", "getPosition", "()Lin/swiggy/android/tejas/commons/listing/grid/model/AssetPosition;", "getMargin", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AssetStyle {
    private final CategoryItemBorderStyle borderStyle;
    private final WidgetMargin margin;

    @NotNull
    private final AssetPosition position;

    public /* synthetic */ AssetStyle(AssetPosition assetPosition, WidgetMargin widgetMargin, CategoryItemBorderStyle categoryItemBorderStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(assetPosition, (i2 & 2) != 0 ? null : widgetMargin, (i2 & 4) != 0 ? null : categoryItemBorderStyle);
    }

    public static /* synthetic */ AssetStyle copy$default(AssetStyle assetStyle, AssetPosition assetPosition, WidgetMargin widgetMargin, CategoryItemBorderStyle categoryItemBorderStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            assetPosition = assetStyle.position;
        }
        if ((i2 & 2) != 0) {
            widgetMargin = assetStyle.margin;
        }
        if ((i2 & 4) != 0) {
            categoryItemBorderStyle = assetStyle.borderStyle;
        }
        return assetStyle.copy(assetPosition, widgetMargin, categoryItemBorderStyle);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssetPosition getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WidgetMargin getMargin() {
        return this.margin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CategoryItemBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final AssetStyle copy(@NotNull AssetPosition position, WidgetMargin margin, CategoryItemBorderStyle borderStyle) {
        position.getClass();
        return new AssetStyle(position, margin, borderStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetStyle)) {
            return false;
        }
        AssetStyle assetStyle = (AssetStyle) other;
        return this.position == assetStyle.position && Intrinsics.e(this.margin, assetStyle.margin) && Intrinsics.e(this.borderStyle, assetStyle.borderStyle);
    }

    public final CategoryItemBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    public final WidgetMargin getMargin() {
        return this.margin;
    }

    @NotNull
    public final AssetPosition getPosition() {
        return this.position;
    }

    public int hashCode() {
        int iHashCode = this.position.hashCode() * 31;
        WidgetMargin widgetMargin = this.margin;
        int iHashCode2 = (iHashCode + (widgetMargin == null ? 0 : widgetMargin.hashCode())) * 31;
        CategoryItemBorderStyle categoryItemBorderStyle = this.borderStyle;
        return iHashCode2 + (categoryItemBorderStyle != null ? categoryItemBorderStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssetStyle(position=" + this.position + ", margin=" + this.margin + ", borderStyle=" + this.borderStyle + ")";
    }

    public AssetStyle(@NotNull AssetPosition assetPosition, WidgetMargin widgetMargin, CategoryItemBorderStyle categoryItemBorderStyle) {
        assetPosition.getClass();
        this.position = assetPosition;
        this.margin = widgetMargin;
        this.borderStyle = categoryItemBorderStyle;
    }
}
