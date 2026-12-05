package in.swiggy.android.widget.animated.carousel.compose.factory;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.collection.d1;
import androidx.work.impl.model.p;
import defpackage.w;
import in.swiggy.android.commonsui.view.video.VideoCache;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardEntity;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.MealCollectionType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.animated.carousel.compose.kit.g;
import in.swiggy.android.widget.animated.carousel.compose.kit.h;
import in.swiggy.android.widget.animated.carousel.compose.kit.n;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {
    public boolean A;
    public j B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimatedCarouselCardEntity f68825a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f68826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f68828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f68829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f68830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f68831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f68832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b2 f68834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SharedPreferences f68835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f68836m;
    public final in.swiggy.android.analytics.newrelic.b n;
    public final q0 o;
    public final q0 p;
    public final q0 q;
    public final io.reactivex.disposables.a r;
    public final Set s;
    public final x t;
    public final in.swiggy.android.listingkit.handlers.a u;
    public final Function0 v;
    public final ThemeType w;
    public boolean x;
    public final e0 y;
    public final LinkedHashSet z;

    public b(n nVar, AnimatedCarouselCardEntity animatedCarouselCardEntity, ArrayList arrayList, ArrayList arrayList2, int i2, String str, HashMap map, Function0 function0, in.swiggy.android.cartkit.interfaces.a aVar, c cVar, in.swiggy.android.analytics.interfaces.a aVar2, b2 b2Var, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, q0 q0Var, q0 q0Var2, q0 q0Var3, io.reactivex.disposables.a aVar3, Set set, x xVar, in.swiggy.android.listingkit.handlers.a aVar4, Function0 function1, ThemeType themeType) {
        str.getClass();
        function0.getClass();
        aVar.getClass();
        aVar2.getClass();
        b2Var.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        bVar2.getClass();
        set.getClass();
        themeType.getClass();
        this.f68825a = animatedCarouselCardEntity;
        this.b = arrayList;
        this.f68826c = arrayList2;
        this.f68827d = i2;
        this.f68828e = str;
        this.f68829f = map;
        this.f68830g = function0;
        this.f68831h = aVar;
        this.f68832i = cVar;
        this.f68833j = aVar2;
        this.f68834k = b2Var;
        this.f68835l = sharedPreferences;
        this.f68836m = bVar;
        this.n = bVar2;
        this.o = q0Var;
        this.p = q0Var2;
        this.q = q0Var3;
        this.r = aVar3;
        this.s = set;
        this.t = xVar;
        this.u = aVar4;
        this.v = function1;
        this.w = themeType;
        this.y = i.d(i.a(nVar));
        this.z = new LinkedHashSet();
    }

    public static String x(ReelListingEntity reelListingEntity, int i2) {
        String strB = reelListingEntity.getData().b();
        return StringsKt.T(strB) ? androidx.compose.ui.unit.a.i(i2, reelListingEntity.getData().e(), "-") : strB;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        if (this.x) {
            return;
        }
        this.x = true;
        j jVar = this.B;
        if (jVar != null) {
            ((ICartService) this.f68832i.get()).getCustomizationSheetDismissCallback().y3(jVar);
        }
        this.B = null;
        this.q.l(null, Boolean.TRUE);
        for (in.swiggy.android.widget.dynamic.widget.compose.factory.f fVar : this.f68826c) {
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.y;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.tejas.commons.feature.reels.d data;
        Object failure;
        in.swiggy.android.tejas.commons.feature.reels.d data2;
        MenuItem menuItemG;
        Restaurant restaurantJ;
        in.swiggy.android.tejas.commons.feature.reels.d data3;
        MenuItem menuItemG2;
        Restaurant restaurantJ2;
        DynamicCreativeConfig dynamicCreativeConfig;
        AnalyticsData analytics;
        String impressionObjectName;
        String value;
        String impressionObjectName2;
        String value2;
        bVar.getClass();
        if (g()) {
            in.swiggy.android.widget.animated.carousel.compose.kit.j jVar = bVar instanceof in.swiggy.android.widget.animated.carousel.compose.kit.j ? (in.swiggy.android.widget.animated.carousel.compose.kit.j) bVar : null;
            if (jVar == null) {
                return;
            }
            boolean z = jVar instanceof g;
            ArrayList arrayList = this.f68826c;
            ArrayList arrayList2 = this.b;
            if (z) {
                g gVar = (g) jVar;
                int i2 = gVar.f68899a;
                int iT = t(i2);
                ReelListingEntity reelListingEntity = (ReelListingEntity) CollectionsKt.W(iT, arrayList2);
                if (reelListingEntity == null) {
                    in.swiggy.android.widget.dynamic.widget.compose.factory.f fVar = (in.swiggy.android.widget.dynamic.widget.compose.factory.f) CollectionsKt.W(i2, arrayList);
                    if (fVar == null || (dynamicCreativeConfig = fVar.f71195a) == null || (analytics = dynamicCreativeConfig.getAnalytics()) == null || (impressionObjectName = analytics.getImpressionObjectName()) == null || StringsKt.T(impressionObjectName) || (value = analytics.getValue()) == null || StringsKt.T(value)) {
                        return;
                    }
                    String screenName = analytics.getScreenName();
                    String impressionObjectName3 = analytics.getImpressionObjectName();
                    String str = impressionObjectName3 == null ? "" : impressionObjectName3;
                    String value3 = analytics.getValue();
                    String str2 = value3 == null ? "" : value3;
                    String strValueOf = String.valueOf(i2);
                    String context = analytics.getContext();
                    String str3 = context == null ? "" : context;
                    Map<String, String> extraData = analytics.getExtraData();
                    in.swiggy.android.analytics.interfaces.a aVar = this.f68833j;
                    aVar.a(aVar.i(screenName, str, str2, strValueOf, str3, extraData));
                    return;
                }
                if (this.z.add(x(reelListingEntity, iT))) {
                    w("impression-swiggy-bites-page", reelListingEntity.getData(), gVar.f68899a, true, i(reelListingEntity.getData()));
                }
                w("impression-swiggy-bites-video", reelListingEntity.getData(), gVar.f68899a, true, kotlin.collections.p0.k(i(reelListingEntity.getData()), kotlin.collections.p0.g(new Pair("watched_time", String.valueOf(gVar.b / 1000)), new Pair("total_video_duration", String.valueOf(gVar.f68900c / 1000)))));
                AnalyticsData analyticsDataA = reelListingEntity.getData().a();
                if (analyticsDataA == null || (impressionObjectName2 = analyticsDataA.getImpressionObjectName()) == null || StringsKt.T(impressionObjectName2) || (value2 = analyticsDataA.getValue()) == null || StringsKt.T(value2)) {
                    return;
                }
                String screenName2 = analyticsDataA.getScreenName();
                String impressionObjectName4 = analyticsDataA.getImpressionObjectName();
                String str4 = impressionObjectName4 == null ? "" : impressionObjectName4;
                String value4 = analyticsDataA.getValue();
                String str5 = value4 == null ? "" : value4;
                String strValueOf2 = String.valueOf(i2);
                String context2 = analyticsDataA.getContext();
                String str6 = context2 == null ? "" : context2;
                Map<String, String> extraData2 = analyticsDataA.getExtraData();
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f68833j;
                aVar2.a(aVar2.i(screenName2, str4, str5, strValueOf2, str6, extraData2));
                return;
            }
            if (jVar instanceof in.swiggy.android.widget.animated.carousel.compose.kit.f) {
                int iT2 = t(((in.swiggy.android.widget.animated.carousel.compose.kit.f) jVar).f68898a);
                ReelListingEntity reelListingEntity2 = (ReelListingEntity) CollectionsKt.W(iT2, arrayList2);
                if (reelListingEntity2 == null) {
                    return;
                }
                q0 q0Var = this.o;
                q0Var.l(null, Boolean.valueOf(!((Boolean) q0Var.getValue()).booleanValue()));
                w(((Boolean) q0Var.getValue()).booleanValue() ? "click-swiggy-bites-video-mute" : "click-swiggy-bites-video-unmute", reelListingEntity2.getData(), iT2, false, i(reelListingEntity2.getData()));
                return;
            }
            boolean z2 = jVar instanceof in.swiggy.android.widget.animated.carousel.compose.kit.d;
            in.swiggy.android.cartkit.interfaces.a aVar3 = this.f68831h;
            Set set = this.s;
            ThemeType themeType = this.w;
            x xVar = this.t;
            if (z2) {
                int i3 = ((in.swiggy.android.widget.animated.carousel.compose.kit.d) jVar).f68896a;
                if (in.swiggy.android.menupage.fragment.g.D(set)) {
                    return;
                }
                int iT3 = t(i3);
                ReelListingEntity reelListingEntity3 = (ReelListingEntity) CollectionsKt.W(iT3, arrayList2);
                if (reelListingEntity3 == null || (data3 = reelListingEntity3.getData()) == null || (menuItemG2 = data3.g()) == null || (restaurantJ2 = data3.j()) == null) {
                    return;
                }
                Map map = (Map) this.p.getValue();
                ReelListingEntity reelListingEntity4 = (ReelListingEntity) CollectionsKt.W(iT3, arrayList2);
                String strX = reelListingEntity4 != null ? x(reelListingEntity4, iT3) : null;
                Integer num = (Integer) map.get(strX != null ? strX : "");
                int iIntValue = num != null ? num.intValue() : 0;
                this.q.l(null, Boolean.TRUE);
                if (xVar != null) {
                    xVar.f(menuItemG2, restaurantJ2, themeType);
                } else {
                    aVar3.f(menuItemG2, restaurantJ2, themeType);
                }
                w(iIntValue == 0 ? "click-item-add" : "click-item-increment", data3, iT3, false, iIntValue == 0 ? i(data3) : h(data3));
                return;
            }
            if (jVar instanceof in.swiggy.android.widget.animated.carousel.compose.kit.b) {
                int i4 = ((in.swiggy.android.widget.animated.carousel.compose.kit.b) jVar).f68894a;
                if (in.swiggy.android.menupage.fragment.g.D(set)) {
                    return;
                }
                int iT4 = t(i4);
                ReelListingEntity reelListingEntity5 = (ReelListingEntity) CollectionsKt.W(iT4, arrayList2);
                if (reelListingEntity5 == null || (data2 = reelListingEntity5.getData()) == null || (menuItemG = data2.g()) == null || (restaurantJ = data2.j()) == null) {
                    return;
                }
                if (xVar != null) {
                    xVar.i(menuItemG, restaurantJ, themeType);
                } else {
                    aVar3.i(menuItemG, restaurantJ, themeType);
                }
                w("click-item-decrement", data2, iT4, false, h(data2));
                return;
            }
            if (!(jVar instanceof in.swiggy.android.widget.animated.carousel.compose.kit.e)) {
                if (jVar instanceof in.swiggy.android.widget.animated.carousel.compose.kit.c) {
                    in.swiggy.android.widget.dynamic.widget.compose.factory.f fVar2 = (in.swiggy.android.widget.dynamic.widget.compose.factory.f) CollectionsKt.W(((in.swiggy.android.widget.animated.carousel.compose.kit.c) jVar).f68895a, arrayList);
                    if (fVar2 != null) {
                        fVar2.i();
                        return;
                    }
                    return;
                }
                if (jVar instanceof in.swiggy.android.widget.animated.carousel.compose.kit.i) {
                    SharedPreferences sharedPreferences = this.f68835l;
                    sharedPreferences.getClass();
                    if (Boolean.parseBoolean(sharedPreferences.getString("migration_to_imagekit_flag", "true"))) {
                        in.swiggy.android.widget.animated.carousel.compose.kit.i iVar = (in.swiggy.android.widget.animated.carousel.compose.kit.i) jVar;
                        Map map2 = iVar.f68904a;
                        Uri uri = Uri.parse(iVar.b);
                        uri.getClass();
                        in.swiggy.android.commonsFeature.utils.b.c(map2, uri, iVar.f68905c, this.f68835l, this.f68836m, this.n, iVar.f68906d);
                        return;
                    }
                    return;
                }
                if (!(jVar instanceof h)) {
                    p.j();
                    return;
                }
                h hVar = (h) jVar;
                String str7 = hVar.f68903d;
                String str8 = hVar.f68902c;
                String str9 = hVar.b;
                in.swiggy.android.commonsFeature.utils.b.b(hVar.f68901a, str9, str8, hVar.f68903d, this.n, "");
                in.swiggy.android.commonsFeature.utils.b.a(hVar.f68901a, str9, str8, str7, "");
                VideoCache.INSTANCE.removeResource(kotlin.text.x.t(str7, "f_webm,", "", false));
                return;
            }
            int i5 = ((in.swiggy.android.widget.animated.carousel.compose.kit.e) jVar).f68897a;
            ReelListingEntity reelListingEntity6 = (ReelListingEntity) CollectionsKt.W(t(i5), arrayList2);
            if (reelListingEntity6 == null || (data = reelListingEntity6.getData()) == null) {
                return;
            }
            w("click-swiggy-bites-menu", data, t(i5), false, i(data));
            String link = data.c().getLink();
            String str10 = link != null ? link : "";
            String str11 = this.f68828e;
            if (!StringsKt.T(str10)) {
                try {
                    k kVar = Result.b;
                    Uri uri2 = Uri.parse(str10);
                    Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
                    Set<String> queryParameterNames = uri2.getQueryParameterNames();
                    queryParameterNames.getClass();
                    for (String str12 : queryParameterNames) {
                        if (!Intrinsics.e(str12, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE)) {
                            builderClearQuery.appendQueryParameter(str12, uri2.getQueryParameter(str12));
                        }
                    }
                    builderClearQuery.appendQueryParameter(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str11);
                    failure = builderClearQuery.build().toString();
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (Result.a(failure) != null) {
                    failure = str10 + (StringsKt.L(str10, '?') ? '&' : '?') + "l0_source=" + str11;
                }
                str10 = (String) failure;
            }
            String str13 = str10;
            if (StringsKt.T(str13)) {
                return;
            }
            if (xVar != null) {
                in.swiggy.android.listingkit.interfaces.k.v(xVar, "deeplink", str13, null, 4);
            } else {
                this.f68834k.f69854a.a(new h1("deeplink", str13, new HashMap(), (ArrayList) this.f68830g.invoke(), this.f68829f, null, null, new AnimatedCarouselComposeViewModel$onMenuTap$1(0, this, b.class, "canAct", "canAct()Z", 0), 96));
            }
        }
    }

    public final boolean g() {
        if (this.x || !((Boolean) this.v.invoke()).booleanValue()) {
            return false;
        }
        x xVar = this.t;
        return xVar != null ? xVar.a() : true;
    }

    public final Map h(in.swiggy.android.tejas.commons.feature.reels.d dVar) {
        String requestId;
        Object next;
        RequestContextMetadata contextMetadata;
        Pair pair = new Pair("video_id", dVar.b());
        Pair pair2 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, this.f68828e);
        Iterator it = this.b.iterator();
        do {
            requestId = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ReelListingEntity) next).getData() != dVar);
        ReelListingEntity reelListingEntity = (ReelListingEntity) next;
        if (reelListingEntity != null && (contextMetadata = reelListingEntity.getContextMetadata()) != null) {
            requestId = contextMetadata.getRequestId();
        }
        if (requestId == null) {
            requestId = "";
        }
        return kotlin.collections.p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId));
    }

    public final LinkedHashMap i(in.swiggy.android.tejas.commons.feature.reels.d dVar) {
        return kotlin.collections.p0.k(h(dVar), kotlin.collections.p0.g(new Pair("veg_mode_state", p(dVar, "veg_mode_state")), new Pair("filter_applied", p(dVar, "filter_applied")), new Pair("filter_state", p(dVar, "filter_state"))));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        v();
        j0 j0VarL0 = CollectionsKt.L0(this.b);
        ArrayList arrayList = new ArrayList();
        Iterator it = j0VarL0.iterator();
        while (true) {
            d1 d1Var = (d1) it;
            if (!((Iterator) d1Var.f2116c).hasNext()) {
                break;
            }
            Object next = d1Var.next();
            if (((ReelListingEntity) ((IndexedValue) next).b).getData().g() != null) {
                arrayList.add(next);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            MenuItem menuItemG = ((ReelListingEntity) ((IndexedValue) obj).b).getData().g();
            if (hashSet.add(menuItemG != null ? menuItemG.mId : null)) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            c cVar = this.f68832i;
            if (!zHasNext) {
                j jVar = new j(this, 15);
                ((ICartService) cVar.get()).getCustomizationSheetDismissCallback().z(jVar);
                this.B = jVar;
                return;
            } else {
                IndexedValue indexedValue = (IndexedValue) it2.next();
                MenuItem menuItemG2 = ((ReelListingEntity) indexedValue.b).getData().g();
                if (menuItemG2 != null) {
                    this.r.b(((ICartService) cVar.get()).subscribeMenuItemChanged(menuItemG2.mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.tejas.payment.manager.b(new a(0, this, indexedValue), 9), new in.swiggy.android.perfkit.perfprofiling.network.a(29, new in.swiggy.android.viewmodels.g(4))));
                }
            }
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String requestSource;
        Map map;
        String string;
        Object obj;
        Map<String, String> metaData;
        Object obj2;
        String context;
        Object failure;
        if (g()) {
            ArrayList arrayListS = CollectionsKt.S(this.f68826c);
            String str = null;
            boolean z = false;
            if (!arrayListS.isEmpty()) {
                Iterator it = arrayListS.iterator();
                while (it.hasNext()) {
                    AnalyticsData analytics = ((in.swiggy.android.widget.dynamic.widget.compose.factory.f) it.next()).f71195a.getAnalytics();
                    if (Intrinsics.e(analytics != null ? analytics.getImpressionObjectName() : null, "impression-meal-item")) {
                        z = true;
                        break;
                    }
                }
            }
            if ((z || !this.b.isEmpty()) && !this.A) {
                this.A = true;
                AnimatedCarouselCardEntity animatedCarouselCardEntity = this.f68825a;
                int i2 = this.f68827d;
                in.swiggy.android.analytics.interfaces.a aVar = this.f68833j;
                String str2 = this.f68828e;
                if (!z) {
                    String widgetId = animatedCarouselCardEntity.getWidgetId();
                    int i3 = i2 + 1;
                    RequestContextMetadata contextMetadata = animatedCarouselCardEntity.getContextMetadata();
                    if (contextMetadata == null || (requestSource = contextMetadata.getRequestSource()) == null) {
                        requestSource = "-";
                    }
                    aVar.a(aVar.s(str2, "impression-carousal-animation-widget", widgetId, i3, requestSource, o()));
                    return;
                }
                int i4 = i2 + 1;
                AnalyticsData analyticsData = animatedCarouselCardEntity.getAnalyticsData();
                if (analyticsData == null || (context = analyticsData.getContext()) == null) {
                    map = null;
                } else {
                    try {
                        k kVar = Result.b;
                        failure = (Map) in.swiggy.android.tejas.commons.utils.a.c().a(context, Map.class);
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    map = (Map) failure;
                }
                if (map == null || (obj2 = map.get("category_name")) == null || (string = obj2.toString()) == null) {
                    string = (map == null || (obj = map.get("collection_id")) == null) ? null : obj.toString();
                    if (string == null) {
                        string = "";
                    }
                }
                in.swiggy.android.commons.utils.gson.c cVarC = in.swiggy.android.tejas.commons.utils.a.c();
                RequestContextMetadata contextMetadata2 = animatedCarouselCardEntity.getContextMetadata();
                if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
                    str = metaData.get("collection_id");
                }
                if (str == null) {
                    str = "";
                }
                String strC = cVarC.c(kotlin.collections.p0.g(new Pair("collection_id", str), new Pair("category_name", string)));
                strC.getClass();
                LinkedHashMap linkedHashMapO = o();
                String strP = androidx.camera.core.impl.utils.executor.i.p(MealCollectionType.IMMERSIVE_INLINE);
                aVar.a(aVar.s(str2, "impression-meal-widget", "", i4, strC, kotlin.collections.p0.k(linkedHashMapO, kotlin.collections.p0.g(new Pair("meal_card_type", strP != null ? strP : ""), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i4)), new Pair("vposw", String.valueOf(i4))))));
            }
        }
    }

    public final LinkedHashMap o() {
        String requestId;
        Map<String, String> extraData;
        String str;
        String str2;
        String str3;
        Map<String, String> extraData2;
        AnimatedCarouselCardEntity animatedCarouselCardEntity = this.f68825a;
        RequestContextMetadata contextMetadata = animatedCarouselCardEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            AnalyticsData analyticsData = animatedCarouselCardEntity.getAnalyticsData();
            requestId = (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            if (requestId == null) {
                requestId = "-";
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsData2 = animatedCarouselCardEntity.getAnalyticsData();
        if (analyticsData2 != null && (extraData2 = analyticsData2.getExtraData()) != null) {
            linkedHashMap.putAll(extraData2);
        }
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, animatedCarouselCardEntity.getWidgetId());
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
        HashMap map = this.f68829f;
        if (map == null || (str = (String) map.get("filter_state")) == null) {
            str = "0";
        }
        linkedHashMap.put("filter_state", str);
        if (map == null || (str2 = (String) map.get("filter_applied")) == null) {
            str2 = "null";
        }
        linkedHashMap.put("filter_applied", str2);
        if (map == null || (str3 = (String) map.get("veg_mode_state")) == null) {
            str3 = "VEG_MODE_TYPE_INVALID";
        }
        linkedHashMap.put("veg_mode_state", str3);
        return linkedHashMap;
    }

    public final String p(in.swiggy.android.tejas.commons.feature.reels.d dVar, String str) {
        String str2;
        Object next;
        RequestContextMetadata contextMetadata;
        Map<String, String> metaData;
        Iterator it = this.b.iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ReelListingEntity) next).getData() != dVar);
        ReelListingEntity reelListingEntity = (ReelListingEntity) next;
        if (reelListingEntity != null && (contextMetadata = reelListingEntity.getContextMetadata()) != null && (metaData = contextMetadata.getMetaData()) != null) {
            str2 = metaData.get(str);
        }
        return str2 == null ? "" : str2;
    }

    public final void s(in.swiggy.android.tejas.commons.feature.reels.d dVar, int i2) {
        Restaurant restaurantJ;
        String requestId;
        Map<String, String> metaData;
        if (g() && (restaurantJ = dVar.j()) != null) {
            ReelListingEntity reelListingEntity = (ReelListingEntity) CollectionsKt.W(i2, this.b);
            RequestContextMetadata contextMetadata = reelListingEntity != null ? reelListingEntity.getContextMetadata() : null;
            MapBuilder mapBuilder = new MapBuilder();
            if (contextMetadata != null && (metaData = contextMetadata.getMetaData()) != null) {
                mapBuilder.putAll(metaData);
            }
            if (contextMetadata != null && (requestId = contextMetadata.getRequestId()) != null) {
                mapBuilder.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
            }
            this.f68833j.k(in.swiggy.android.listingkit.providers.a.b(restaurantJ, null, this.f68828e, "dish_view", Integer.valueOf(i2), mapBuilder.b(), null, null, 192));
        }
    }

    public final int t(int i2) {
        int i3 = -1;
        if (i2 >= 0) {
            int i4 = 0;
            while (true) {
                ArrayList arrayList = this.f68826c;
                if (CollectionsKt.W(i4, arrayList) == null && i4 < arrayList.size()) {
                    i3++;
                }
                if (i4 == i2) {
                    break;
                }
                i4++;
            }
        }
        return i3;
    }

    public final void v() {
        int iC0;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) this.f68832i.get()).getCart();
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ReelListingEntity reelListingEntity = (ReelListingEntity) obj;
            String strX = x(reelListingEntity, i2);
            MenuItem menuItemG = reelListingEntity.getData().g();
            if (menuItemG != null) {
                cart.getClass();
                iC0 = cart.c0(menuItemG);
            } else {
                iC0 = 0;
            }
            arrayList2.add(new Pair(strX, Integer.valueOf(iC0)));
            i2 = i3;
        }
        this.p.k(kotlin.collections.p0.n(arrayList2));
    }

    public final void w(String str, in.swiggy.android.tejas.commons.feature.reels.d dVar, int i2, boolean z, Map map) {
        Restaurant restaurantJ = dVar.j();
        String str2 = restaurantJ != null ? restaurantJ.mId : null;
        if (str2 == null) {
            str2 = "";
        }
        MenuItem menuItemG = dVar.g();
        String str3 = menuItemG != null ? menuItemG.mId : null;
        in.swiggy.android.analytics.gtm.c cVarS = this.f68833j.s(this.f68828e, str, w.m(str2, "~", str3 != null ? str3 : ""), i2, "-", map);
        in.swiggy.android.analytics.interfaces.a aVar = this.f68833j;
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }
}
