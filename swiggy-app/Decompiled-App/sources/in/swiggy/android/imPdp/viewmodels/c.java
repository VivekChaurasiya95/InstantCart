package in.swiggy.android.imPdp.viewmodels;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f52839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f52840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f52841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BusinessLine f52842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f52844k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f52845l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f52846m;
    public final List n;
    public final AnalyticsData o;
    public final Map p;
    public final AnalyticsData q;
    public final Lazy r;
    public final Lazy s;
    public boolean t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    public c(String str, String str2, int i2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, BusinessLine businessLine, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, boolean z, String str3, List list, AnalyticsData analyticsData, LinkedHashMap linkedHashMap, AnalyticsData analyticsData2) {
        str2.getClass();
        businessLine.getClass();
        list.getClass();
        this.f52837d = str;
        this.f52838e = str2;
        this.f52839f = i2;
        this.f52840g = jVar;
        this.f52841h = iVar;
        this.f52842i = businessLine;
        this.f52843j = aVar;
        this.f52844k = cVar;
        this.f52845l = z;
        this.f52846m = str3;
        this.n = list;
        this.o = analyticsData;
        this.p = linkedHashMap;
        this.q = analyticsData2;
        final int i3 = 0;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String context;
                boolean z2;
                int i4 = i3;
                String str4 = "";
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(cVar2.f52840g, cVar2.f52842i, null, null, false, false, 1022);
                    case 1:
                        AnalyticsData analyticsData3 = cVar2.o;
                        if (analyticsData3 != null && (context = analyticsData3.getContext()) != null) {
                            str4 = context;
                        }
                        if (StringsKt.T(str4)) {
                            return null;
                        }
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = new JSONObject(str4).optString("adTrackingId");
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        String str5 = (String) failure;
                        if (str5 == null || StringsKt.T(str5)) {
                            return null;
                        }
                        return str5;
                    case 2:
                        Pair pair = new Pair("itemId", cVar2.f52838e);
                        String str6 = cVar2.f52846m;
                        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair("storeId", str6 != null ? str6 : ""));
                        String str7 = (String) cVar2.u.getF87262a();
                        if (str7 != null) {
                            linkedHashMapI.put("adTrackingId", str7);
                        }
                        return in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMapI);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(cVar2.f52841h, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                    default:
                        List list2 = cVar2.n;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            z2 = false;
                        } else {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((Badge) it.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        this.s = LazyKt.lazy(new in.swiggy.android.feature.home.b(26, this, kVar));
        final int i4 = 1;
        this.t = true;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String context;
                boolean z2;
                int i5 = i4;
                String str4 = "";
                c cVar2 = this.b;
                switch (i5) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(cVar2.f52840g, cVar2.f52842i, null, null, false, false, 1022);
                    case 1:
                        AnalyticsData analyticsData3 = cVar2.o;
                        if (analyticsData3 != null && (context = analyticsData3.getContext()) != null) {
                            str4 = context;
                        }
                        if (StringsKt.T(str4)) {
                            return null;
                        }
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = new JSONObject(str4).optString("adTrackingId");
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        String str5 = (String) failure;
                        if (str5 == null || StringsKt.T(str5)) {
                            return null;
                        }
                        return str5;
                    case 2:
                        Pair pair = new Pair("itemId", cVar2.f52838e);
                        String str6 = cVar2.f52846m;
                        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair("storeId", str6 != null ? str6 : ""));
                        String str7 = (String) cVar2.u.getF87262a();
                        if (str7 != null) {
                            linkedHashMapI.put("adTrackingId", str7);
                        }
                        return in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMapI);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(cVar2.f52841h, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                    default:
                        List list2 = cVar2.n;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            z2 = false;
                        } else {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((Badge) it.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        final int i5 = 2;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String context;
                boolean z2;
                int i6 = i5;
                String str4 = "";
                c cVar2 = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(cVar2.f52840g, cVar2.f52842i, null, null, false, false, 1022);
                    case 1:
                        AnalyticsData analyticsData3 = cVar2.o;
                        if (analyticsData3 != null && (context = analyticsData3.getContext()) != null) {
                            str4 = context;
                        }
                        if (StringsKt.T(str4)) {
                            return null;
                        }
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = new JSONObject(str4).optString("adTrackingId");
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        String str5 = (String) failure;
                        if (str5 == null || StringsKt.T(str5)) {
                            return null;
                        }
                        return str5;
                    case 2:
                        Pair pair = new Pair("itemId", cVar2.f52838e);
                        String str6 = cVar2.f52846m;
                        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair("storeId", str6 != null ? str6 : ""));
                        String str7 = (String) cVar2.u.getF87262a();
                        if (str7 != null) {
                            linkedHashMapI.put("adTrackingId", str7);
                        }
                        return in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMapI);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(cVar2.f52841h, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                    default:
                        List list2 = cVar2.n;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            z2 = false;
                        } else {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((Badge) it.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        final int i6 = 3;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String context;
                boolean z2;
                int i7 = i6;
                String str4 = "";
                c cVar2 = this.b;
                switch (i7) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(cVar2.f52840g, cVar2.f52842i, null, null, false, false, 1022);
                    case 1:
                        AnalyticsData analyticsData3 = cVar2.o;
                        if (analyticsData3 != null && (context = analyticsData3.getContext()) != null) {
                            str4 = context;
                        }
                        if (StringsKt.T(str4)) {
                            return null;
                        }
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = new JSONObject(str4).optString("adTrackingId");
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        String str5 = (String) failure;
                        if (str5 == null || StringsKt.T(str5)) {
                            return null;
                        }
                        return str5;
                    case 2:
                        Pair pair = new Pair("itemId", cVar2.f52838e);
                        String str6 = cVar2.f52846m;
                        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair("storeId", str6 != null ? str6 : ""));
                        String str7 = (String) cVar2.u.getF87262a();
                        if (str7 != null) {
                            linkedHashMapI.put("adTrackingId", str7);
                        }
                        return in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMapI);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(cVar2.f52841h, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                    default:
                        List list2 = cVar2.n;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            z2 = false;
                        } else {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((Badge) it.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        final int i7 = 4;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imPdp.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object failure;
                String context;
                boolean z2;
                int i8 = i7;
                String str4 = "";
                c cVar2 = this.b;
                switch (i8) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(cVar2.f52840g, cVar2.f52842i, null, null, false, false, 1022);
                    case 1:
                        AnalyticsData analyticsData3 = cVar2.o;
                        if (analyticsData3 != null && (context = analyticsData3.getContext()) != null) {
                            str4 = context;
                        }
                        if (StringsKt.T(str4)) {
                            return null;
                        }
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = new JSONObject(str4).optString("adTrackingId");
                            break;
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        String str5 = (String) failure;
                        if (str5 == null || StringsKt.T(str5)) {
                            return null;
                        }
                        return str5;
                    case 2:
                        Pair pair = new Pair("itemId", cVar2.f52838e);
                        String str6 = cVar2.f52846m;
                        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair("storeId", str6 != null ? str6 : ""));
                        String str7 = (String) cVar2.u.getF87262a();
                        if (str7 != null) {
                            linkedHashMapI.put("adTrackingId", str7);
                        }
                        return in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMapI);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(cVar2.f52841h, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                    default:
                        List list2 = cVar2.n;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            z2 = false;
                        } else {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((Badge) it.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
    }

    public final void R3(String str, Map map, boolean z) {
        if (map != null) {
            map.put("position", String.valueOf(this.f52839f));
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f52843j.s("store-item-view-instamart", str, "-", 9999, (String) this.v.getF87262a(), map);
        in.swiggy.android.analytics.interfaces.a aVar = this.f52843j;
        if (z) {
            aVar.d(cVarS);
        } else {
            aVar.a(cVarS);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String impressionObjectName;
        if (!this.t || this.f52845l) {
            return;
        }
        AnalyticsData analyticsData = this.q;
        R3((analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null || !StringsKt.K(impressionObjectName, "-ad", true)) ? "pdp-floating-item-icon-impression" : "pdp-floating-item-icon-impression-ad", this.p, false);
        this.t = false;
    }

    public c(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, BusinessLine businessLine, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        this("", "", 0, jVar, iVar, businessLine, aVar, cVar, kVar, true, null, EmptyList.f87280a, null, null, null);
    }
}
