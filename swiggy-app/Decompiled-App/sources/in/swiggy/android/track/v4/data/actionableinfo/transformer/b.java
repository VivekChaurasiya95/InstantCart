package in.swiggy.android.track.v4.data.actionableinfo.transformer;

import com.swiggy.gandalf.widgets.v2.ActionableInfoPanel;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.CalloutWidget;
import com.swiggy.gandalf.widgets.v2.CalloutWidgetItem;
import com.swiggy.gandalf.widgets.v2.HeaderSection;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.gandalf.widgets.v2.SuperButton;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.track.v4.data.pharma.model.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66432a = 0;
    public final GridPaddingTransformer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f66433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f66434d;

    public b(GridPaddingTransformer gridPaddingTransformer, a aVar, c cVar) {
        cVar.getClass();
        this.b = gridPaddingTransformer;
        this.f66433c = aVar;
        this.f66434d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.ArrayList] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ?? arrayList;
        int i2 = this.f66432a;
        c cVar = this.f66434d;
        GridPaddingTransformer gridPaddingTransformer = this.b;
        c cVar2 = this.f66433c;
        Object cVar3 = null;
        switch (i2) {
            case 0:
                ActionableInfoPanel actionableInfoPanel = (ActionableInfoPanel) obj;
                actionableInfoPanel.getClass();
                if (!actionableInfoPanel.equals(new ActionableInfoPanel(null, null, null, null, null, 31, null))) {
                    List list = (List) ((a) cVar2).transform(actionableInfoPanel.getActions());
                    if (!list.isEmpty()) {
                        String id = actionableInfoPanel.getId();
                        Padding widget_padding = actionableInfoPanel.getWidget_padding();
                        if (widget_padding == null) {
                            widget_padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
                        }
                        in.swiggy.android.tejas.commons.listing.grid.model.Padding paddingTransform = gridPaddingTransformer.transform(widget_padding);
                        Analytics analytics = actionableInfoPanel.getAnalytics();
                        if (analytics == null) {
                            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                        }
                        cVar3 = new in.swiggy.android.track.v4.data.actionableinfo.model.c(new in.swiggy.android.track.v4.data.actionableinfo.model.b(id, list, paddingTransform, (AnalyticsData) cVar.transform(analytics)));
                    }
                }
                break;
            default:
                CalloutWidget calloutWidget = (CalloutWidget) obj;
                calloutWidget.getClass();
                if (!calloutWidget.equals(new CalloutWidget(null, null, null, null, null, null, 63, null))) {
                    String widget_id = calloutWidget.getWidget_id();
                    HeaderSection header_section = calloutWidget.getHeader_section();
                    if (header_section == null) {
                        header_section = new HeaderSection(null, null, null, null, 15, null);
                    }
                    d dVar = new d(header_section.getLeft_title(), header_section.getRight_title(), header_section.getLeft_image_ids());
                    List<CalloutWidgetItem> callout_widget_item = calloutWidget.getCallout_widget_item();
                    if (callout_widget_item != null) {
                        List<CalloutWidgetItem> list2 = callout_widget_item;
                        arrayList = new ArrayList(b0.q(list2, 10));
                        for (CalloutWidgetItem calloutWidgetItem : list2) {
                            StylizedText title = calloutWidgetItem.getTitle();
                            StylizedText sub_title = calloutWidgetItem.getSub_title();
                            in.swiggy.android.tejas.feature.superbutton.transformer.a aVar = (in.swiggy.android.tejas.feature.superbutton.transformer.a) cVar2;
                            SuperButton button = calloutWidgetItem.getButton();
                            if (button == null) {
                                button = new SuperButton(null, null, null, null, null, null, null, 127, null);
                            }
                            arrayList.add(new in.swiggy.android.track.v4.data.pharma.model.c(title, sub_title, aVar.transform(button), calloutWidgetItem.getShow_divider()));
                        }
                    } else {
                        arrayList = EmptyList.f87280a;
                    }
                    Padding widget_padding2 = calloutWidget.getWidget_padding();
                    if (widget_padding2 == null) {
                        widget_padding2 = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
                    }
                    in.swiggy.android.tejas.commons.listing.grid.model.Padding paddingTransform2 = gridPaddingTransformer.transform(widget_padding2);
                    AnalyticsTransformer analyticsTransformer = (AnalyticsTransformer) cVar;
                    Analytics analytics2 = calloutWidget.getAnalytics();
                    if (analytics2 == null) {
                        analytics2 = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                    }
                    cVar3 = new in.swiggy.android.track.v4.data.pharma.model.b(new in.swiggy.android.track.v4.data.pharma.model.a(widget_id, dVar, arrayList, paddingTransform2, analyticsTransformer.transform(analytics2)));
                }
                break;
        }
        return cVar3;
    }

    public b(in.swiggy.android.tejas.feature.superbutton.transformer.a aVar, GridPaddingTransformer gridPaddingTransformer, AnalyticsTransformer analyticsTransformer) {
        this.f66433c = aVar;
        this.b = gridPaddingTransformer;
        this.f66434d = analyticsTransformer;
    }
}
