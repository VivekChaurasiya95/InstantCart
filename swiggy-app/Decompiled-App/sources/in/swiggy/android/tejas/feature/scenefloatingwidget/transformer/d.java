package in.swiggy.android.tejas.feature.scenefloatingwidget.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.FloatingActionWidget;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.FABWidgetAlignment;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.FABWidgetModeV2;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c accessibilityTransformer;

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerStyleV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c floatingFABWidgetAlignmentTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c floatingFABWidgetModeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c floatingItemV2Transformer;

    public d(ContainerStyleV2Transformer containerStyleV2Transformer, b bVar, a aVar, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, AnalyticsTransformer analyticsTransformer) {
        cVar2.getClass();
        this.containerStyleV2Transformer = containerStyleV2Transformer;
        this.floatingFABWidgetModeTransformer = bVar;
        this.floatingFABWidgetAlignmentTransformer = aVar;
        this.floatingItemV2Transformer = cVar;
        this.accessibilityTransformer = cVar2;
        this.analyticsTransformer = analyticsTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FloatingActionWidget floatingActionWidget = (FloatingActionWidget) obj;
        floatingActionWidget.getClass();
        if (floatingActionWidget.equals(new FloatingActionWidget(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = floatingActionWidget.getItems().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.scenefloatingwidget.model.d dVar = (in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) this.floatingItemV2Transformer.transform((FloatingActionWidget.Item) it.next());
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        String cta_label = floatingActionWidget.getCta_label();
        FloatingActionWidget.Icon cta_icon = floatingActionWidget.getCta_icon();
        String id = cta_icon != null ? cta_icon.getId() : null;
        if (id == null) {
            id = "";
        }
        FloatingActionWidget.Icon cta_icon2 = floatingActionWidget.getCta_icon();
        String color = cta_icon2 != null ? cta_icon2.getColor() : null;
        if (color == null) {
            color = "";
        }
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVar = new in.swiggy.android.tejas.feature.scenefloatingwidget.model.c(id, color, null);
        String str = "";
        FloatingActionWidget.Icon close_icon = floatingActionWidget.getClose_icon();
        String id2 = close_icon != null ? close_icon.getId() : null;
        if (id2 == null) {
            id2 = str;
        }
        FloatingActionWidget.Icon close_icon2 = floatingActionWidget.getClose_icon();
        String color2 = close_icon2 != null ? close_icon2.getColor() : null;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVar2 = new in.swiggy.android.tejas.feature.scenefloatingwidget.model.c(id2, color2 != null ? color2 : "", null);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.containerStyleV2Transformer;
        ContainerStyle list_style = floatingActionWidget.getList_style();
        if (list_style == null) {
            list_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV2 = (ContainerStyleV2) cVar3.transform(list_style);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.containerStyleV2Transformer;
        ContainerStyle list_item_style = floatingActionWidget.getList_item_style();
        if (list_item_style == null) {
            list_item_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV3 = (ContainerStyleV2) cVar4.transform(list_item_style);
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.containerStyleV2Transformer;
        ContainerStyle item_cta_style = floatingActionWidget.getItem_cta_style();
        if (item_cta_style == null) {
            item_cta_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV4 = (ContainerStyleV2) cVar5.transform(item_cta_style);
        String placement = floatingActionWidget.getPlacement();
        FABWidgetModeV2 fABWidgetModeV2 = (FABWidgetModeV2) this.floatingFABWidgetModeTransformer.transform(floatingActionWidget.getMode());
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.accessibilityTransformer;
        ImageInfoLayoutCard.Accessibility accessibility = floatingActionWidget.getAccessibility();
        if (accessibility == null) {
            accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
        }
        AccessibilityData accessibilityData = (AccessibilityData) cVar6.transform(accessibility);
        FloatingProgressButton.StrokeConfig stroke_config = floatingActionWidget.getStroke_config();
        FloatingProgressButton.StrokeConfig strokeConfig = stroke_config == null ? new FloatingProgressButton.StrokeConfig(null, null, 0, null, 15, null) : stroke_config;
        AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
        Analytics analytics = floatingActionWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.scenefloatingwidget.model.b(new in.swiggy.android.tejas.feature.scenefloatingwidget.model.a(arrayList, cta_label, cVar, cVar2, containerStyleV2, containerStyleV3, containerStyleV4, placement, fABWidgetModeV2, analyticsTransformer.transform(analytics), accessibilityData, strokeConfig, (FABWidgetAlignment) this.floatingFABWidgetAlignmentTransformer.transform(floatingActionWidget.getAlignment())));
    }
}
