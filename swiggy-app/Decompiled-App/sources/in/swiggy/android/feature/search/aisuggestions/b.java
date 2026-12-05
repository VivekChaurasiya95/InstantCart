package in.swiggy.android.feature.search.aisuggestions;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.aisuggestions.model.c f50168a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f50169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.item.label.d f50170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f50171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f50172f;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public b(in.swiggy.android.tejas.feature.listing.aisuggestions.model.c r21, int r22, java.lang.String r23, in.swiggy.android.analytics.interfaces.a r24, in.swiggy.android.listingkit.interfaces.k r25, in.swiggy.android.commons.utils.contextservice.c r26, in.swiggy.android.mvvm.services.k r27, in.swiggy.android.dls.theme.ThemeType r28) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.search.aisuggestions.b.<init>(in.swiggy.android.tejas.feature.listing.aisuggestions.model.c, int, java.lang.String, in.swiggy.android.analytics.interfaces.a, in.swiggy.android.listingkit.interfaces.k, in.swiggy.android.commons.utils.contextservice.c, in.swiggy.android.mvvm.services.k, in.swiggy.android.dls.theme.ThemeType):void");
    }

    public final AnalyticsData a(AnalyticsData analyticsData, int i2, String str) {
        if (analyticsData == null) {
            return null;
        }
        String screenName = analyticsData.getScreenName();
        String str2 = StringsKt.T(screenName) ? str : screenName;
        Integer position = analyticsData.getPosition();
        Integer numValueOf = Integer.valueOf(position != null ? position.intValue() : i2);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.tejas.feature.listing.aisuggestions.model.c cVar = this.f50168a;
        RequestContextMetadata contextMetadata = cVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = cVar.getWidgetId();
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = p0.c();
        }
        mapC.putAll(extraData);
        return AnalyticsData.copy$default(analyticsData, str2, null, null, null, null, numValueOf, null, mapC, 94, null);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.widget.item.label.d dVar = this.f50170d;
        if (dVar != null) {
            dVar.init();
        }
        n();
        Iterator it = this.f50171e.iterator();
        while (it.hasNext()) {
            ((a) it.next()).n();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50169c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.f50172f) {
            return;
        }
        this.f50172f = true;
        AnalyticsData analyticsData = this.f50169c;
        f2(analyticsData, analyticsData != null ? analyticsData.getImpressionObjectName() : null, new AiSuggestionsViewModel$onImpression$1(1, this.b, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
    }
}
