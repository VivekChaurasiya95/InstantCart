package in.swiggy.android.widget.image.compose;

import android.net.Uri;
import androidx.camera.camera2.internal.l;
import com.facebook.appevents.iap.t;
import com.facebook.appevents.j;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ScaleTypeEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.w1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends o implements r, in.swiggy.android.listingkit.interfaces.c {
    public final String A;
    public boolean B;
    public boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridImageItem f73536a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f73539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f73540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f73543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f73544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BusinessLine f73545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f73546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f73547m;
    public final GridItemOrdering n;
    public final Function0 o;
    public final in.swiggy.android.cappingsdk.b p;
    public final in.swiggy.android.mxn_common.helpers.d q;
    public final x r;
    public final Function0 s;
    public final Function1 t;
    public final w1 u;
    public boolean v;
    public final Map w;
    public final boolean x;
    public final LinkedHashMap y;
    public final e0 z;

    public e(GridImageItem gridImageItem, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, boolean z, b2 b2Var, String str, in.swiggy.android.analytics.interfaces.a aVar3, int i2, int i3, String str2, String str3, String str4, String str5, LinkedHashMap linkedHashMap, boolean z2, BusinessLine businessLine, int i4, int i5, GridItemOrdering gridItemOrdering, Function0 function0, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.mxn_common.helpers.d dVar, IFeatureFlags iFeatureFlags, x xVar, Function0 function1, Function1 function2, w1 w1Var, Map map, boolean z3, c cVar) {
        ImageScaleType imageScaleType;
        String screenName;
        String context;
        gridImageItem.getClass();
        b2Var.getClass();
        aVar3.getClass();
        str5.getClass();
        businessLine.getClass();
        function0.getClass();
        bVar.getClass();
        dVar.getClass();
        iFeatureFlags.getClass();
        function1.getClass();
        this.f73536a = gridImageItem;
        this.b = b2Var;
        this.f73537c = str;
        this.f73538d = aVar3;
        this.f73539e = i2;
        this.f73540f = i3;
        this.f73541g = str2;
        this.f73542h = str3;
        this.f73543i = str5;
        this.f73544j = linkedHashMap;
        this.f73545k = businessLine;
        this.f73546l = i4;
        this.f73547m = i5;
        this.n = gridItemOrdering;
        this.o = function0;
        this.p = bVar;
        this.q = dVar;
        this.r = xVar;
        this.s = function1;
        this.t = function2;
        this.u = w1Var;
        this.w = map != null ? p0.o(map) : null;
        boolean z4 = false;
        if (j.O(iFeatureFlags.getValue("android_enable_cpv_impression_logic"), true)) {
            AnalyticsData analytics = gridImageItem.getAnalytics();
            if (StringsKt.K((analytics == null || (context = analytics.getContext()) == null) ? str2 : context, "adTrackingId", false)) {
                z4 = true;
            }
        }
        this.x = z4;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        AnalyticsData analytics2 = gridImageItem.getAnalytics();
        Map<String, String> extraData = analytics2 != null ? analytics2.getExtraData() : null;
        aVar4.getClass();
        this.y = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str4, str3, extraData);
        String strO = l.o(gridImageItem.getId(), str4);
        String imageId = gridImageItem.getImageId();
        String altText = gridImageItem.getAltText();
        altText = altText == null ? "" : altText;
        Integer numValueOf = z2 ? Integer.valueOf(in.swiggy.android.mxn_common.b.gourmet_dark_placeholder) : com.bumptech.glide.d.f14991h;
        ScaleTypeEntity scaleTypeEntity = gridImageItem.getScaleTypeEntity();
        int i6 = scaleTypeEntity == null ? -1 : d.f73535a[scaleTypeEntity.ordinal()];
        if (i6 == 1) {
            imageScaleType = ImageScaleType.Fill;
        } else if (i6 != 2) {
            imageScaleType = i6 != 3 ? ImageScaleType.CenterCrop : ImageScaleType.CenterInside;
        } else {
            imageScaleType = ImageScaleType.Fit;
        }
        this.z = i.d(i.a(new f(strO, imageId, aVar, aVar2, altText, z, numValueOf, imageScaleType, z3, cVar)));
        AnalyticsData analytics3 = gridImageItem.getAnalytics();
        if (analytics3 != null && (screenName = analytics3.getScreenName()) != null) {
            String str6 = screenName.length() > 0 ? screenName : null;
            if (str6 != null) {
                str = str6;
            }
        }
        this.A = str;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        String context;
        AnalyticsData analytics = this.f73536a.getAnalytics();
        return (analytics == null || (context = analytics.getContext()) == null) ? this.f73541g : context;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        String attributionContext;
        AnalyticsData analytics = this.f73536a.getAnalytics();
        return (analytics == null || (attributionContext = analytics.getAttributionContext()) == null) ? "image_card" : attributionContext;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        String clickObjectName;
        GridImageItem gridImageItem = this.f73536a;
        if (gridImageItem.isManualAds()) {
            return "click-image-card-item-ad";
        }
        AnalyticsData analytics = gridImageItem.getAnalytics();
        return (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) ? "click-image-card-item" : clickObjectName;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        String value;
        GridImageItem gridImageItem = this.f73536a;
        AnalyticsData analytics = gridImageItem.getAnalytics();
        return (analytics == null || (value = analytics.getValue()) == null) ? gridImageItem.getId() : value;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        String host;
        String link = this.f73536a.getAction().getLink();
        if (link == null) {
            link = "";
        }
        Uri uri = Uri.parse(link);
        if (uri == null || (host = uri.getHost()) == null || !com.bumptech.glide.d.d0(uri.getQueryParameter("query")) || com.bumptech.glide.d.a0(host)) {
            return null;
        }
        if (host.equals("explore") || host.equals("search")) {
            return uri.getQueryParameter("query");
        }
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.B;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        String value;
        GridImageItem gridImageItem = this.f73536a;
        AnalyticsData analytics = gridImageItem.getAnalytics();
        return (analytics == null || (value = analytics.getValue()) == null) ? gridImageItem.getId() : value;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        String impressionObjectName;
        GridImageItem gridImageItem = this.f73536a;
        if (gridImageItem.isManualAds()) {
            return "impression-image-card-item-ad";
        }
        AnalyticsData analytics = gridImageItem.getAnalytics();
        return (analytics == null || (impressionObjectName = analytics.getImpressionObjectName()) == null) ? "impression-image-card-item" : impressionObjectName;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return "collection";
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.f73540f);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        this.v = true;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.z;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x018c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0196  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String link;
        String link2;
        String link3;
        ArrayList arrayListX;
        ArrayList arrayList;
        w1 w1Var;
        String pixelClickUrl;
        bVar.getClass();
        if (g() && (bVar instanceof a)) {
            LinkedHashMap linkedHashMapH = h(null);
            GridImageItem gridImageItem = this.f73536a;
            ThirdPartyAdsTracker thirdPartyAdsTracker = gridImageItem.getThirdPartyAdsTracker();
            String str = this.A;
            if (thirdPartyAdsTracker != null && (pixelClickUrl = thirdPartyAdsTracker.getPixelClickUrl()) != null) {
                this.q.b(pixelClickUrl, gridImageItem.getId(), str);
            }
            Z0(linkedHashMapH);
            String str2 = this.f73542h;
            in.swiggy.android.listingkit.interfaces.c.d0(this, str2, null, linkedHashMapH, 6);
            CTA action = gridImageItem.getAction();
            str.getClass();
            action.getClass();
            if ((str.equals("explore") || str.equals("presearch")) && (((link = action.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = action.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
                String link4 = gridImageItem.getAction().getLink();
                link3 = link4 + ((link4 == null || StringsKt.L(link4, '?')) ? '&' : '?') + "randomTrackingId=" + this.f73543i;
            } else {
                link3 = gridImageItem.getAction().getLink();
                if (link3 == null) {
                    link3 = "";
                }
                if (StringsKt.K(link3, "SWIGGY_ONE", false)) {
                    link3 = com.airbnb.lottie.compose.a.n(link3.concat(StringsKt.L(link3, '?') ? "&" : "?"), "source_widget_type=", str2, "&source_banner_id=", gridImageItem.getId());
                } else if (StringsKt.K(link3, "push_notification_resub", false)) {
                    link3 = w.m(link3.concat(StringsKt.L(link3, '?') ? "&" : "?"), "bannerId=", gridImageItem.getId());
                }
            }
            String strK = in.swiggy.android.widget.grid.rxcards.view.di.b.K((str.equals("ux4-home-page") ? 1 : 0) + this.f73539e, this.f73540f + 1, link3);
            HashMap mapE = p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.TRUE));
            t.p(gridImageItem.getAction().getType(), mapE, this.w);
            BusinessLine businessLine = this.f73545k;
            businessLine.getClass();
            if (businessLine == BusinessLine.Instamart) {
                HashMap map = new HashMap();
                map.putAll(linkedHashMapH);
                map.put("screenName", str);
                arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
                map.remove("storeId");
                arrayListX.add(map);
            } else {
                arrayListX = null;
            }
            ArrayList arrayList2 = (ArrayList) this.o.invoke();
            if (arrayList2 != null) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                if (arrayListX != null) {
                    arrayList3.addAll(arrayListX);
                }
                arrayList = arrayList3;
            } else {
                arrayList = arrayListX;
            }
            w1 w1Var2 = this.u;
            if (w1Var2 != null) {
                String strO = o6.o(gridImageItem.getAction().getType());
                if (n0.C("deeplink", strO)) {
                    String link5 = gridImageItem.getAction().getLink();
                    if (link5 == null) {
                        link5 = "";
                    }
                    if (!StringsKt.K(link5, in.swiggy.android.widget.commons.d.MENU_DEEPLINK_PREFIX, false)) {
                        if (strO.equals("menu")) {
                            w1Var = null;
                        }
                    }
                } else if (strO.equals("menu")) {
                    w1Var = null;
                }
                w1Var = w1Var2;
            } else {
                w1Var = null;
            }
            x xVar = this.r;
            if (xVar == null) {
                this.b.f69854a.a(new h1(gridImageItem.getAction().getType(), strK, mapE, arrayList, null, w1Var, new ImageGridComposeViewModel$ctaHandler$3(0, this, e.class, "trackClick", "trackClick()V", 0), new ImageGridComposeViewModel$ctaHandler$4(0, this, e.class, "canAct", "canAct()Z", 0), 16));
                return;
            }
            xVar.h(gridImageItem.getAction().getType(), strK, arrayList, mapE);
            if (w1Var != null) {
                Function1 function1 = this.t;
                if (function1 == null) {
                    com.google.gson.internal.c.t("Required value was null.");
                    return;
                }
                function1.invoke(w1Var);
            }
            CappingMode cappingMode = CappingMode.CLICK;
            String id = gridImageItem.getId();
            String entityType = gridImageItem.getEntityType();
            this.p.c(cappingMode, new in.swiggy.android.cappingsdk.a(id, entityType != null ? entityType : "", gridImageItem.getFrequencyCapping(), false));
        }
    }

    public final boolean g() {
        if (this.v || !((Boolean) this.s.invoke()).booleanValue()) {
            return false;
        }
        x xVar = this.r;
        return xVar != null ? xVar.a() : true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
        this.C = z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f73540f);
    }

    public final LinkedHashMap h(Map map) {
        LinkedHashMap linkedHashMapS = p0.s(this.y);
        if (map != null) {
            linkedHashMapS.putAll(map);
        }
        linkedHashMapS.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(this.f73539e + 1));
        GridItemOrdering gridItemOrdering = this.n;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        GridItemOrdering gridItemOrdering2 = gridItemOrdering;
        BusinessLine businessLine = this.f73545k;
        businessLine.getClass();
        gridItemOrdering2.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapS, this.f73544j, businessLine, this.f73540f, this.f73547m, this.f73546l, gridItemOrdering2, this.o);
        return linkedHashMapS;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.A;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.B = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f73538d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        if (g()) {
            BusinessLine businessLine = BusinessLine.Instamart;
            boolean z = this.B;
            if (this.f73545k == businessLine) {
                if (z) {
                    return;
                }
            } else if ((z && !this.x && !this.C) || !(!StringsKt.T(S()))) {
                return;
            }
            String strS = S();
            String strL = L();
            if (strL == null) {
                strL = "-";
            }
            int i2 = this.f73540f + 1;
            String strB = B();
            LinkedHashMap linkedHashMapH = h(map);
            in.swiggy.android.analytics.interfaces.a aVar = this.f73538d;
            aVar.a(aVar.s(this.A, strS, strL, i2, strB, linkedHashMapH));
            this.B = true;
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String pixelSeenImpressionUrl;
        if (g()) {
            boolean z = this.B;
            GridImageItem gridImageItem = this.f73536a;
            if (!z && gridImageItem.getFrequencyCapping() != null) {
                CappingMode cappingMode = CappingMode.VIEW;
                String id = gridImageItem.getId();
                String entityType = gridImageItem.getEntityType();
                if (entityType == null) {
                    entityType = "";
                }
                this.p.c(cappingMode, new in.swiggy.android.cappingsdk.a(id, entityType, gridImageItem.getFrequencyCapping(), false));
            }
            m(this.f73544j);
            ThirdPartyAdsTracker thirdPartyAdsTracker = gridImageItem.getThirdPartyAdsTracker();
            if (thirdPartyAdsTracker == null || (pixelSeenImpressionUrl = thirdPartyAdsTracker.getPixelSeenImpressionUrl()) == null) {
                return;
            }
            this.q.c(pixelSeenImpressionUrl, gridImageItem.getId(), this.A);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        String link;
        String link2;
        String context;
        GridImageItem gridImageItem = this.f73536a;
        AnalyticsData analytics = gridImageItem.getAnalytics();
        if (analytics != null && (context = analytics.getContext()) != null) {
            return context;
        }
        CTA action = gridImageItem.getAction();
        action.getClass();
        String str = this.f73537c;
        return this.f73542h.concat(((str.equals("explore") || str.equals("presearch")) && (((link = action.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = action.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) ? w.k("$", this.f73543i) : "");
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.f73536a.getId();
    }
}
