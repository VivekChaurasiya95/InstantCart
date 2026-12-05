package in.swiggy.android.mxn.feature.home.timebound;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59052m;
    public final in.swiggy.android.commons.utils.contextservice.c n;
    public final String o;
    public final p p;
    public final float q;
    public final float r;
    public boolean s;
    public final in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.b t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final Map y;
    public final HashMap z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(in.swiggy.android.analytics.interfaces.a aVar, int i2, int i3, in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.c cVar, String str, in.swiggy.android.commons.utils.contextservice.c cVar2, String str2, p pVar, Map map) {
        Map mapC;
        super(aVar, "impression-DMWS-store-offer", "-", str, "-", "-", "-", 0);
        aVar.getClass();
        str.getClass();
        cVar2.getClass();
        str2.getClass();
        pVar.getClass();
        this.f59050k = aVar;
        this.f59051l = i2;
        this.f59052m = i3;
        this.n = cVar2;
        this.o = str2;
        this.p = pVar;
        float f2 = i2;
        this.q = 0.075f * f2;
        this.r = f2 * 0.235f;
        in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.b bVarA = cVar.a();
        this.t = bVarA;
        this.u = bVarA.d();
        String widgetId = cVar.getWidgetId();
        this.v = bVarA.a();
        this.w = bVarA.b();
        String strC = bVarA.c();
        Locale locale = Locale.ROOT;
        this.x = o6.q(locale, strC, locale);
        AnalyticsData analyticsData = cVar.getAnalyticsData();
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            if (map == null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = cVar.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId2 = cVar.getWidgetId();
                aVar2.getClass();
                mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2);
            } else {
                mapC = map;
            }
        }
        this.y = mapC;
        this.z = p0.e(new Pair("widgetId", widgetId));
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.s;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return 0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.o;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.s = true;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59050k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return null;
    }
}
