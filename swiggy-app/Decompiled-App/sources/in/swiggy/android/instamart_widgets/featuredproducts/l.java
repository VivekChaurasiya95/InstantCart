package in.swiggy.android.instamart_widgets.featuredproducts;

import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.listingkit.interfaces.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class l implements in.swiggy.android.mvvm.base.a, in.swiggy.android.widget.commons.grid.a, in.swiggy.android.instamart_widgets_kit.pdp.a, in.swiggy.android.imCart.listeners.b, in.swiggy.android.imCart.listeners.n, in.swiggy.android.listingkit.interfaces.g, w, in.swiggy.android.searchresultskit.interfaces.c, in.swiggy.android.searchresultskit.interfaces.b {
    public static final int U = Color.parseColor("#FF3700B3");
    public final k A;
    public in.swiggy.android.mvvm.services.k B;
    public dagger.b C;
    public final Lazy D;
    public final ObservableInt E;
    public boolean F;
    public final ObservableInt G;
    public final ObservableInt H;
    public f0 I;
    public final ArrayList J;
    public in.swiggy.android.listingkit.rv.b K;
    public final ObservableBoolean L;
    public boolean M;
    public int N;
    public in.swiggy.android.feature.home.b O;
    public int P;
    public final ObservableInt Q;
    public ItemWidgetType R;
    public final Lazy S;
    public in.swiggy.android.commonsui.rv.d T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.featuredproducts.d f54558a;
    public final in.swiggy.android.imCart.listeners.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.address.v5.ui.common.b f54559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f54560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f54561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f54562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f54563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f54564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f54565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a f54566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f54567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final GridItemOrdering f54568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f54569m;
    public final dagger.a n;
    public final in.swiggy.android.gridsectionfactory.view.a o;
    public final IFeatureFlags p;
    public in.swiggy.android.analytics.interfaces.a q;
    public in.swiggy.android.commonsui.lifecycle.a r;
    public in.swiggy.android.listingkit.handlers.c s;
    public final Lazy t;
    public String u;
    public String v;
    public final String w;
    public final String x;
    public Integer y;
    public final ObservableInt z;

    public l(in.swiggy.android.tejas.im.featuredproducts.d dVar, in.swiggy.android.imCart.listeners.j jVar, in.swiggy.address.v5.ui.common.b bVar, Map map, AnalyticsData analyticsData, HashMap map2, String str, int i2, String str2, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar, Function0 function0, GridItemOrdering gridItemOrdering, HashMap map3, dagger.a aVar2, in.swiggy.android.gridsectionfactory.view.a aVar3, IFeatureFlags iFeatureFlags) {
        str.getClass();
        str2.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        this.f54558a = dVar;
        this.b = jVar;
        this.f54559c = bVar;
        this.f54560d = map;
        this.f54561e = analyticsData;
        this.f54562f = map2;
        this.f54563g = str;
        this.f54564h = i2;
        this.f54565i = str2;
        this.f54566j = aVar;
        this.f54567k = function0;
        this.f54568l = gridItemOrdering;
        this.f54569m = map3;
        this.n = aVar2;
        this.o = aVar3;
        this.p = iFeatureFlags;
        final int i3 = 0;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.featuredproducts.j
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                int iN = 0;
                l lVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = lVar.p;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 1:
                        HashMap map4 = lVar.f54569m;
                        if ((map4 != null ? (WidgetVariant) map4.get(q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class)) : null) != WidgetVariant.VARIANT_PDP) {
                            in.swiggy.android.mvvm.services.k kVar = lVar.B;
                            if (kVar == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                        }
                        return Integer.valueOf(iN);
                    default:
                        return new HashMap(lVar.o.f51724a);
                }
            }
        });
        this.t = lazy;
        this.u = "";
        this.v = "";
        this.w = "";
        this.x = "";
        this.y = 0;
        this.z = new ObservableInt(0);
        this.A = new k(this, BusinessLine.Instamart, this.r, ((Boolean) lazy.getF87262a()).booleanValue());
        final int i4 = 1;
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.featuredproducts.j
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                int iN = 0;
                l lVar = this.b;
                switch (i5) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = lVar.p;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 1:
                        HashMap map4 = lVar.f54569m;
                        if ((map4 != null ? (WidgetVariant) map4.get(q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class)) : null) != WidgetVariant.VARIANT_PDP) {
                            in.swiggy.android.mvvm.services.k kVar = lVar.B;
                            if (kVar == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                        }
                        return Integer.valueOf(iN);
                    default:
                        return new HashMap(lVar.o.f51724a);
                }
            }
        });
        this.E = new ObservableInt(0);
        this.G = new ObservableInt(0);
        this.H = new ObservableInt(0);
        this.J = new ArrayList();
        this.L = new ObservableBoolean(false);
        this.Q = new ObservableInt();
        new Handler(Looper.getMainLooper());
        this.R = ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3;
        final int i5 = 2;
        this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.featuredproducts.j
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                int iN = 0;
                l lVar = this.b;
                switch (i6) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = lVar.p;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 1:
                        HashMap map4 = lVar.f54569m;
                        if ((map4 != null ? (WidgetVariant) map4.get(q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class)) : null) != WidgetVariant.VARIANT_PDP) {
                            in.swiggy.android.mvvm.services.k kVar = lVar.B;
                            if (kVar == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                        }
                        return Integer.valueOf(iN);
                    default:
                        return new HashMap(lVar.o.f51724a);
                }
            }
        });
        this.T = new in.swiggy.android.commonsui.rv.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void C(String str) {
        this.u = str;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String H1() {
        return this.w;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String L0() {
        return this.x;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.b
    public final void M(Integer num) {
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String Q() {
        return this.v;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.b
    public final void U() {
        String strValueOf;
        Map map = this.f54560d;
        if (!u.K(map)) {
            map = null;
        }
        if (map != null) {
            Integer num = this.y;
            if (num == null || (strValueOf = String.valueOf(num.intValue())) == null) {
                strValueOf = "-";
            }
            map.put("absPos", strValueOf);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        e(100);
    }

    public final ArrayList b() {
        List listB = this.f54558a.b();
        ArrayList arrayList = new ArrayList(b0.q(listB, 10));
        int i2 = 0;
        for (Object obj : listB) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            arrayList.add(new i((in.swiggy.android.tejas.im.featuredproducts.c) obj, i2 > 0, (HashMap) this.S.getF87262a()));
            i2 = i3;
        }
        return arrayList;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        e(0);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        y(i2);
        boolean z = i2 >= 50;
        s(i2, false);
        if (z && !this.M) {
            this.M = true;
        } else if (!z && this.M) {
            this.M = false;
        }
        if (z) {
            x();
        }
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) this.n.get();
        ArrayList arrayList = this.J;
        arrayList.getClass();
        lVar.getClass();
        in.swiggy.android.imCart.listeners.l.a(arrayList, z);
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.G.b;
    }

    public int i() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f54566j.b.b;
        if (cVar != null) {
            return com.google.android.play.core.appupdate.b.Q(158.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        }
        return 0;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String i2() {
        return this.u;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.J;
    }

    public int k() {
        return in.swiggy.android.instamart_widgets.e.promo_banner_container;
    }

    public final boolean n() {
        ItemWidgetType itemWidgetType = this.R;
        return itemWidgetType == ItemWidgetType.VIEW_TYPE_OIC_V4 || itemWidgetType == ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.b
    public final void n0(Integer num) {
        this.y = num;
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.J) {
            in.swiggy.android.imCart.listeners.b bVar = aVar instanceof in.swiggy.android.imCart.listeners.b ? (in.swiggy.android.imCart.listeners.b) aVar : null;
            if (bVar != null) {
                bVar.n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.G.b;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void o1(String str) {
        this.v = str;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        t();
    }

    public void p() {
    }

    public void q() {
    }

    public void r() {
    }

    public void t() {
    }

    public void u(int i2) {
    }

    public void v(int i2) {
    }

    public void w(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        this.M = true;
        int iMax = Math.max(this.P, 50);
        y(iMax);
        s(iMax, true);
        x();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0092 A[PHI: r1
  0x0092: PHI (r1v15 java.lang.String) = (r1v12 java.lang.String), (r1v16 java.lang.String) binds: [B:48:0x009c, B:42:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    public final void x() {
        String strValueOf;
        String strValueOf2;
        String str;
        String screenName;
        String context;
        String strValueOf3;
        ArrayList arrayList;
        Map<String, String> extraData;
        if (!this.M || this.q == null || this.F) {
            return;
        }
        this.F = true;
        AnalyticsData analyticsData = this.f54561e;
        LinkedHashMap linkedHashMap = (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? new LinkedHashMap() : new LinkedHashMap(extraData);
        linkedHashMap.put("widgetState", "1");
        Integer num = this.y;
        if (num == null || (strValueOf = String.valueOf(num.intValue())) == null) {
            strValueOf = "-";
        }
        linkedHashMap.put("absPos", strValueOf);
        Integer num2 = this.y;
        if (num2 == null || (strValueOf2 = String.valueOf(num2.intValue())) == null) {
            strValueOf2 = "-";
        }
        linkedHashMap.put("vposw", strValueOf2);
        linkedHashMap.put(in.swiggy.android.tejas.im.featuredproducts.f.EXTRA_IS_INSTA_UP, "true");
        HashMap map = this.f54562f;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        Function0 function0 = this.f54567k;
        if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
        }
        String value = this.v;
        if (value == null) {
            if (analyticsData != null) {
                value = analyticsData.getValue();
            } else {
                value = null;
            }
            if (value == null) {
                str = "-";
            } else {
                str = value;
            }
        } else {
            if (StringsKt.T(value)) {
                value = null;
            }
            if (value == null) {
                if (analyticsData != null) {
                    value = analyticsData.getValue();
                } else {
                    value = null;
                }
                if (value == null) {
                    str = "-";
                } else {
                    str = value;
                }
            } else {
                str = value;
            }
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.q;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.f54563g;
        } else {
            if (StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                screenName = this.f54563g;
            }
        }
        Integer num3 = this.y;
        in.swiggy.android.analytics.gtm.c cVarI = aVar.i(screenName, "impression-menu-widget", str, (num3 == null || (strValueOf3 = String.valueOf(num3.intValue())) == null) ? "-" : strValueOf3, (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context, linkedHashMap);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.q;
        if (aVar2 != null) {
            aVar2.a(cVarI);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    public final void y(int i2) {
        this.P = i2;
        int i3 = i2 >= 50 ? 100 : 0;
        if (this.N != i3) {
            this.N = i3;
            in.swiggy.android.feature.home.b bVar = this.O;
            if (bVar != null) {
                bVar.invoke();
            }
        }
    }

    public void s(int i2, boolean z) {
    }
}
