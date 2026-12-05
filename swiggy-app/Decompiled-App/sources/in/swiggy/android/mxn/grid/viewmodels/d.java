package in.swiggy.android.mxn.grid.viewmodels;

import android.net.Uri;
import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {
    public final Integer A;
    public final String B;
    public final Lazy C;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59554m;
    public final GridImageItem n;
    public final String o;
    public final String p;
    public final int q;
    public final String r;
    public final int s;
    public final String t;
    public final ObservableField u;
    public in.swiggy.android.mxn_common.helpers.d v;
    public in.swiggy.android.cappingsdk.b w;
    public final String x;
    public final String y;
    public final String z;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, GridImageItem gridImageItem, String str, String str2, String str3, int i4, String str4, int i5, String str5) {
        String link;
        String link2;
        String strConcat;
        String host;
        String attributionContext;
        String value;
        String context;
        String value2;
        String string = UUID.randomUUID().toString();
        string.getClass();
        aVar.getClass();
        gridImageItem.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        AnalyticsData analytics = gridImageItem.getAnalytics();
        String id = (analytics == null || (value2 = analytics.getValue()) == null) ? gridImageItem.getId() : value2;
        AnalyticsData analytics2 = gridImageItem.getAnalytics();
        String str6 = (analytics2 == null || (context = analytics2.getContext()) == null) ? str : context;
        AnalyticsData analytics3 = gridImageItem.getAnalytics();
        String id2 = (analytics3 == null || (value = analytics3.getValue()) == null) ? gridImageItem.getId() : value;
        AnalyticsData analytics4 = gridImageItem.getAnalytics();
        if (analytics4 == null || (strConcat = analytics4.getContext()) == null) {
            CTA action = gridImageItem.getAction();
            action.getClass();
            strConcat = str2.concat(((str3.equals("explore") || str3.equals("presearch")) && (((link = action.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = action.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) ? "$".concat(string) : "");
        }
        super(aVar, "impression-image-card-item-gads", id, str6, "click-image-card-item-gads", id2, strConcat, i4);
        this.f59552k = i2;
        this.f59553l = i3;
        this.f59554m = aVar;
        this.n = gridImageItem;
        this.o = str2;
        this.p = str3;
        this.q = i4;
        this.r = str4;
        this.s = i5;
        this.t = str5;
        String queryParameter = null;
        this.u = new ObservableField(new in.swiggy.dls.componentkit.ads.ui.a(null));
        AnalyticsData analytics5 = gridImageItem.getAnalytics();
        this.x = (analytics5 == null || (attributionContext = analytics5.getAttributionContext()) == null) ? "image_card" : attributionContext;
        this.y = gridImageItem.getId();
        String link3 = gridImageItem.getAction().getLink();
        Uri uri = Uri.parse(link3 != null ? link3 : "");
        if (uri != null && (host = uri.getHost()) != null && com.bumptech.glide.d.d0(uri.getQueryParameter("query")) && !com.bumptech.glide.d.a0(host) && (host.equals("explore") || host.equals("search"))) {
            queryParameter = uri.getQueryParameter("query");
        }
        this.z = queryParameter;
        this.A = Integer.valueOf(i4);
        this.B = "collection";
        this.C = LazyKt.lazy(new c(this, 0));
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.x;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return this.z;
    }

    public final void M0() {
        String pixelClickUrl;
        LinkedHashMap linkedHashMapS = p0.s((Map) this.C.getF87262a());
        linkedHashMapS.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(this.s + 1))));
        String str = this.t;
        if (str != null) {
            linkedHashMapS.putAll(o0.b(new Pair("order_id", str)));
        }
        GridImageItem gridImageItem = this.n;
        ThirdPartyAdsTracker thirdPartyAdsTracker = gridImageItem.getThirdPartyAdsTracker();
        if (thirdPartyAdsTracker != null && (pixelClickUrl = thirdPartyAdsTracker.getPixelClickUrl()) != null) {
            in.swiggy.android.mxn_common.helpers.d dVar = this.v;
            if (dVar == null) {
                Intrinsics.l("thirdPartyAdsTrackerManager");
                throw null;
            }
            dVar.b(pixelClickUrl, gridImageItem.getId(), j());
        }
        Z0(linkedHashMapS);
        in.swiggy.android.listingkit.interfaces.c.d0(this, this.o, null, linkedHashMapS, 6);
        checkForRelevanceWidgetApplicable(gridImageItem.getAction().getType(), gridImageItem.getAction().getLink());
        in.swiggy.android.cappingsdk.b bVar = this.w;
        if (bVar != null) {
            bVar.c(CappingMode.CLICK, null);
        } else {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.B;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.A;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.q);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        m(null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        String screenName;
        String screenName2;
        GridImageItem gridImageItem = this.n;
        AnalyticsData analytics = gridImageItem.getAnalytics();
        if (analytics == null || (screenName = analytics.getScreenName()) == null) {
            screenName = "";
        }
        if (screenName.length() == 0) {
            return this.p;
        }
        AnalyticsData analytics2 = gridImageItem.getAnalytics();
        return (analytics2 == null || (screenName2 = analytics2.getScreenName()) == null) ? "" : screenName2;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59554m;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        super.m(map);
        Map map2 = (Map) this.C.getF87262a();
        if (map != null) {
            map2.putAll(map);
        }
        map2.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(this.s + 1))));
        String strJ = j();
        String str = this.f69571c;
        if (str == null) {
            str = "-";
        }
        this.f59554m.a(this.f59554m.s(strJ, this.b, str, this.q + 1, this.f69572d, map2));
        this.f69577i = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.y;
    }
}
