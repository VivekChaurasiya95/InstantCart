package in.swiggy.android.tejas.feature.search.suggestionstooltip.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.SearchSuggestionTooltip;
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
        SearchSuggestionTooltip searchSuggestionTooltip = (SearchSuggestionTooltip) obj;
        searchSuggestionTooltip.getClass();
        String text = searchSuggestionTooltip.getText();
        String tex_color = searchSuggestionTooltip.getTex_color();
        String text_font_name = searchSuggestionTooltip.getText_font_name();
        c cVar = this.analyticsTransformer;
        Analytics analytics = searchSuggestionTooltip.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        c cVar2 = this.ctaTransformer;
        Cta cta = searchSuggestionTooltip.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a(text, tex_color, text_font_name, analyticsData, (CTA) cVar2.transform(cta));
    }
}
