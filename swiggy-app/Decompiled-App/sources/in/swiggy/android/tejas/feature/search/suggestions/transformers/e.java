package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.InlineSuggestion;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.analyticsTransformer = cVar;
        this.ctaTransformer = cVar2;
        this.textInfoTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        InlineSuggestion inlineSuggestion = (InlineSuggestion) obj;
        inlineSuggestion.getClass();
        if (inlineSuggestion.equals(new InlineSuggestion(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = inlineSuggestion.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ctaTransformer;
        Cta cta = inlineSuggestion.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(cta);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.textInfoTransformer;
        TextInfo suggestion_text = inlineSuggestion.getSuggestion_text();
        if (suggestion_text == null) {
            suggestion_text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new in.swiggy.android.tejas.feature.search.suggestions.model.c((TextInfoV2) cVar3.transform(suggestion_text), cta2, inlineSuggestion.getPrefix_icon(), inlineSuggestion.getSuffix_icon(), analyticsData);
    }
}
