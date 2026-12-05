package in.swiggy.android.tejas.commons.feature.home.model.eatapp;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/eatapp/DynamicBannerLogoStyle;", "", ComposeSessionReplayConstants.CSS.HEIGHT, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, "margin", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;)V", "getHeight", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getWidth", "getMargin", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DynamicBannerLogoStyle {
    private final Dimension height;
    private final WidgetMargin margin;
    private final Dimension width;

    public DynamicBannerLogoStyle(Dimension dimension, Dimension dimension2, WidgetMargin widgetMargin) {
        this.height = dimension;
        this.width = dimension2;
        this.margin = widgetMargin;
    }

    public static /* synthetic */ DynamicBannerLogoStyle copy$default(DynamicBannerLogoStyle dynamicBannerLogoStyle, Dimension dimension, Dimension dimension2, WidgetMargin widgetMargin, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dimension = dynamicBannerLogoStyle.height;
        }
        if ((i2 & 2) != 0) {
            dimension2 = dynamicBannerLogoStyle.width;
        }
        if ((i2 & 4) != 0) {
            widgetMargin = dynamicBannerLogoStyle.margin;
        }
        return dynamicBannerLogoStyle.copy(dimension, dimension2, widgetMargin);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WidgetMargin getMargin() {
        return this.margin;
    }

    @NotNull
    public final DynamicBannerLogoStyle copy(Dimension height, Dimension width, WidgetMargin margin) {
        return new DynamicBannerLogoStyle(height, width, margin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicBannerLogoStyle)) {
            return false;
        }
        DynamicBannerLogoStyle dynamicBannerLogoStyle = (DynamicBannerLogoStyle) other;
        return Intrinsics.e(this.height, dynamicBannerLogoStyle.height) && Intrinsics.e(this.width, dynamicBannerLogoStyle.width) && Intrinsics.e(this.margin, dynamicBannerLogoStyle.margin);
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final WidgetMargin getMargin() {
        return this.margin;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        Dimension dimension = this.height;
        int iHashCode = (dimension == null ? 0 : dimension.hashCode()) * 31;
        Dimension dimension2 = this.width;
        int iHashCode2 = (iHashCode + (dimension2 == null ? 0 : dimension2.hashCode())) * 31;
        WidgetMargin widgetMargin = this.margin;
        return iHashCode2 + (widgetMargin != null ? widgetMargin.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DynamicBannerLogoStyle(height=" + this.height + ", width=" + this.width + ", margin=" + this.margin + ")";
    }
}
