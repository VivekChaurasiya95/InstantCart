package in.swiggy.android.tejas.commons.events.grid.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.widgets.model.NudgeChevron;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0014HÆ\u0003J}\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0003HÖ\u0001J\t\u00109\u001a\u00020:HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006;"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "", ComposeSessionReplayConstants.CSS.WIDTH, "", ComposeSessionReplayConstants.CSS.HEIGHT, "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "margin", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;", "dimension", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "chevron", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevron;", "borderStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/BorderStyleV2;", "gradientStyle", "Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "<init>", "(IILin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevron;Lin/swiggy/android/tejas/commons/events/grid/model/BorderStyleV2;Lin/swiggy/android/tejas/commons/gradient/GradientStyle;)V", "getWidth", "()I", "getHeight", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getMargin", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getBackground", "()Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;", "getDimension", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "getChevron", "()Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevron;", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/BorderStyleV2;", "getGradientStyle", "()Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerStyleV2 {
    private final BackgroundDetailsV2 background;
    private final BorderStyleV2 borderStyle;
    private final NudgeChevron chevron;
    private final CornerRadius cornerRadius;
    private final FavouriteItemStyle dimension;
    private final GradientStyle gradientStyle;
    private final int height;
    private final WidgetMargin margin;
    private final Padding padding;
    private final int width;

    public ContainerStyleV2(int i2, int i3, Padding padding, WidgetMargin widgetMargin, CornerRadius cornerRadius, BackgroundDetailsV2 backgroundDetailsV2, FavouriteItemStyle favouriteItemStyle, NudgeChevron nudgeChevron, BorderStyleV2 borderStyleV2, GradientStyle gradientStyle) {
        this.width = i2;
        this.height = i3;
        this.padding = padding;
        this.margin = widgetMargin;
        this.cornerRadius = cornerRadius;
        this.background = backgroundDetailsV2;
        this.dimension = favouriteItemStyle;
        this.chevron = nudgeChevron;
        this.borderStyle = borderStyleV2;
        this.gradientStyle = gradientStyle;
    }

    public static /* synthetic */ ContainerStyleV2 copy$default(ContainerStyleV2 containerStyleV2, int i2, int i3, Padding padding, WidgetMargin widgetMargin, CornerRadius cornerRadius, BackgroundDetailsV2 backgroundDetailsV2, FavouriteItemStyle favouriteItemStyle, NudgeChevron nudgeChevron, BorderStyleV2 borderStyleV2, GradientStyle gradientStyle, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = containerStyleV2.width;
        }
        if ((i4 & 2) != 0) {
            i3 = containerStyleV2.height;
        }
        if ((i4 & 4) != 0) {
            padding = containerStyleV2.padding;
        }
        if ((i4 & 8) != 0) {
            widgetMargin = containerStyleV2.margin;
        }
        if ((i4 & 16) != 0) {
            cornerRadius = containerStyleV2.cornerRadius;
        }
        if ((i4 & 32) != 0) {
            backgroundDetailsV2 = containerStyleV2.background;
        }
        if ((i4 & 64) != 0) {
            favouriteItemStyle = containerStyleV2.dimension;
        }
        if ((i4 & 128) != 0) {
            nudgeChevron = containerStyleV2.chevron;
        }
        if ((i4 & 256) != 0) {
            borderStyleV2 = containerStyleV2.borderStyle;
        }
        if ((i4 & 512) != 0) {
            gradientStyle = containerStyleV2.gradientStyle;
        }
        BorderStyleV2 borderStyleV3 = borderStyleV2;
        GradientStyle gradientStyle2 = gradientStyle;
        FavouriteItemStyle favouriteItemStyle2 = favouriteItemStyle;
        NudgeChevron nudgeChevron2 = nudgeChevron;
        CornerRadius cornerRadius2 = cornerRadius;
        BackgroundDetailsV2 backgroundDetailsV3 = backgroundDetailsV2;
        return containerStyleV2.copy(i2, i3, padding, widgetMargin, cornerRadius2, backgroundDetailsV3, favouriteItemStyle2, nudgeChevron2, borderStyleV3, gradientStyle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WidgetMargin getMargin() {
        return this.margin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BackgroundDetailsV2 getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FavouriteItemStyle getDimension() {
        return this.dimension;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final NudgeChevron getChevron() {
        return this.chevron;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BorderStyleV2 getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final ContainerStyleV2 copy(int width, int height, Padding padding, WidgetMargin margin, CornerRadius cornerRadius, BackgroundDetailsV2 background, FavouriteItemStyle dimension, NudgeChevron chevron, BorderStyleV2 borderStyle, GradientStyle gradientStyle) {
        return new ContainerStyleV2(width, height, padding, margin, cornerRadius, background, dimension, chevron, borderStyle, gradientStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerStyleV2)) {
            return false;
        }
        ContainerStyleV2 containerStyleV2 = (ContainerStyleV2) other;
        return this.width == containerStyleV2.width && this.height == containerStyleV2.height && Intrinsics.e(this.padding, containerStyleV2.padding) && Intrinsics.e(this.margin, containerStyleV2.margin) && Intrinsics.e(this.cornerRadius, containerStyleV2.cornerRadius) && Intrinsics.e(this.background, containerStyleV2.background) && Intrinsics.e(this.dimension, containerStyleV2.dimension) && Intrinsics.e(this.chevron, containerStyleV2.chevron) && Intrinsics.e(this.borderStyle, containerStyleV2.borderStyle) && Intrinsics.e(this.gradientStyle, containerStyleV2.gradientStyle);
    }

    public final BackgroundDetailsV2 getBackground() {
        return this.background;
    }

    public final BorderStyleV2 getBorderStyle() {
        return this.borderStyle;
    }

    public final NudgeChevron getChevron() {
        return this.chevron;
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    public final FavouriteItemStyle getDimension() {
        return this.dimension;
    }

    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    public final int getHeight() {
        return this.height;
    }

    public final WidgetMargin getMargin() {
        return this.margin;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iB = l.b(this.height, Integer.hashCode(this.width) * 31, 31);
        Padding padding = this.padding;
        int iHashCode = (iB + (padding == null ? 0 : padding.hashCode())) * 31;
        WidgetMargin widgetMargin = this.margin;
        int iHashCode2 = (iHashCode + (widgetMargin == null ? 0 : widgetMargin.hashCode())) * 31;
        CornerRadius cornerRadius = this.cornerRadius;
        int iHashCode3 = (iHashCode2 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        BackgroundDetailsV2 backgroundDetailsV2 = this.background;
        int iHashCode4 = (iHashCode3 + (backgroundDetailsV2 == null ? 0 : backgroundDetailsV2.hashCode())) * 31;
        FavouriteItemStyle favouriteItemStyle = this.dimension;
        int iHashCode5 = (iHashCode4 + (favouriteItemStyle == null ? 0 : favouriteItemStyle.hashCode())) * 31;
        NudgeChevron nudgeChevron = this.chevron;
        int iHashCode6 = (iHashCode5 + (nudgeChevron == null ? 0 : nudgeChevron.hashCode())) * 31;
        BorderStyleV2 borderStyleV2 = this.borderStyle;
        int iHashCode7 = (iHashCode6 + (borderStyleV2 == null ? 0 : borderStyleV2.hashCode())) * 31;
        GradientStyle gradientStyle = this.gradientStyle;
        return iHashCode7 + (gradientStyle != null ? gradientStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.width;
        int i3 = this.height;
        Padding padding = this.padding;
        WidgetMargin widgetMargin = this.margin;
        CornerRadius cornerRadius = this.cornerRadius;
        BackgroundDetailsV2 backgroundDetailsV2 = this.background;
        FavouriteItemStyle favouriteItemStyle = this.dimension;
        NudgeChevron nudgeChevron = this.chevron;
        BorderStyleV2 borderStyleV2 = this.borderStyle;
        GradientStyle gradientStyle = this.gradientStyle;
        StringBuilder sbU = w.u("ContainerStyleV2(width=", ", height=", i2, i3, ", padding=");
        sbU.append(padding);
        sbU.append(", margin=");
        sbU.append(widgetMargin);
        sbU.append(", cornerRadius=");
        sbU.append(cornerRadius);
        sbU.append(", background=");
        sbU.append(backgroundDetailsV2);
        sbU.append(", dimension=");
        sbU.append(favouriteItemStyle);
        sbU.append(", chevron=");
        sbU.append(nudgeChevron);
        sbU.append(", borderStyle=");
        sbU.append(borderStyleV2);
        sbU.append(", gradientStyle=");
        sbU.append(gradientStyle);
        sbU.append(")");
        return sbU.toString();
    }

    public /* synthetic */ ContainerStyleV2(int i2, int i3, Padding padding, WidgetMargin widgetMargin, CornerRadius cornerRadius, BackgroundDetailsV2 backgroundDetailsV2, FavouriteItemStyle favouriteItemStyle, NudgeChevron nudgeChevron, BorderStyleV2 borderStyleV2, GradientStyle gradientStyle, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, padding, widgetMargin, cornerRadius, backgroundDetailsV2, favouriteItemStyle, (i4 & 128) != 0 ? null : nudgeChevron, borderStyleV2, (i4 & 512) != 0 ? null : gradientStyle);
    }
}
