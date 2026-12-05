package in.swiggy.android.tejas.feature.search.suggestionnudge.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestNudge;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    public b(c cVar, c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.ctaTransformer = cVar;
        this.analyticsTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GlobalAutoSuggestNudge globalAutoSuggestNudge = (GlobalAutoSuggestNudge) obj;
        globalAutoSuggestNudge.getClass();
        String title = globalAutoSuggestNudge.getTitle();
        String subtitle = globalAutoSuggestNudge.getSubtitle();
        String image_id = globalAutoSuggestNudge.getImage_id();
        String text_color = globalAutoSuggestNudge.getText_color();
        String gradient_color = globalAutoSuggestNudge.getGradient_color();
        c cVar = this.analyticsTransformer;
        Analytics analytics = globalAutoSuggestNudge.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        c cVar2 = this.ctaTransformer;
        Cta cta = globalAutoSuggestNudge.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.feature.search.suggestionnudge.model.a(title, subtitle, image_id, text_color, gradient_color, analyticsData, (CTA) cVar2.transform(cta), globalAutoSuggestNudge.getCategory(), globalAutoSuggestNudge.getCategory_icon_id(), globalAutoSuggestNudge.getCategory_icon_text());
    }
}
