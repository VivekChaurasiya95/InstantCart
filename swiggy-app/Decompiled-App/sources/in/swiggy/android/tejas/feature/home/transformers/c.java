package in.swiggy.android.tejas.feature.home.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.FloatingCTAWidget;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.home.model.FloatingCtaAlignment;
import in.swiggy.android.tejas.feature.home.model.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c accessibilityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final ContainerStyleV2Transformer containerStyleV2Transformer;

    public c(ContainerStyleV2Transformer containerStyleV2Transformer, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.containerStyleV2Transformer = containerStyleV2Transformer;
        this.accessibilityTransformer = cVar;
        this.analyticsTransformer = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FloatingCTAWidget floatingCTAWidget = (FloatingCTAWidget) obj;
        floatingCTAWidget.getClass();
        if (floatingCTAWidget.equals(new FloatingCTAWidget(0 == true ? 1 : 0, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        String fab_label = floatingCTAWidget.getFab_label();
        FloatingCTAWidget.Icon fab_icon = floatingCTAWidget.getFab_icon();
        h hVar = fab_icon != null ? new h(fab_icon.getId(), fab_icon.getColor(), fab_icon.getLottie_url(), fab_icon.getImage_url()) : null;
        FloatingCtaAlignment floatingCtaAlignment = Intrinsics.e(floatingCTAWidget.getAlignment(), FloatingCTAWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_RIGHT.INSTANCE) ? FloatingCtaAlignment.FAB_WIDGET_ALIGNMENT_RIGHT : FloatingCtaAlignment.FAB_WIDGET_ALIGNMENT_INVALID;
        ContainerStyleV2Transformer containerStyleV2Transformer = this.containerStyleV2Transformer;
        ContainerStyle fab_style = floatingCTAWidget.getFab_style();
        if (fab_style == null) {
            fab_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV2Transform = containerStyleV2Transformer.transform(fab_style);
        in.swiggy.android.tejas.commons.transformers.c cVar = this.accessibilityTransformer;
        ImageInfoLayoutCard.Accessibility accessibility = floatingCTAWidget.getAccessibility();
        if (accessibility == null) {
            accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
        }
        AccessibilityData accessibilityData = (AccessibilityData) cVar.transform(accessibility);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Analytics analytics = floatingCTAWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.home.model.g(fab_label, hVar, containerStyleV2Transform, accessibilityData, (AnalyticsData) cVar2.transform(analytics), floatingCtaAlignment);
    }
}
