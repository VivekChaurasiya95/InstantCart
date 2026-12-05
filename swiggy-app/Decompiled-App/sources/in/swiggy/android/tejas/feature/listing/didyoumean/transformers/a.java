package in.swiggy.android.tejas.feature.listing.didyoumean.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.SpellCorrection;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c didYouMeanTransformer;

    public a(b bVar, c cVar) {
        cVar.getClass();
        this.didYouMeanTransformer = bVar;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SpellCorrection spellCorrection = (SpellCorrection) obj;
        spellCorrection.getClass();
        Cta cta = spellCorrection.getCta();
        String link = cta != null ? cta.getLink() : null;
        if (link == null) {
            link = "";
        }
        if (link.length() > 0) {
            c cVar = this.analyticsTransformer;
            Analytics analytics = spellCorrection.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
            in.swiggy.android.tejas.feature.listing.didyoumean.model.b bVar = (in.swiggy.android.tejas.feature.listing.didyoumean.model.b) this.didYouMeanTransformer.transform(spellCorrection);
            if (bVar != null) {
                return new in.swiggy.android.tejas.feature.listing.didyoumean.model.a(bVar, analyticsData);
            }
        }
        return null;
    }
}
