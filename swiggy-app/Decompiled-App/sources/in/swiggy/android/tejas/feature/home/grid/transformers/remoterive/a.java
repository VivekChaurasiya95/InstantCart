package in.swiggy.android.tejas.feature.home.grid.transformers.remoterive;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.RiveEventAction;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    public a(c cVar, c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.ctaTransformer = cVar;
        this.analyticsTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RiveEventAction riveEventAction = (RiveEventAction) obj;
        riveEventAction.getClass();
        if (Intrinsics.e(riveEventAction, new RiveEventAction(null, null, null, null, 15, null))) {
            return null;
        }
        String key = riveEventAction.getKey();
        if (StringsKt.T(key)) {
            return null;
        }
        c cVar = this.ctaTransformer;
        Cta action = riveEventAction.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta = (CTA) cVar.transform(action);
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = riveEventAction.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction(key, cta, (AnalyticsData) cVar2.transform(analytics));
    }
}
