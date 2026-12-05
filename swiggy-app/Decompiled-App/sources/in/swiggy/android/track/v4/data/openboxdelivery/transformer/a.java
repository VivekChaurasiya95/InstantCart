package in.swiggy.android.track.v4.data.openboxdelivery.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.gandalf.widgets.v2.SuperButton;
import com.swiggy.gandalf.widgets.v2.TrackOrderOTPVerification;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.openboxdelivery.transformers.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f66527a;
    public final in.swiggy.android.tejas.feature.superbutton.transformer.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsTransformer f66528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GridPaddingTransformer f66529d;

    public a(b bVar, in.swiggy.android.tejas.feature.superbutton.transformer.a aVar, AnalyticsTransformer analyticsTransformer, in.swiggy.android.tejas.feature.openboxdelivery.transformers.a aVar2, GridPaddingTransformer gridPaddingTransformer) {
        this.f66527a = bVar;
        this.b = aVar;
        this.f66528c = analyticsTransformer;
        this.f66529d = gridPaddingTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TrackOrderOTPVerification trackOrderOTPVerification = (TrackOrderOTPVerification) obj;
        trackOrderOTPVerification.getClass();
        String id = trackOrderOTPVerification.getId();
        List<TrackOrderOTPVerification.TrackOrderOTPItem> items = trackOrderOTPVerification.getItems();
        ArrayList arrayList = new ArrayList();
        Iterator<TrackOrderOTPVerification.TrackOrderOTPItem> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f66527a.transform(it.next()));
        }
        StylizedText title = trackOrderOTPVerification.getTitle();
        if (title == null) {
            title = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText stylizedTextA = in.swiggy.android.tejas.feature.openboxdelivery.transformers.a.a(title);
        StylizedText subtitle = trackOrderOTPVerification.getSubtitle();
        if (subtitle == null) {
            subtitle = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText stylizedTextA2 = in.swiggy.android.tejas.feature.openboxdelivery.transformers.a.a(subtitle);
        StylizedText section_title = trackOrderOTPVerification.getSection_title();
        if (section_title == null) {
            section_title = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText stylizedTextA3 = in.swiggy.android.tejas.feature.openboxdelivery.transformers.a.a(section_title);
        SuperButton primary_value = trackOrderOTPVerification.getPrimary_value();
        if (primary_value == null) {
            primary_value = new SuperButton(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.feature.superbutton.model.a aVarTransform = this.b.transform(primary_value);
        String primary_image_id = trackOrderOTPVerification.getPrimary_image_id();
        boolean show_summary_divider = trackOrderOTPVerification.getShow_summary_divider();
        Analytics analytics_context = trackOrderOTPVerification.getAnalytics_context();
        if (analytics_context == null) {
            analytics_context = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsDataTransform = this.f66528c.transform(analytics_context);
        Padding widget_padding = trackOrderOTPVerification.getWidget_padding();
        if (widget_padding == null) {
            widget_padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        return new in.swiggy.android.track.v4.data.openboxdelivery.a(new in.swiggy.android.tejas.feature.openboxdelivery.models.c(id, arrayList, stylizedTextA, stylizedTextA2, stylizedTextA3, aVarTransform, primary_image_id, show_summary_divider, analyticsDataTransform, this.f66529d.transform(widget_padding)));
    }
}
