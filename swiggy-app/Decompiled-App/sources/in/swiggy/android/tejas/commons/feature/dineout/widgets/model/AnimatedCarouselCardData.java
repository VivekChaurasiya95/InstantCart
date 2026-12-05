package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003JW\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedCarouselCardData;", "", "header", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "layout", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "info", "", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem;", "animationConfig", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "widgetTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Ljava/util/List;Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "getLayout", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "getStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getInfo", "()Ljava/util/List;", "getAnimationConfig", "()Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "getWidgetTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AnimatedCarouselCardData {
    private final ContainerAnimation animationConfig;
    private final GridHeaderData header;

    @NotNull
    private final List<CarouselInfoItem> info;
    private final GridLayout layout;
    private final ContainerStyleV2 style;
    private final WidgetTheme widgetTheme;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedCarouselCardData(GridHeaderData gridHeaderData, GridLayout gridLayout, ContainerStyleV2 containerStyleV2, @NotNull List<? extends CarouselInfoItem> list, ContainerAnimation containerAnimation, WidgetTheme widgetTheme) {
        list.getClass();
        this.header = gridHeaderData;
        this.layout = gridLayout;
        this.style = containerStyleV2;
        this.info = list;
        this.animationConfig = containerAnimation;
        this.widgetTheme = widgetTheme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnimatedCarouselCardData copy$default(AnimatedCarouselCardData animatedCarouselCardData, GridHeaderData gridHeaderData, GridLayout gridLayout, ContainerStyleV2 containerStyleV2, List list, ContainerAnimation containerAnimation, WidgetTheme widgetTheme, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gridHeaderData = animatedCarouselCardData.header;
        }
        if ((i2 & 2) != 0) {
            gridLayout = animatedCarouselCardData.layout;
        }
        if ((i2 & 4) != 0) {
            containerStyleV2 = animatedCarouselCardData.style;
        }
        if ((i2 & 8) != 0) {
            list = animatedCarouselCardData.info;
        }
        if ((i2 & 16) != 0) {
            containerAnimation = animatedCarouselCardData.animationConfig;
        }
        if ((i2 & 32) != 0) {
            widgetTheme = animatedCarouselCardData.widgetTheme;
        }
        ContainerAnimation containerAnimation2 = containerAnimation;
        WidgetTheme widgetTheme2 = widgetTheme;
        return animatedCarouselCardData.copy(gridHeaderData, gridLayout, containerStyleV2, list, containerAnimation2, widgetTheme2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GridHeaderData getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GridLayout getLayout() {
        return this.layout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContainerStyleV2 getStyle() {
        return this.style;
    }

    @NotNull
    public final List<CarouselInfoItem> component4() {
        return this.info;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    @NotNull
    public final AnimatedCarouselCardData copy(GridHeaderData header, GridLayout layout, ContainerStyleV2 style, @NotNull List<? extends CarouselInfoItem> info, ContainerAnimation animationConfig, WidgetTheme widgetTheme) {
        info.getClass();
        return new AnimatedCarouselCardData(header, layout, style, info, animationConfig, widgetTheme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimatedCarouselCardData)) {
            return false;
        }
        AnimatedCarouselCardData animatedCarouselCardData = (AnimatedCarouselCardData) other;
        return Intrinsics.e(this.header, animatedCarouselCardData.header) && Intrinsics.e(this.layout, animatedCarouselCardData.layout) && Intrinsics.e(this.style, animatedCarouselCardData.style) && Intrinsics.e(this.info, animatedCarouselCardData.info) && Intrinsics.e(this.animationConfig, animatedCarouselCardData.animationConfig) && Intrinsics.e(this.widgetTheme, animatedCarouselCardData.widgetTheme);
    }

    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    public final GridHeaderData getHeader() {
        return this.header;
    }

    @NotNull
    public final List<CarouselInfoItem> getInfo() {
        return this.info;
    }

    public final GridLayout getLayout() {
        return this.layout;
    }

    public final ContainerStyleV2 getStyle() {
        return this.style;
    }

    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    public int hashCode() {
        GridHeaderData gridHeaderData = this.header;
        int iHashCode = (gridHeaderData == null ? 0 : gridHeaderData.hashCode()) * 31;
        GridLayout gridLayout = this.layout;
        int iHashCode2 = (iHashCode + (gridLayout == null ? 0 : gridLayout.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.style;
        int iD = l.d((iHashCode2 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31, 31, this.info);
        ContainerAnimation containerAnimation = this.animationConfig;
        int iHashCode3 = (iD + (containerAnimation == null ? 0 : containerAnimation.hashCode())) * 31;
        WidgetTheme widgetTheme = this.widgetTheme;
        return iHashCode3 + (widgetTheme != null ? widgetTheme.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AnimatedCarouselCardData(header=" + this.header + ", layout=" + this.layout + ", style=" + this.style + ", info=" + this.info + ", animationConfig=" + this.animationConfig + ", widgetTheme=" + this.widgetTheme + ")";
    }
}
