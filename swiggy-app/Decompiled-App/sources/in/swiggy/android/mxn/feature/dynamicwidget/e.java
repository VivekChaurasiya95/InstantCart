package in.swiggy.android.mxn.feature.dynamicwidget;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.util.r;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.renderer.view.utils.analytics.n;
import com.swiggy.android.dw.renderer.view.utils.analytics.o;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.android.dw.schema.properties.q2;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.w2;
import com.swiggy.android.dw.schema.properties.x2;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.interfaces.u;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mxn.grid.viewmodels.p;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b implements u {
    public final Map A;
    public in.swiggy.android.listingkit.utils.h A0;
    public WeakReference A1;
    public final GridItemOrdering B;
    public final Function0 C;
    public h C0;
    public Function1 C1;
    public final boolean D;
    public final in.swiggy.android.dynamicwidget.common.a E;
    public final List F;
    public final List G;
    public final r H;
    public final SystemTheme I;
    public final String J;
    public final String K;
    public final String L;
    public final int M;
    public final String N;
    public final String O;
    public final boolean P;
    public final Lazy Q;
    public final q0 R;
    public boolean S;
    public boolean T;
    public final a T1;
    public int U;
    public final ObservableBoolean U1;
    public dagger.a V;
    public boolean V1;
    public dagger.a W;
    public final Lazy W1;
    public in.swiggy.android.commonsui.utils.dls.i X;
    public final Lazy X1;
    public k Y;
    public in.swiggy.android.tejas.feature.dynamicwidget.network.a Z;
    public in.swiggy.android.cappingsdk.b c0;
    public in.swiggy.android.mxn.feature.dynamicwidget.utils.b c1;
    public io.reactivex.processors.b e1;
    public in.swiggy.android.mxn_common.helpers.d g1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DynamicCreativeConfig f58776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f58777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f58778m;
    public final String n;
    public final String o;
    public final in.swiggy.android.analytics.interfaces.a p;
    public in.swiggy.android.analytics.newrelic.b p0;
    public in.swiggy.android.mxn.feature.dynamicwidget.utils.c p1;
    public final kotlin.jvm.functions.d q;
    public final String r;
    public final int s;
    public final int t;
    public final String u;
    public final String v;
    public final String w;
    public final BusinessLine x;
    public in.swiggy.android.mxn.feature.dynamicwidget.utils.a x1;
    public final int y;
    public IFeatureFlags y1;
    public final int z;

    /* JADX WARN: Code duplicated, block: B:124:0x0235  */
    /* JADX WARN: Code duplicated, block: B:126:0x023b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0256  */
    /* JADX WARN: Code duplicated, block: B:130:0x0259  */
    /* JADX WARN: Code duplicated, block: B:132:0x025c  */
    /* JADX WARN: Code duplicated, block: B:133:0x025f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0266  */
    /* JADX WARN: Code duplicated, block: B:139:0x0274  */
    /* JADX WARN: Code duplicated, block: B:142:0x027c  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02be  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:164:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:171:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:173:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:175:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:178:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:179:0x02f4  */
    /* JADX WARN: Illegal instructions before constructor call */
    public e(DynamicCreativeConfig dynamicCreativeConfig, int i2, int i3, String str, String str2, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.d dVar, String str3, int i4, int i5, boolean z, String str4, String str5, BusinessLine businessLine, int i6, int i7, Map map, GridItemOrdering gridItemOrdering, Function0 function0, List list, List list2, p pVar, p pVar2, r rVar, SystemTheme systemTheme, int i8) {
        String impressionObjectName;
        String strM;
        String clickObjectName;
        p pVar3;
        in.swiggy.android.dynamicwidget.common.a aVar2;
        String value;
        Map map2;
        GridItemOrdering gridItemOrdering2;
        boolean z2;
        boolean z3;
        boolean z4;
        String strConcat;
        boolean z5;
        m1 m1Var;
        a1 a1Var;
        c6 c6Var;
        Uri uri;
        String queryParameter;
        AnalyticsData analytics;
        boolean z6;
        AnalyticsData analytics2;
        String context;
        AnalyticsData analytics3;
        String screenName;
        String screenName2;
        String host;
        String attributionContext;
        String value2;
        String str6 = str2;
        in.swiggy.android.dynamicwidget.common.a aVar3 = in.swiggy.android.dynamicwidget.common.a.b;
        String strG = androidx.compose.ui.unit.a.g();
        boolean z7 = (i8 & Barcode.FORMAT_PDF417) != 0 ? false : z;
        String str7 = (i8 & 4096) != 0 ? "null" : str4;
        String str8 = (i8 & 8192) != 0 ? null : str5;
        Map map3 = (131072 & i8) != 0 ? null : map;
        GridItemOrdering gridItemOrdering3 = (262144 & i8) != 0 ? GridItemOrdering.COLUMN_WISE : gridItemOrdering;
        boolean z8 = (1048576 & i8) == 0;
        aVar3 = (2097152 & i8) != 0 ? in.swiggy.android.dynamicwidget.common.a.f47576c : aVar3;
        List list3 = (4194304 & i8) != 0 ? EmptyList.f87280a : list;
        List list4 = (8388608 & i8) != 0 ? EmptyList.f87280a : list2;
        p pVar4 = (16777216 & i8) != 0 ? null : pVar;
        p pVar5 = (i8 & 33554432) != 0 ? null : pVar2;
        dynamicCreativeConfig.getClass();
        str.getClass();
        str6.getClass();
        aVar.getClass();
        dVar.getClass();
        str3.getClass();
        str7.getClass();
        businessLine.getClass();
        list3.getClass();
        list4.getClass();
        rVar.getClass();
        systemTheme.getClass();
        if (dynamicCreativeConfig.isManualAds()) {
            impressionObjectName = "impression-image-card-item-ad";
        } else {
            AnalyticsData analytics4 = dynamicCreativeConfig.getAnalytics();
            if (analytics4 == null || (impressionObjectName = analytics4.getImpressionObjectName()) == null) {
                impressionObjectName = "impression-image-card-item";
            }
        }
        AnalyticsData analytics5 = dynamicCreativeConfig.getAnalytics();
        if (analytics5 == null || (value2 = analytics5.getValue()) == null) {
            DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
            dynamicWidgetConfig.getClass();
            m1 m1Var2 = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
            a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
            strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
            if (strM == null) {
                strM = "";
            }
        } else {
            strM = value2;
        }
        AnalyticsData analytics6 = dynamicCreativeConfig.getAnalytics();
        String context2 = (analytics6 == null || (context2 = analytics6.getContext()) == null) ? str3 : context2;
        if (dynamicCreativeConfig.isManualAds()) {
            clickObjectName = "click-image-card-item-ad";
        } else {
            AnalyticsData analytics7 = dynamicCreativeConfig.getAnalytics();
            if (analytics7 == null || (clickObjectName = analytics7.getClickObjectName()) == null) {
                clickObjectName = "click-image-card-item";
            }
        }
        AnalyticsData analytics8 = dynamicCreativeConfig.getAnalytics();
        if (analytics8 == null || (value = analytics8.getValue()) == null) {
            DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig.getDynamicWidgetConfig();
            dynamicWidgetConfig2.getClass();
            pVar3 = pVar5;
            m1 m1Var3 = dynamicWidgetConfig2.getTemplatingConfig().get("bannerId");
            aVar2 = aVar3;
            a1 a1Var3 = m1Var3 instanceof a1 ? (a1) m1Var3 : null;
            String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var3 != null ? a1Var3.f25993d : null);
            value = strM2 == null ? "" : strM2;
        } else {
            pVar3 = pVar5;
            aVar2 = aVar3;
        }
        AnalyticsData analytics9 = dynamicCreativeConfig.getAnalytics();
        String context3 = (analytics9 == null || (context3 = analytics9.getContext()) == null) ? str : context3;
        CTA cta = dynamicCreativeConfig.getCta();
        cta.getClass();
        String str9 = context2;
        if (str6.equals("explore") || str6.equals("presearch")) {
            String link = cta.getLink();
            map2 = map3;
            if (link != null) {
                gridItemOrdering2 = gridItemOrdering3;
                z3 = false;
                z2 = true;
                z4 = StringsKt.K(link, "swiggy://search", false) ? z8 : z4;
                strConcat = "$".concat(strG);
                p pVar6 = pVar3;
                p pVar7 = pVar4;
                z5 = z7;
                super(aVar, impressionObjectName, strM, str9, clickObjectName, value, context3.concat(strConcat), i5);
                this.f58776k = dynamicCreativeConfig;
                this.f58777l = i2;
                this.f58778m = i3;
                this.n = str;
                this.o = str6;
                this.p = aVar;
                this.q = dVar;
                this.r = str3;
                this.s = i4;
                this.t = i5;
                this.u = strG;
                this.v = str7;
                this.w = str8;
                this.x = businessLine;
                this.y = i6;
                this.z = i7;
                this.A = map2;
                this.B = gridItemOrdering2;
                this.C = function0;
                this.D = z4;
                this.E = aVar2;
                this.F = list3;
                this.G = list4;
                this.H = rVar;
                this.I = systemTheme;
                AnalyticsData analytics10 = dynamicCreativeConfig.getAnalytics();
                this.J = (analytics10 != null || (attributionContext = analytics10.getAttributionContext()) == null) ? "image_card" : attributionContext;
                DynamicWidgetConfig dynamicWidgetConfig3 = dynamicCreativeConfig.getDynamicWidgetConfig();
                dynamicWidgetConfig3.getClass();
                m1Var = dynamicWidgetConfig3.getTemplatingConfig().get("bannerId");
                if (m1Var instanceof a1) {
                    a1Var = (a1) m1Var;
                } else {
                    a1Var = null;
                }
                if (a1Var != null) {
                    c6Var = a1Var.f25993d;
                } else {
                    c6Var = null;
                }
                String strM3 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
                this.K = strM3 == null ? "" : strM3;
                String link2 = dynamicCreativeConfig.getCta().getLink();
                uri = Uri.parse(link2 == null ? "" : link2);
                if (uri == null && (host = uri.getHost()) != null && com.bumptech.glide.d.d0(uri.getQueryParameter("query")) && !com.bumptech.glide.d.a0(host) && (host.equals("explore") || host.equals("search"))) {
                    queryParameter = uri.getQueryParameter("query");
                } else {
                    queryParameter = null;
                }
                this.L = queryParameter;
                this.M = i5;
                this.N = "collection";
                analytics = dynamicCreativeConfig.getAnalytics();
                if (!com.google.android.play.core.appupdate.b.t0((analytics != null || (screenName2 = analytics.getScreenName()) == null) ? "" : screenName2)) {
                    analytics3 = dynamicCreativeConfig.getAnalytics();
                    if (analytics3 != null || (screenName = analytics3.getScreenName()) == null) {
                        str6 = "";
                    } else {
                        str6 = screenName;
                    }
                }
                this.O = str6;
                if (z5) {
                    analytics2 = dynamicCreativeConfig.getAnalytics();
                    if (StringsKt.K((analytics2 != null || (context = analytics2.getContext()) == null) ? str3 : context, "adTrackingId", false)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                this.P = z6;
                this.Q = LazyKt.lazy(new d(this, 1));
                this.R = kotlinx.coroutines.flow.i.a(n.f25807a);
                this.C1 = new q(19);
                this.T1 = new a(pVar7, pVar6);
                this.U1 = new ObservableBoolean(false);
                this.V1 = true;
                this.W1 = LazyKt.lazy(new d(this, 0));
                this.X1 = LazyKt.lazy(new d(this, 2));
            }
            gridItemOrdering2 = gridItemOrdering3;
            z2 = true;
            z3 = false;
            String link3 = cta.getLink();
            z4 = z8;
            if (link3 != null && StringsKt.K(link3, "swiggy://explore", z3) == z2) {
                strConcat = "$".concat(strG);
            }
            p pVar8 = pVar3;
            p pVar9 = pVar4;
            z5 = z7;
            super(aVar, impressionObjectName, strM, str9, clickObjectName, value, context3.concat(strConcat), i5);
            this.f58776k = dynamicCreativeConfig;
            this.f58777l = i2;
            this.f58778m = i3;
            this.n = str;
            this.o = str6;
            this.p = aVar;
            this.q = dVar;
            this.r = str3;
            this.s = i4;
            this.t = i5;
            this.u = strG;
            this.v = str7;
            this.w = str8;
            this.x = businessLine;
            this.y = i6;
            this.z = i7;
            this.A = map2;
            this.B = gridItemOrdering2;
            this.C = function0;
            this.D = z4;
            this.E = aVar2;
            this.F = list3;
            this.G = list4;
            this.H = rVar;
            this.I = systemTheme;
            AnalyticsData analytics11 = dynamicCreativeConfig.getAnalytics();
            this.J = (analytics11 != null || (attributionContext = analytics11.getAttributionContext()) == null) ? "image_card" : attributionContext;
            DynamicWidgetConfig dynamicWidgetConfig4 = dynamicCreativeConfig.getDynamicWidgetConfig();
            dynamicWidgetConfig4.getClass();
            m1Var = dynamicWidgetConfig4.getTemplatingConfig().get("bannerId");
            if (m1Var instanceof a1) {
                a1Var = (a1) m1Var;
            } else {
                a1Var = null;
            }
            if (a1Var != null) {
                c6Var = a1Var.f25993d;
            } else {
                c6Var = null;
            }
            String strM4 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
            this.K = strM4 == null ? "" : strM4;
            String link4 = dynamicCreativeConfig.getCta().getLink();
            uri = Uri.parse(link4 == null ? "" : link4);
            if (uri == null) {
                queryParameter = null;
            } else {
                queryParameter = null;
            }
            this.L = queryParameter;
            this.M = i5;
            this.N = "collection";
            analytics = dynamicCreativeConfig.getAnalytics();
            if (!com.google.android.play.core.appupdate.b.t0((analytics != null || (screenName2 = analytics.getScreenName()) == null) ? "" : screenName2)) {
                analytics3 = dynamicCreativeConfig.getAnalytics();
                if (analytics3 != null) {
                    str6 = "";
                } else {
                    str6 = "";
                }
            }
            this.O = str6;
            if (z5) {
                z6 = false;
            } else {
                analytics2 = dynamicCreativeConfig.getAnalytics();
                if (StringsKt.K((analytics2 != null || (context = analytics2.getContext()) == null) ? str3 : context, "adTrackingId", false)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            this.P = z6;
            this.Q = LazyKt.lazy(new d(this, 1));
            this.R = kotlinx.coroutines.flow.i.a(n.f25807a);
            this.C1 = new q(19);
            this.T1 = new a(pVar9, pVar8);
            this.U1 = new ObservableBoolean(false);
            this.V1 = true;
            this.W1 = LazyKt.lazy(new d(this, 0));
            this.X1 = LazyKt.lazy(new d(this, 2));
        }
        map2 = map3;
        gridItemOrdering2 = gridItemOrdering3;
        z4 = z8;
        strConcat = "";
        p pVar10 = pVar3;
        p pVar11 = pVar4;
        z5 = z7;
        super(aVar, impressionObjectName, strM, str9, clickObjectName, value, context3.concat(strConcat), i5);
        this.f58776k = dynamicCreativeConfig;
        this.f58777l = i2;
        this.f58778m = i3;
        this.n = str;
        this.o = str6;
        this.p = aVar;
        this.q = dVar;
        this.r = str3;
        this.s = i4;
        this.t = i5;
        this.u = strG;
        this.v = str7;
        this.w = str8;
        this.x = businessLine;
        this.y = i6;
        this.z = i7;
        this.A = map2;
        this.B = gridItemOrdering2;
        this.C = function0;
        this.D = z4;
        this.E = aVar2;
        this.F = list3;
        this.G = list4;
        this.H = rVar;
        this.I = systemTheme;
        AnalyticsData analytics12 = dynamicCreativeConfig.getAnalytics();
        this.J = (analytics12 != null || (attributionContext = analytics12.getAttributionContext()) == null) ? "image_card" : attributionContext;
        DynamicWidgetConfig dynamicWidgetConfig5 = dynamicCreativeConfig.getDynamicWidgetConfig();
        dynamicWidgetConfig5.getClass();
        m1Var = dynamicWidgetConfig5.getTemplatingConfig().get("bannerId");
        if (m1Var instanceof a1) {
            a1Var = (a1) m1Var;
        } else {
            a1Var = null;
        }
        if (a1Var != null) {
            c6Var = a1Var.f25993d;
        } else {
            c6Var = null;
        }
        String strM5 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
        this.K = strM5 == null ? "" : strM5;
        String link5 = dynamicCreativeConfig.getCta().getLink();
        uri = Uri.parse(link5 == null ? "" : link5);
        if (uri == null) {
            queryParameter = null;
        } else {
            queryParameter = null;
        }
        this.L = queryParameter;
        this.M = i5;
        this.N = "collection";
        analytics = dynamicCreativeConfig.getAnalytics();
        if (!com.google.android.play.core.appupdate.b.t0((analytics != null || (screenName2 = analytics.getScreenName()) == null) ? "" : screenName2)) {
            analytics3 = dynamicCreativeConfig.getAnalytics();
            if (analytics3 != null) {
                str6 = "";
            } else {
                str6 = "";
            }
        }
        this.O = str6;
        if (z5) {
            z6 = false;
        } else {
            analytics2 = dynamicCreativeConfig.getAnalytics();
            if (StringsKt.K((analytics2 != null || (context = analytics2.getContext()) == null) ? str3 : context, "adTrackingId", false)) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        this.P = z6;
        this.Q = LazyKt.lazy(new d(this, 1));
        this.R = kotlinx.coroutines.flow.i.a(n.f25807a);
        this.C1 = new q(19);
        this.T1 = new a(pVar11, pVar10);
        this.U1 = new ObservableBoolean(false);
        this.V1 = true;
        this.W1 = LazyKt.lazy(new d(this, 0));
        this.X1 = LazyKt.lazy(new d(this, 2));
    }

    public static List P0(x2 x2Var) {
        if (x2Var instanceof q2) {
            return z.c(((q2) x2Var).b);
        }
        if (x2Var instanceof t2) {
            return z.c(((t2) x2Var).b);
        }
        return x2Var instanceof w2 ? ((w2) x2Var).b : EmptyList.f87280a;
    }

    public static void T0(View view, Function1 function1) {
        if (view == null) {
            return;
        }
        if (view instanceof LottieAnimationView) {
            function1.invoke(view);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                T0(viewGroup.getChildAt(i2), function1);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        this.S = z;
        X0();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.J;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return this.L;
    }

    public final void M0(HashMap map) {
        List<String> requestContext;
        CtaMetaInfo meta = this.f58776k.getCta().getMeta();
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

    public final Map Q0(Map map) {
        String str;
        String str2;
        Map map2 = (Map) this.Q.getF87262a();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.putIfAbsent((String) entry.getKey(), (String) entry.getValue());
            }
        }
        map2.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(this.s + 1))));
        GridItemOrdering gridItemOrdering = this.B;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        GridItemOrdering gridItemOrdering2 = gridItemOrdering;
        BusinessLine businessLine = this.x;
        businessLine.getClass();
        gridItemOrdering2.getClass();
        in.swiggy.android.dovoucher.di.a.C(map2, this.A, businessLine, this.t, this.y, this.z, gridItemOrdering2, this.C);
        Map map3 = this.A;
        if (map3 == null || (str = (String) map3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)) == null || (str2 = (String) map3.get("vposw")) == null) {
            return map2;
        }
        map2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, str);
        map2.put("vposw", str2);
        return map2;
    }

    public final void R0() {
        String link;
        String link2;
        String strM;
        String pixelClickUrl;
        String str;
        String str2;
        LinkedHashMap linkedHashMapS = p0.s((Map) this.Q.getF87262a());
        int i2 = this.s;
        int i3 = i2 + 1;
        linkedHashMapS.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i3))));
        GridItemOrdering gridItemOrdering = this.B;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        GridItemOrdering gridItemOrdering2 = gridItemOrdering;
        BusinessLine businessLine = this.x;
        businessLine.getClass();
        gridItemOrdering2.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapS, this.A, businessLine, this.t, this.y, this.z, gridItemOrdering2, this.C);
        Map map = this.A;
        if (map != null && (str = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)) != null && (str2 = (String) map.get("vposw")) != null) {
            linkedHashMapS.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, str);
            linkedHashMapS.put("vposw", str2);
        }
        String str3 = this.w;
        if (str3 != null) {
            linkedHashMapS.putAll(o0.b(new Pair("order_id", str3)));
        }
        Z0(linkedHashMapS);
        DynamicCreativeConfig dynamicCreativeConfig = this.f58776k;
        ThirdPartyAdsTracker thirdPartyAdsTracker = dynamicCreativeConfig.getThirdPartyAdsTracker();
        String str4 = this.O;
        if (thirdPartyAdsTracker != null && (pixelClickUrl = thirdPartyAdsTracker.getPixelClickUrl()) != null) {
            in.swiggy.android.mxn_common.helpers.d dVar = this.g1;
            if (dVar == null) {
                Intrinsics.l("thirdPartyAdsTrackerManager");
                throw null;
            }
            dVar.b(pixelClickUrl, U0().n.f47569c, str4);
        }
        String str5 = this.n;
        in.swiggy.android.listingkit.interfaces.c.d0(this, str5, null, linkedHashMapS, 6);
        if (Intrinsics.e(str4, "ux4-home-page")) {
            i2 = i3;
        }
        String link3 = dynamicCreativeConfig.getCta().getLink();
        CTA cta = dynamicCreativeConfig.getCta();
        str4.getClass();
        cta.getClass();
        String str6 = "&";
        if ((str4.equals("explore") || str4.equals("presearch")) && (((link = cta.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = cta.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
            if (link3 != null && !StringsKt.K(link3, "?", false)) {
                str6 = "?";
            }
            strM = w.m(l.o(link3, str6), "randomTrackingId=", this.u);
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
                strM = com.airbnb.lottie.compose.a.n(strConcat, "source_widget_type=", str5, "&source_banner_id=", strM2 != null ? strM2 : "");
            }
        }
        String type = dynamicCreativeConfig.getCta().getType();
        String strK = in.swiggy.android.widget.grid.rxcards.view.di.b.K(i2, this.t + 1, strM);
        HashMap mapE = p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.TRUE));
        M0(mapE);
        this.q.invoke(type, strK, mapE, in.swiggy.android.widget.instamart.item.kit.a.a(businessLine, null, linkedHashMapS, str4));
        checkForRelevanceWidgetApplicable(dynamicCreativeConfig.getCta().getType(), dynamicCreativeConfig.getCta().getLink());
        in.swiggy.android.cappingsdk.b bVar = this.c0;
        if (bVar != null) {
            bVar.c(CappingMode.CLICK, x());
        } else {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.N;
    }

    public final i U0() {
        return (i) this.W1.getF87262a();
    }

    public final DynamicCreativeConfig V0() {
        return this.f58776k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.M);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003c, code lost:
    
        if (r0.f58772e == false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0() {
        int i2;
        boolean z = this.T;
        q0 q0Var = this.R;
        if (z && this.U == 100 && this.S && this.V1) {
            a aVar = this.T1;
            if (aVar.f58769a != null) {
                Boolean bool = aVar.f58770c;
                if (bool != null) {
                    if (!bool.equals(Boolean.FALSE)) {
                        Boolean bool2 = Boolean.TRUE;
                        if (!bool.equals(bool2)) {
                            androidx.work.impl.model.p.j();
                            return;
                        } else if (!Intrinsics.e(aVar.f58771d, bool2)) {
                        }
                    }
                }
            }
            Object value = q0Var.getValue();
            o oVar = o.f25808a;
            if (Intrinsics.e(value, oVar)) {
                return;
            }
            q0Var.getClass();
            q0Var.l(null, oVar);
            return;
        }
        if (this.T && (i2 = this.U) < 100 && this.S && this.V1) {
            com.swiggy.android.dw.renderer.view.utils.analytics.q qVar = new com.swiggy.android.dw.renderer.view.utils.analytics.q(i2);
            if (Intrinsics.e(q0Var.getValue(), qVar)) {
                return;
            }
            q0Var.getClass();
            q0Var.l(null, qVar);
            return;
        }
        Object value2 = q0Var.getValue();
        com.swiggy.android.dw.renderer.view.utils.analytics.p pVar = com.swiggy.android.dw.renderer.view.utils.analytics.p.f25809a;
        if (Intrinsics.e(value2, pVar)) {
            return;
        }
        q0Var.getClass();
        q0Var.l(null, pVar);
    }

    public final void Y0(boolean z) {
        this.T = z;
        this.U = z ? 100 : 0;
        X0();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        if (i2 == 100) {
            Y0(true);
        } else {
            Y0(false);
        }
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.t);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        io.reactivex.processors.b bVar = this.e1;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        final b bVar2 = new b(this, 0);
        bVar.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.mxn.feature.dynamicwidget.c
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                bVar2.invoke(obj);
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.O;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        if ((!this.f69577i || this.P || this.f69578j) && !StringsKt.T(this.b)) {
            Map mapQ0 = Q0(map);
            String str = this.f69571c;
            if (str == null) {
                str = "-";
            }
            this.p.a(this.p.s(this.O, this.b, str, this.t + 1, this.f69572d, mapQ0));
            this.f69577i = true;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.K;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.b
    public final in.swiggy.android.cappingsdk.a x() {
        c6 c6Var;
        DynamicCreativeConfig dynamicCreativeConfig = this.f58776k;
        DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
        dynamicWidgetConfig.getClass();
        m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
        String strM = null;
        a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
        String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var != null ? a1Var.f25993d : null);
        if (strM2 == null) {
            strM2 = "";
        }
        DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig.getDynamicWidgetConfig();
        dynamicWidgetConfig2.getClass();
        m1 m1Var2 = dynamicWidgetConfig2.getTemplatingConfig().get("bannerEntityType");
        a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
        if (a1Var2 != null && (c6Var = a1Var2.f25993d) != null) {
            strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
        }
        return new in.swiggy.android.cappingsdk.a(strM2, strM != null ? strM : "", dynamicCreativeConfig.getFrequencyCapping(), false);
    }
}
