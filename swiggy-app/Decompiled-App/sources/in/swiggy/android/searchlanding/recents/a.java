package in.swiggy.android.searchlanding.recents;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.recentsearch.model.b f63728a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f63730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f63731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f63732f;

    public a(in.swiggy.android.tejas.feature.listing.recentsearch.model.b bVar, Function1 function1, boolean z, int i2, Map map) {
        String str;
        String str2;
        bVar.getClass();
        function1.getClass();
        this.f63728a = bVar;
        this.b = function1;
        new in.swiggy.android.analytics.attribution.b("explore", (String) null, (String) null, "recent_search", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(i2), null, null, bVar.b(), null, null, null, (map == null || (str2 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) == null) ? "null" : str2, (map == null || (str = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) ? "null" : str, null, null, null, 14811), 38);
        this.f63731e = new AnalyticsData("explore", bVar.b(), String.valueOf(z), null, "click-recent-search-suggestion", Integer.valueOf(i2), null, map, 72, null);
        this.f63732f = bVar.b();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63729c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f63731e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
        in.swiggy.android.tejas.feature.listing.recentsearch.model.b bVar = this.f63728a;
        CTA ctaA = bVar.a();
        if (ctaA == null) {
            this.b.invoke(bVar.b());
            return;
        }
        k kVar = this.f63730d;
        if (kVar != null) {
            k.v(kVar, ctaA.getType(), ctaA.getLink(), null, 4);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }
}
