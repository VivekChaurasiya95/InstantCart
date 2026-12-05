package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JM\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "Ljava/io/Serializable;", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "border", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "widgetBorder", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;", "gridGyroConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridGyroConfig;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/GridGyroConfig;)V", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "getBorder", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getWidgetBorder", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorderStyle;", "getGridGyroConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridGyroConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ItemStyle implements Serializable {
    private final WidgetBorder border;
    private final CornerRadius cornerRadius;
    private final GridGyroConfig gridGyroConfig;

    @NotNull
    private final Dimension height;
    private final WidgetBorderStyle widgetBorder;

    @NotNull
    private final Dimension width;

    public /* synthetic */ ItemStyle(Dimension dimension, Dimension dimension2, WidgetBorder widgetBorder, CornerRadius cornerRadius, WidgetBorderStyle widgetBorderStyle, GridGyroConfig gridGyroConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(dimension, dimension2, (i2 & 4) != 0 ? null : widgetBorder, (i2 & 8) != 0 ? null : cornerRadius, (i2 & 16) != 0 ? null : widgetBorderStyle, (i2 & 32) != 0 ? null : gridGyroConfig);
    }

    public static /* synthetic */ ItemStyle copy$default(ItemStyle itemStyle, Dimension dimension, Dimension dimension2, WidgetBorder widgetBorder, CornerRadius cornerRadius, WidgetBorderStyle widgetBorderStyle, GridGyroConfig gridGyroConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dimension = itemStyle.width;
        }
        if ((i2 & 2) != 0) {
            dimension2 = itemStyle.height;
        }
        if ((i2 & 4) != 0) {
            widgetBorder = itemStyle.border;
        }
        if ((i2 & 8) != 0) {
            cornerRadius = itemStyle.cornerRadius;
        }
        if ((i2 & 16) != 0) {
            widgetBorderStyle = itemStyle.widgetBorder;
        }
        if ((i2 & 32) != 0) {
            gridGyroConfig = itemStyle.gridGyroConfig;
        }
        WidgetBorderStyle widgetBorderStyle2 = widgetBorderStyle;
        GridGyroConfig gridGyroConfig2 = gridGyroConfig;
        return itemStyle.copy(dimension, dimension2, widgetBorder, cornerRadius, widgetBorderStyle2, gridGyroConfig2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WidgetBorder getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WidgetBorderStyle getWidgetBorder() {
        return this.widgetBorder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GridGyroConfig getGridGyroConfig() {
        return this.gridGyroConfig;
    }

    @NotNull
    public final ItemStyle copy(@NotNull Dimension width, @NotNull Dimension height, WidgetBorder border, CornerRadius cornerRadius, WidgetBorderStyle widgetBorder, GridGyroConfig gridGyroConfig) {
        width.getClass();
        height.getClass();
        return new ItemStyle(width, height, border, cornerRadius, widgetBorder, gridGyroConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemStyle)) {
            return false;
        }
        ItemStyle itemStyle = (ItemStyle) other;
        return Intrinsics.e(this.width, itemStyle.width) && Intrinsics.e(this.height, itemStyle.height) && Intrinsics.e(this.border, itemStyle.border) && Intrinsics.e(this.cornerRadius, itemStyle.cornerRadius) && Intrinsics.e(this.widgetBorder, itemStyle.widgetBorder) && Intrinsics.e(this.gridGyroConfig, itemStyle.gridGyroConfig);
    }

    public final WidgetBorder getBorder() {
        return this.border;
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    public final GridGyroConfig getGridGyroConfig() {
        return this.gridGyroConfig;
    }

    @NotNull
    public final Dimension getHeight() {
        return this.height;
    }

    public final WidgetBorderStyle getWidgetBorder() {
        return this.widgetBorder;
    }

    @NotNull
    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = (this.height.hashCode() + (this.width.hashCode() * 31)) * 31;
        WidgetBorder widgetBorder = this.border;
        int iHashCode2 = (iHashCode + (widgetBorder == null ? 0 : widgetBorder.hashCode())) * 31;
        CornerRadius cornerRadius = this.cornerRadius;
        int iHashCode3 = (iHashCode2 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        WidgetBorderStyle widgetBorderStyle = this.widgetBorder;
        int iHashCode4 = (iHashCode3 + (widgetBorderStyle == null ? 0 : widgetBorderStyle.hashCode())) * 31;
        GridGyroConfig gridGyroConfig = this.gridGyroConfig;
        return iHashCode4 + (gridGyroConfig != null ? gridGyroConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItemStyle(width=" + this.width + ", height=" + this.height + ", border=" + this.border + ", cornerRadius=" + this.cornerRadius + ", widgetBorder=" + this.widgetBorder + ", gridGyroConfig=" + this.gridGyroConfig + ")";
    }

    public ItemStyle(@NotNull Dimension dimension, @NotNull Dimension dimension2, WidgetBorder widgetBorder, CornerRadius cornerRadius, WidgetBorderStyle widgetBorderStyle, GridGyroConfig gridGyroConfig) {
        dimension.getClass();
        dimension2.getClass();
        this.width = dimension;
        this.height = dimension2;
        this.border = widgetBorder;
        this.cornerRadius = cornerRadius;
        this.widgetBorder = widgetBorderStyle;
        this.gridGyroConfig = gridGyroConfig;
    }
}
