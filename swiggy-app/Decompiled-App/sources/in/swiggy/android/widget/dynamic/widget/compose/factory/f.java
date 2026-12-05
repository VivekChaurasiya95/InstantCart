package in.swiggy.android.widget.dynamic.widget.compose.factory;

import android.net.Uri;
import androidx.camera.camera2.internal.l;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.android.dw.renderer.view.utils.analytics.n;
import com.swiggy.android.dw.renderer.view.utils.analytics.p;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.c6;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dynamicwidget.common.DynamicWidgetAnalyticsData;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends o implements r, in.swiggy.android.listingkit.interfaces.c {
    public final List A;
    public final List B;
    public final in.swiggy.android.dynamicwidget.common.a C;
    public final Map D;
    public final com.google.android.exoplayer2.util.r E;
    public final SystemTheme F;
    public final String G;
    public final String H;
    public final String I;
    public final String J;
    public final String K;
    public final String L;
    public final String M;
    public final int N;
    public final String O;
    public boolean P;
    public final String Q;
    public final String R;
    public final String S;
    public boolean T;
    public final Lazy U;
    public final q0 V;
    public Function1 W;
    public final Lazy X;
    public final q0 Y;
    public final e0 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DynamicCreativeConfig f71195a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f71196c;
    public final boolean c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a f71197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f71198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f71199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f71200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f71201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f71202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f71203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f71204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f71205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f71206m;
    public final String n;
    public final String o;
    public final BusinessLine p;
    public final int q;
    public final int r;
    public final Map s;
    public final GridItemOrdering t;
    public final Function0 u;
    public final in.swiggy.android.analytics.interfaces.a v;
    public final b2 w;
    public final in.swiggy.android.cappingsdk.b x;
    public final a y;
    public final b z;

    /* JADX WARN: Code duplicated, block: B:121:0x02d6  */
    public f(DynamicCreativeConfig dynamicCreativeConfig, dagger.a aVar, dagger.a aVar2, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar3, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar4, IFeatureFlags iFeatureFlags, String str, String str2, String str3, int i2, int i3, in.swiggy.android.analytics.newrelic.b bVar, String str4, String str5, String str6, BusinessLine businessLine, int i4, int i5, Map map, GridItemOrdering gridItemOrdering, boolean z, Function0 function0, in.swiggy.android.analytics.interfaces.a aVar5, in.swiggy.android.widget.griddishfirst.view.di.a aVar6, in.swiggy.android.widget.griddishfirst.view.di.a aVar7, b2 b2Var, in.swiggy.android.cappingsdk.b bVar2, a aVar8, b bVar3, List list, List list2, Map map2, com.google.android.exoplayer2.util.r rVar, SystemTheme systemTheme, int i6, int i7) {
        String screenName;
        String clickObjectName;
        String strM;
        String link;
        String link2;
        String impressionObjectName;
        boolean z2;
        String context;
        String context2;
        String value;
        String host;
        String attributionContext;
        String screenName2;
        List list3 = (i6 & 1073741824) != 0 ? EmptyList.f87280a : list;
        List list4 = (i6 & Integer.MIN_VALUE) != 0 ? EmptyList.f87280a : list2;
        in.swiggy.android.dynamicwidget.common.a aVar9 = in.swiggy.android.dynamicwidget.common.a.f47576c;
        final int i8 = 2;
        Map mapC = (i7 & 2) != 0 ? p0.c() : map2;
        dynamicCreativeConfig.getClass();
        aVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        iFeatureFlags.getClass();
        str.getClass();
        str2.getClass();
        bVar.getClass();
        str4.getClass();
        businessLine.getClass();
        aVar5.getClass();
        b2Var.getClass();
        bVar2.getClass();
        aVar8.getClass();
        bVar3.getClass();
        list3.getClass();
        list4.getClass();
        mapC.getClass();
        systemTheme.getClass();
        this.f71195a = dynamicCreativeConfig;
        this.b = aVar;
        this.f71196c = aVar2;
        this.f71197d = aVar3;
        this.f71198e = aVar4;
        this.f71199f = iFeatureFlags;
        this.f71200g = str;
        this.f71201h = str2;
        String str7 = str3;
        this.f71202i = str7;
        this.f71203j = i2;
        this.f71204k = i3;
        this.f71205l = bVar;
        this.f71206m = str4;
        this.n = str5;
        this.o = str6;
        this.p = businessLine;
        this.q = i4;
        this.r = i5;
        this.s = map;
        this.t = gridItemOrdering;
        this.u = function0;
        this.v = aVar5;
        this.w = b2Var;
        this.x = bVar2;
        this.y = aVar8;
        this.z = bVar3;
        this.A = list3;
        this.B = list4;
        this.C = aVar9;
        this.D = mapC;
        this.E = rVar;
        this.F = systemTheme;
        AnalyticsData analytics = dynamicCreativeConfig.getAnalytics();
        if (com.google.android.play.core.appupdate.b.t0((analytics == null || (screenName2 = analytics.getScreenName()) == null) ? "" : screenName2)) {
            screenName = str2;
        } else {
            AnalyticsData analytics2 = dynamicCreativeConfig.getAnalytics();
            if (analytics2 == null || (screenName = analytics2.getScreenName()) == null) {
                screenName = "";
            }
        }
        this.G = screenName;
        if (dynamicCreativeConfig.isManualAds()) {
            clickObjectName = "click-image-card-item-ad";
        } else {
            AnalyticsData analytics3 = dynamicCreativeConfig.getAnalytics();
            if (analytics3 == null || (clickObjectName = analytics3.getClickObjectName()) == null) {
                clickObjectName = "click-image-card-item";
            }
        }
        this.H = clickObjectName;
        AnalyticsData analytics4 = dynamicCreativeConfig.getAnalytics();
        if (analytics4 == null || (strM = analytics4.getValue()) == null) {
            DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
            dynamicWidgetConfig.getClass();
            m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
            a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
            strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var != null ? a1Var.f25993d : null);
            if (strM == null) {
                strM = "";
            }
        }
        this.I = strM;
        AnalyticsData analytics5 = dynamicCreativeConfig.getAnalytics();
        String context3 = (analytics5 == null || (context3 = analytics5.getContext()) == null) ? str : context3;
        CTA cta = dynamicCreativeConfig.getCta();
        cta.getClass();
        char c2 = 1;
        char c3 = 1;
        final int i9 = 0;
        this.J = context3.concat(((str2.equals("explore") || str2.equals("presearch")) && (((link = cta.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = cta.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) ? "$".concat(str4) : "");
        AnalyticsData analytics6 = dynamicCreativeConfig.getAnalytics();
        this.K = (analytics6 == null || (attributionContext = analytics6.getAttributionContext()) == null) ? "image_card" : attributionContext;
        this.L = b0.H(dynamicCreativeConfig.getDynamicWidgetConfig());
        String link3 = dynamicCreativeConfig.getCta().getLink();
        Uri uri = Uri.parse(link3 != null ? link3 : "");
        this.M = (uri == null || (host = uri.getHost()) == null || !com.bumptech.glide.d.d0(uri.getQueryParameter("query")) || com.bumptech.glide.d.a0(host) || !(host.equals("explore") || host.equals("search"))) ? null : uri.getQueryParameter("query");
        this.N = i3;
        this.O = "collection";
        if (dynamicCreativeConfig.isManualAds()) {
            impressionObjectName = "impression-image-card-item-ad";
        } else {
            AnalyticsData analytics7 = dynamicCreativeConfig.getAnalytics();
            if (analytics7 == null || (impressionObjectName = analytics7.getImpressionObjectName()) == null) {
                impressionObjectName = "impression-image-card-item";
            }
        }
        this.Q = impressionObjectName;
        AnalyticsData analytics8 = dynamicCreativeConfig.getAnalytics();
        this.R = (analytics8 == null || (value = analytics8.getValue()) == null) ? b0.H(dynamicCreativeConfig.getDynamicWidgetConfig()) : value;
        AnalyticsData analytics9 = dynamicCreativeConfig.getAnalytics();
        this.S = (analytics9 == null || (context2 = analytics9.getContext()) == null) ? str7 : context2;
        final char c4 = c3 == true ? 1 : 0;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.dynamic.widget.compose.factory.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (c4) {
                    case 0:
                        f fVar = this.b;
                        DynamicCreativeConfig dynamicCreativeConfig2 = fVar.f71195a;
                        DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig2.getDynamicWidgetConfig();
                        Object obj = fVar.b.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar = (in.swiggy.android.dynamicwidget.common.d) obj;
                        DynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1 dynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1 = new DynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1(1, fVar, f.class, "handleDWClick", "handleDWClick(Ljava/lang/String;)V", 0);
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar10 = fVar.f71197d;
                        in.swiggy.android.analytics.newrelic.b bVar4 = fVar.f71205l;
                        q0 q0Var = fVar.V;
                        String str8 = fVar.G;
                        String str9 = fVar.f71200g;
                        String str10 = fVar.n;
                        String str11 = fVar.o;
                        String str12 = fVar.f71202i;
                        int i10 = fVar.f71204k;
                        DynamicWidgetConfig dynamicWidgetConfig3 = dynamicCreativeConfig2.getDynamicWidgetConfig();
                        dynamicWidgetConfig3.getClass();
                        m1 m1Var2 = dynamicWidgetConfig3.getTemplatingConfig().get("bannerId");
                        a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
                        String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
                        if (strM2 == null) {
                            strM2 = "";
                        }
                        DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData = new DynamicWidgetAnalyticsData(i10, str8, str9, strM2, str12, str10, str11, fVar.C.a(dynamicCreativeConfig2), null);
                        in.swiggy.android.analytics.interfaces.a aVar11 = fVar.v;
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar12 = fVar.f71198e;
                        Object obj2 = fVar.f71196c.get();
                        obj2.getClass();
                        return new i(dynamicWidgetConfig2, dVar, (in.swiggy.android.dynamicwidget.common.b) obj2, aVar12, q0Var, aVar11, dynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1, aVar10, dynamicWidgetAnalyticsData, bVar4, fVar.f71199f, fVar.A, fVar.B, fVar.y, fVar.E, fVar.F, 16384);
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar13 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        f fVar2 = this.b;
                        String str13 = fVar2.n;
                        String str14 = fVar2.f71200g;
                        AnalyticsData analytics10 = fVar2.f71195a.getAnalytics();
                        Map<String, String> extraData = analytics10 != null ? analytics10.getExtraData() : null;
                        aVar13.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str13, str14, extraData);
                }
            }
        });
        this.V = kotlinx.coroutines.flow.i.a(n.f25807a);
        this.W = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(17);
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.dynamic.widget.compose.factory.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        f fVar = this.b;
                        DynamicCreativeConfig dynamicCreativeConfig2 = fVar.f71195a;
                        DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig2.getDynamicWidgetConfig();
                        Object obj = fVar.b.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar = (in.swiggy.android.dynamicwidget.common.d) obj;
                        DynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1 dynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1 = new DynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1(1, fVar, f.class, "handleDWClick", "handleDWClick(Ljava/lang/String;)V", 0);
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar10 = fVar.f71197d;
                        in.swiggy.android.analytics.newrelic.b bVar4 = fVar.f71205l;
                        q0 q0Var = fVar.V;
                        String str8 = fVar.G;
                        String str9 = fVar.f71200g;
                        String str10 = fVar.n;
                        String str11 = fVar.o;
                        String str12 = fVar.f71202i;
                        int i10 = fVar.f71204k;
                        DynamicWidgetConfig dynamicWidgetConfig3 = dynamicCreativeConfig2.getDynamicWidgetConfig();
                        dynamicWidgetConfig3.getClass();
                        m1 m1Var2 = dynamicWidgetConfig3.getTemplatingConfig().get("bannerId");
                        a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
                        String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
                        if (strM2 == null) {
                            strM2 = "";
                        }
                        DynamicWidgetAnalyticsData dynamicWidgetAnalyticsData = new DynamicWidgetAnalyticsData(i10, str8, str9, strM2, str12, str10, str11, fVar.C.a(dynamicCreativeConfig2), null);
                        in.swiggy.android.analytics.interfaces.a aVar11 = fVar.v;
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar12 = fVar.f71198e;
                        Object obj2 = fVar.f71196c.get();
                        obj2.getClass();
                        return new i(dynamicWidgetConfig2, dVar, (in.swiggy.android.dynamicwidget.common.b) obj2, aVar12, q0Var, aVar11, dynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1, aVar10, dynamicWidgetAnalyticsData, bVar4, fVar.f71199f, fVar.A, fVar.B, fVar.y, fVar.E, fVar.F, 16384);
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar13 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        f fVar2 = this.b;
                        String str13 = fVar2.n;
                        String str14 = fVar2.f71200g;
                        AnalyticsData analytics10 = fVar2.f71195a.getAnalytics();
                        Map<String, String> extraData = analytics10 != null ? analytics10.getExtraData() : null;
                        aVar13.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str13, str14, extraData);
                }
            }
        });
        String strD = w.D("dynamic-widget", strM, str);
        MutableLiveData mutableLiveData = o().p;
        Map<String, m1> templatingConfig = o().f71220a.getTemplatingConfig();
        Function1 function1 = new Function1(this) { // from class: in.swiggy.android.widget.dynamic.widget.compose.factory.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = i9;
                f fVar = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.widget.dynamic.widget.compose.c cVar = (in.swiggy.android.widget.dynamic.widget.compose.c) obj;
                        cVar.getClass();
                        return fVar.o().c(cVar);
                    case 1:
                        d0 d0Var = (d0) obj;
                        d0Var.getClass();
                        fVar.o().e(d0Var);
                        return Unit.f87273a;
                    case 2:
                        com.swiggy.android.dw.renderer.compose.g gVar = (com.swiggy.android.dw.renderer.compose.g) obj;
                        gVar.getClass();
                        fVar.W.invoke(gVar);
                        return Unit.f87273a;
                    default:
                        q0 q0Var = fVar.V;
                        Object obj2 = ((Boolean) obj).booleanValue() ? com.swiggy.android.dw.renderer.view.utils.analytics.o.f25808a : p.f25809a;
                        if (!Intrinsics.e(q0Var.getValue(), obj2)) {
                            q0Var.getClass();
                            q0Var.l(null, obj2);
                        }
                        return Unit.f87273a;
                }
            }
        };
        final char c5 = c2 == true ? 1 : 0;
        final int i10 = 3;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.dynamic.widget.compose.kit.e(strD, mutableLiveData, function1, templatingConfig, new Function1(this) { // from class: in.swiggy.android.widget.dynamic.widget.compose.factory.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i11 = c5;
                f fVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.widget.dynamic.widget.compose.c cVar = (in.swiggy.android.widget.dynamic.widget.compose.c) obj;
                        cVar.getClass();
                        return fVar.o().c(cVar);
                    case 1:
                        d0 d0Var = (d0) obj;
                        d0Var.getClass();
                        fVar.o().e(d0Var);
                        return Unit.f87273a;
                    case 2:
                        com.swiggy.android.dw.renderer.compose.g gVar = (com.swiggy.android.dw.renderer.compose.g) obj;
                        gVar.getClass();
                        fVar.W.invoke(gVar);
                        return Unit.f87273a;
                    default:
                        q0 q0Var = fVar.V;
                        Object obj2 = ((Boolean) obj).booleanValue() ? com.swiggy.android.dw.renderer.view.utils.analytics.o.f25808a : p.f25809a;
                        if (!Intrinsics.e(q0Var.getValue(), obj2)) {
                            q0Var.getClass();
                            q0Var.l(null, obj2);
                        }
                        return Unit.f87273a;
                }
            }
        }, aVar6, aVar7, new Function1(this) { // from class: in.swiggy.android.widget.dynamic.widget.compose.factory.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i11 = i8;
                f fVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.widget.dynamic.widget.compose.c cVar = (in.swiggy.android.widget.dynamic.widget.compose.c) obj;
                        cVar.getClass();
                        return fVar.o().c(cVar);
                    case 1:
                        d0 d0Var = (d0) obj;
                        d0Var.getClass();
                        fVar.o().e(d0Var);
                        return Unit.f87273a;
                    case 2:
                        com.swiggy.android.dw.renderer.compose.g gVar = (com.swiggy.android.dw.renderer.compose.g) obj;
                        gVar.getClass();
                        fVar.W.invoke(gVar);
                        return Unit.f87273a;
                    default:
                        q0 q0Var = fVar.V;
                        Object obj2 = ((Boolean) obj).booleanValue() ? com.swiggy.android.dw.renderer.view.utils.analytics.o.f25808a : p.f25809a;
                        if (!Intrinsics.e(q0Var.getValue(), obj2)) {
                            q0Var.getClass();
                            q0Var.l(null, obj2);
                        }
                        return Unit.f87273a;
                }
            }
        }, new Function1(this) { // from class: in.swiggy.android.widget.dynamic.widget.compose.factory.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i11 = i10;
                f fVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.widget.dynamic.widget.compose.c cVar = (in.swiggy.android.widget.dynamic.widget.compose.c) obj;
                        cVar.getClass();
                        return fVar.o().c(cVar);
                    case 1:
                        d0 d0Var = (d0) obj;
                        d0Var.getClass();
                        fVar.o().e(d0Var);
                        return Unit.f87273a;
                    case 2:
                        com.swiggy.android.dw.renderer.compose.g gVar = (com.swiggy.android.dw.renderer.compose.g) obj;
                        gVar.getClass();
                        fVar.W.invoke(gVar);
                        return Unit.f87273a;
                    default:
                        q0 q0Var = fVar.V;
                        Object obj2 = ((Boolean) obj).booleanValue() ? com.swiggy.android.dw.renderer.view.utils.analytics.o.f25808a : p.f25809a;
                        if (!Intrinsics.e(q0Var.getValue(), obj2)) {
                            q0Var.getClass();
                            q0Var.l(null, obj2);
                        }
                        return Unit.f87273a;
                }
            }
        }));
        this.Y = q0VarA;
        this.Z = kotlinx.coroutines.flow.i.d(q0VarA);
        if (z) {
            AnalyticsData analytics10 = dynamicCreativeConfig.getAnalytics();
            if (analytics10 != null && (context = analytics10.getContext()) != null) {
                str7 = context;
            }
            z2 = StringsKt.K(str7, "adTrackingId", false);
        }
        this.c0 = z2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.S;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.K;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.H;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.I;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return this.M;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.P;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.R;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.Q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.O;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.N);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        i iVarO = o();
        com.swiggy.android.dw.state.a aVar = iVarO.r;
        if (aVar != null) {
            aVar.a();
        }
        iVarO.r = null;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.Z;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (bVar instanceof in.swiggy.android.widget.dynamic.widget.compose.kit.d) {
            i();
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void f(e2 e2Var) {
        q0 q0Var = this.Y;
        Object value = q0Var.getValue();
        in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar = value instanceof in.swiggy.android.widget.dynamic.widget.compose.kit.e ? (in.swiggy.android.widget.dynamic.widget.compose.kit.e) value : null;
        if (eVar == null || Intrinsics.e(eVar.f71250i, e2Var)) {
            return;
        }
        String str = eVar.f71244c;
        LiveData liveData = eVar.f71245d;
        Function1 function1 = eVar.f71246e;
        Map map = eVar.f71247f;
        Function1 function2 = eVar.f71248g;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = eVar.f71249h;
        Function1 function3 = eVar.f71251j;
        Function1 function4 = eVar.f71252k;
        str.getClass();
        liveData.getClass();
        function1.getClass();
        map.getClass();
        function2.getClass();
        aVar.getClass();
        in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar2 = new in.swiggy.android.widget.dynamic.widget.compose.kit.e(str, liveData, function1, map, function2, aVar, e2Var, function3, function4);
        q0Var.getClass();
        q0Var.l(null, eVar2);
    }

    public final void g(HashMap map) {
        List<String> requestContext;
        CtaMetaInfo meta = this.f71195a.getCta().getMeta();
        if (meta == null || (requestContext = meta.getRequestContext()) == null) {
            return;
        }
        if (requestContext.isEmpty()) {
            requestContext = null;
        }
        if (requestContext != null) {
            map.put("restaurant_request_context", new ArrayList(requestContext));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
        this.T = z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f71204k);
    }

    public final Map h(Map map) {
        String str;
        String str2;
        LinkedHashMap linkedHashMapS = p0.s((Map) this.U.getF87262a());
        linkedHashMapS.putAll(this.D);
        if (map != null) {
            linkedHashMapS.putAll(map);
        }
        linkedHashMapS.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(this.f71203j + 1))));
        GridItemOrdering gridItemOrdering = this.t;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        GridItemOrdering gridItemOrdering2 = gridItemOrdering;
        BusinessLine businessLine = this.p;
        businessLine.getClass();
        gridItemOrdering2.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapS, this.s, businessLine, this.f71204k, this.q, this.r, gridItemOrdering2, this.u);
        Map map2 = this.s;
        if (map2 == null || (str = (String) map2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)) == null || (str2 = (String) map2.get("vposw")) == null) {
            return linkedHashMapS;
        }
        linkedHashMapS.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, str);
        linkedHashMapS.put("vposw", str2);
        return linkedHashMapS;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0199  */
    public final void i() {
        String link;
        String link2;
        String strM;
        ArrayList arrayList;
        c6 c6Var;
        String pixelClickUrl;
        Map mapH = h(null);
        String str = this.o;
        if (str != null) {
            mapH.putAll(o0.b(new Pair("order_id", str)));
        }
        Z0(mapH);
        DynamicCreativeConfig dynamicCreativeConfig = this.f71195a;
        ThirdPartyAdsTracker thirdPartyAdsTracker = dynamicCreativeConfig.getThirdPartyAdsTracker();
        if (thirdPartyAdsTracker != null && (pixelClickUrl = thirdPartyAdsTracker.getPixelClickUrl()) != null) {
            String str2 = o().f71226h.f47569c;
            b bVar = this.z;
            bVar.getClass();
            if (!StringsKt.T(pixelClickUrl)) {
                bVar.b(pixelClickUrl, str2, this.G, false, "third_party_tracker_click");
            }
        }
        String str3 = this.f71200g;
        in.swiggy.android.listingkit.interfaces.c.d0(this, str3, null, mapH, 6);
        String str4 = this.G;
        boolean zE = Intrinsics.e(str4, "ux4-home-page");
        int i2 = this.f71203j;
        if (zE) {
            i2++;
        }
        String link3 = dynamicCreativeConfig.getCta().getLink();
        CTA cta = dynamicCreativeConfig.getCta();
        str4.getClass();
        cta.getClass();
        String str5 = "&";
        if ((str4.equals("explore") || str4.equals("presearch")) && (((link = cta.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = cta.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
            if (link3 != null && !StringsKt.K(link3, "?", false)) {
                str5 = "?";
            }
            strM = w.m(l.o(link3, str5), "randomTrackingId=", this.f71206m);
        } else {
            strM = dynamicCreativeConfig.getCta().getLink();
            if (strM == null) {
                strM = "";
            }
            if (StringsKt.K(strM, "SWIGGY_ONE", false)) {
                String strConcat = strM.concat(StringsKt.K(strM, "?", false) ? "&" : "?");
                DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
                dynamicWidgetConfig.getClass();
                m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
                a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
                String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var != null ? a1Var.f25993d : null);
                if (strM2 == null) {
                    strM2 = "";
                }
                strM = com.airbnb.lottie.compose.a.n(strConcat, "source_widget_type=", str3, "&source_banner_id=", strM2);
            }
        }
        String type = dynamicCreativeConfig.getCta().getType();
        String strK = in.swiggy.android.widget.grid.rxcards.view.di.b.K(i2, this.f71204k + 1, strM);
        HashMap mapE = p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.TRUE));
        g(mapE);
        BusinessLine businessLine = this.p;
        businessLine.getClass();
        if (businessLine == BusinessLine.Instamart) {
            HashMap map = new HashMap();
            map.putAll(mapH);
            map.put("screenName", str4);
            ArrayList arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
            map.remove("storeId");
            arrayListX.add(map);
            arrayList = arrayListX;
        } else {
            arrayList = null;
        }
        this.w.f69854a.a(new h1(type, strK, mapE, arrayList, null, null, null, null, 240));
        String type2 = dynamicCreativeConfig.getCta().getType();
        String link4 = dynamicCreativeConfig.getCta().getLink();
        if (n0.C("deeplink", o6.o(type2))) {
            if (link4 == null) {
                link4 = "";
            }
            if (!StringsKt.K(link4, in.swiggy.android.widget.commons.d.MENU_DEEPLINK_PREFIX, false)) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = type2.toLowerCase(locale);
                lowerCase.getClass();
                lowerCase.equals("menu");
            }
        } else {
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String lowerCase2 = type2.toLowerCase(locale2);
            lowerCase2.getClass();
            lowerCase2.equals("menu");
        }
        CappingMode cappingMode = CappingMode.CLICK;
        DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig.getDynamicWidgetConfig();
        dynamicWidgetConfig2.getClass();
        m1 m1Var2 = dynamicWidgetConfig2.getTemplatingConfig().get("bannerId");
        a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
        String strM3 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
        if (strM3 == null) {
            strM3 = "";
        }
        DynamicWidgetConfig dynamicWidgetConfig3 = dynamicCreativeConfig.getDynamicWidgetConfig();
        dynamicWidgetConfig3.getClass();
        m1 m1Var3 = dynamicWidgetConfig3.getTemplatingConfig().get("bannerEntityType");
        a1 a1Var3 = m1Var3 instanceof a1 ? (a1) m1Var3 : null;
        String strM4 = (a1Var3 == null || (c6Var = a1Var3.f25993d) == null) ? null : in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
        this.x.c(cappingMode, new in.swiggy.android.cappingsdk.a(strM3, strM4 != null ? strM4 : "", dynamicCreativeConfig.getFrequencyCapping(), false));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.G;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.P = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.v;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        if (!this.P || this.c0 || this.T) {
            String str = this.Q;
            if (str == null) {
                str = "";
            }
            if (StringsKt.T(str)) {
                return;
            }
            Map mapH = h(map);
            String str2 = this.R;
            if (str2 == null) {
                str2 = "-";
            }
            this.v.a(this.v.s(this.G, this.Q, str2, this.f71204k + 1, this.S, mapH));
            this.P = true;
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String pixelSeenImpressionUrl;
        m((Map) this.U.getF87262a());
        DynamicCreativeConfig dynamicCreativeConfig = this.f71195a;
        ThirdPartyAdsTracker thirdPartyAdsTracker = dynamicCreativeConfig.getThirdPartyAdsTracker();
        if (thirdPartyAdsTracker == null || (pixelSeenImpressionUrl = thirdPartyAdsTracker.getPixelSeenImpressionUrl()) == null) {
            return;
        }
        DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
        dynamicWidgetConfig.getClass();
        m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
        a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
        String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var != null ? a1Var.f25993d : null);
        if (strM == null) {
            strM = "";
        }
        String str = strM;
        b bVar = this.z;
        bVar.getClass();
        if (StringsKt.T(pixelSeenImpressionUrl)) {
            return;
        }
        bVar.b(pixelSeenImpressionUrl, str, this.G, true, "third_party_tracker_impression");
    }

    public final i o() {
        return (i) this.X.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.J;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.L;
    }
}
