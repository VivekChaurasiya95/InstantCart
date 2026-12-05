package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.appcompat.widget.h3;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.google.common.collect.ImmutableSet;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.InstamartDiscoveryLandingHeaderMode;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.store.ServiceabilityStatus;
import in.swiggy.android.instamart_base.store.ServiceabilityType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.sharecta.model.ShareCTA;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.listing.splitcard.model.ViewType;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.widget.list.paging.WidgetListLoadSource;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g2 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.widget.list.paging.i0 {
    public final in.swiggy.android.instamart.discovery.landing.a A;
    public final kotlinx.coroutines.flow.e0 A0;
    public final kotlinx.coroutines.flow.e0 A1;
    public final IFeatureFlags B;
    public final in.swiggy.android.instamart.crosssell.core.g C;
    public final Lazy C0;
    public final Lazy C1;
    public final in.swiggy.android.widget.im.cross.sell.compose.factory.k D;
    public boolean E;
    public boolean F;
    public boolean G;
    public kotlinx.coroutines.u1 H;
    public LambdaSubscriber I;
    public in.swiggy.koordinates.core.e J;
    public boolean K;
    public final String L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;
    public final String P;
    public boolean Q;
    public final Lazy R;
    public final String S;
    public final MapBuilder T;
    public final in.swiggy.android.widget.list.paging.c0 T1;
    public final kotlinx.coroutines.flow.q0 U;
    public final kotlinx.coroutines.flow.e0 U1;
    public final kotlinx.coroutines.flow.e0 V;
    public HashMap V1;
    public final Lazy W;
    public j W1;
    public final kotlinx.coroutines.flow.q0 X;
    public kotlinx.coroutines.u1 X1;
    public final kotlinx.coroutines.flow.e0 Y;
    public boolean Y1;
    public final ObservableInt Z;
    public final Lazy Z1;
    public boolean a2;
    public LinkedHashMap b2;
    public final androidx.databinding.b c0;
    public final Lazy c1;
    public LinkedHashMap c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InstamartDiscoveryLandingEntity f53716d;
    public String d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.instamart.discovery.landing.compose.screen.api.a f53717e;
    public final Lazy e1;
    public in.swiggy.android.tejas.feature.listing.facets.model.b e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.dynamic.d f53718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.databinding.b f53719g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.imCart.crouton.compose.h f53720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f53721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.a f53722j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h3 f53723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e0 f53724l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g0 f53725m;
    public final in.swiggy.android.track.views.c n;
    public final f1 o;
    public final in.swiggy.android.widget.compose.kit.b2 p;
    public final kotlinx.coroutines.flow.q0 p0;
    public final Lazy p1;
    public final dagger.a q;
    public final in.swiggy.koordinates.compass.core.b r;
    public final in.swiggy.android.commonapp_kit.feature.header.location.a s;
    public final in.swiggy.android.imCart.utils.b t;
    public final in.swiggy.android.imCart.y u;
    public final in.swiggy.android.analytics.interfaces.a v;
    public final in.swiggy.android.mvvm.services.k w;
    public final in.swiggy.android.commons.utils.contextservice.c x;
    public in.swiggy.android.widget.compose.kit.h0 x1;
    public final dagger.b y;
    public final ArrayList y1;
    public final in.swiggy.android.listingkit.interfaces.k z;

    /* JADX WARN: Code duplicated, block: B:23:0x0160  */
    public g2(InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity, in.swiggy.android.instamart.discovery.landing.compose.screen.api.a aVar, com.google.android.gms.dynamic.d dVar, in.swiggy.android.dochatbot.databinding.b bVar, in.swiggy.android.imCart.crouton.compose.h hVar, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.instamart.repository.a aVar2, h3 h3Var, e0 e0Var, g0 g0Var, in.swiggy.android.track.views.c cVar, f1 f1Var, in.swiggy.android.widget.compose.kit.b2 b2Var, ImmutableSet immutableSet, dagger.a aVar3, in.swiggy.android.repositories.interfaces.a aVar4, in.swiggy.koordinates.compass.core.b bVar2, in.swiggy.android.commonapp_kit.feature.header.location.a aVar5, in.swiggy.android.imCart.utils.b bVar3, in.swiggy.android.imCart.y yVar, in.swiggy.android.analytics.interfaces.a aVar6, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commons.utils.contextservice.c cVar2, dagger.b bVar4, in.swiggy.android.listingkit.interfaces.k kVar3, in.swiggy.android.instamart.discovery.landing.a aVar7, IFeatureFlags iFeatureFlags, in.swiggy.android.instamart.crosssell.core.g gVar, in.swiggy.android.widget.im.cross.sell.compose.factory.k kVar4) {
        String strConcat;
        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar8;
        boolean z = g0Var.f53705f;
        int i2 = 0;
        instamartDiscoveryLandingEntity.getClass();
        String str = instamartDiscoveryLandingEntity.f33945h;
        aVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        b2Var.getClass();
        immutableSet.getClass();
        aVar3.getClass();
        aVar4.getClass();
        bVar2.getClass();
        aVar5.getClass();
        bVar3.getClass();
        yVar.getClass();
        aVar6.getClass();
        kVar2.getClass();
        cVar2.getClass();
        bVar4.getClass();
        kVar3.getClass();
        aVar7.getClass();
        iFeatureFlags.getClass();
        this.f53716d = instamartDiscoveryLandingEntity;
        this.f53717e = aVar;
        this.f53718f = dVar;
        this.f53719g = bVar;
        this.f53720h = hVar;
        this.f53721i = kVar;
        this.f53722j = aVar2;
        this.f53723k = h3Var;
        this.f53724l = e0Var;
        this.f53725m = g0Var;
        this.n = cVar;
        this.o = f1Var;
        this.p = b2Var;
        this.q = aVar3;
        this.r = bVar2;
        this.s = aVar5;
        this.t = bVar3;
        this.u = yVar;
        this.v = aVar6;
        this.w = kVar2;
        this.x = cVar2;
        this.y = bVar4;
        this.z = kVar3;
        this.A = aVar7;
        this.B = iFeatureFlags;
        this.C = gVar;
        this.D = kVar4;
        this.K = true;
        Map map = instamartDiscoveryLandingEntity.s;
        String str2 = (String) map.get("source_widget_type");
        if (str2 != null) {
            strConcat = "source_widget_type=" + str2 + "~source_banner_id=" + map.get("source_banner_id");
        } else {
            String str3 = instamartDiscoveryLandingEntity.f33949l;
            strConcat = str3 != null ? "source_widget_type=".concat(str3) : "-";
        }
        this.L = strConcat;
        int i3 = 4;
        this.M = LazyKt.lazy(new a2(this, i3));
        this.N = LazyKt.lazy(new a2(this, 12));
        this.O = LazyKt.lazy(new a2(this, 13));
        LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
        String strConcat2 = in.swiggy.android.perfmetrics.utils.a.b(str).concat("-compose");
        this.P = strConcat2;
        this.R = LazyKt.lazy(new a2(this, 14));
        this.S = strConcat2;
        MapBuilder mapBuilder = new MapBuilder();
        String str4 = instamartDiscoveryLandingEntity.f33939a;
        str4 = StringsKt.T(str4) ? null : str4;
        if (str4 != null) {
            mapBuilder.put("deep_link", str4);
        }
        String str5 = instamartDiscoveryLandingEntity.b;
        str5 = StringsKt.T(str5) ? null : str5;
        if (str5 != null) {
            mapBuilder.put("collection_id", str5);
        }
        this.T = mapBuilder.b();
        if (z) {
            String value = g0Var.f53704e.getValue("taxanomy_new_shimmer_enabled");
            boolean zO = com.facebook.appevents.j.O(value == null ? "true" : value, false);
            String str6 = (String) g0Var.f53701a.s.get("categoryName");
            str6 = str6 == null ? "" : str6;
            if (!zO || StringsKt.T(str6)) {
                aVar8 = null;
            } else {
                aVar8 = new in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a(str6, "/instamart/search?custom_back=true", InstamartDiscoveryLandingHeaderMode.Split);
            }
        } else {
            aVar8 = null;
        }
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new v1(aVar8));
        this.U = q0VarA;
        this.V = kotlinx.coroutines.flow.i.d(q0VarA);
        this.W = LazyKt.lazy(new a2(this, 15));
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(0);
        this.X = q0VarA2;
        this.Y = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.Z = new ObservableInt();
        this.c0 = new androidx.databinding.b(this, 25);
        kotlinx.coroutines.flow.q0 q0VarA3 = kotlinx.coroutines.flow.i.a(0);
        this.p0 = q0VarA3;
        this.A0 = kotlinx.coroutines.flow.i.d(q0VarA3);
        Lazy lazy = LazyKt.lazy(new a2(this, 16));
        this.C0 = lazy;
        this.c1 = LazyKt.lazy(new a2(this, 5));
        this.e1 = LazyKt.lazy(new a2(this, 6));
        this.g1 = LazyKt.lazy(new a2(this, i2));
        this.p1 = LazyKt.lazy(new a2(this, 7));
        ArrayList arrayList = new ArrayList();
        this.y1 = arrayList;
        this.A1 = hVar.a(instamartDiscoveryLandingEntity.f33940c, ViewModelKt.getViewModelScope(this));
        this.C1 = LazyKt.lazy(new a2(this, 8));
        in.swiggy.android.widget.list.paging.c0 c0Var = new in.swiggy.android.widget.list.paging.c0(ViewModelKt.getViewModelScope(this), new f2(this), immutableSet, null, null, null, this, new in.swiggy.android.widget.list.paging.d0(null, in.swiggy.android.pagination.e.ic_listing_im_footer, false, null, 111), null, BusinessLine.Instamart, new o0(this, i3), 1336);
        this.T1 = c0Var;
        this.U1 = gVar.f53516h;
        int i4 = 3;
        this.I = (LambdaSubscriber) ((in.swiggy.android.repositories.saveablecontexts.f) aVar4).O.l(new w(new c2(this, i2)), new in.swiggy.android.docamerapaybill.fragments.a(new r1(i4), 20));
        in.swiggy.android.instamart_tooltip_kit.u.d();
        c0Var.g();
        if (z) {
            ((in.swiggy.android.discovery.splitpage.b) lazy.getF87262a()).c(false);
            ((in.swiggy.android.discovery.splitpage.b) lazy.getF87262a()).a(ViewModelKt.getViewModelScope(this));
            List list = instamartDiscoveryLandingEntity.t;
            list.getClass();
            o oVar = new o(list, i4);
            a2 a2Var = new a2(this, 11);
            str.getClass();
            in.swiggy.android.widget.im.cross.sell.compose.factory.m mVar = gVar.f53515g;
            mVar.getClass();
            mVar.f73503c = str;
            mVar.f73504d = oVar;
            mVar.f73505e = a2Var;
            mVar.f73506f = arrayList;
            mVar.f73507g = f1Var;
            kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            viewModelScope.getClass();
            str.getClass();
            gVar.f53518j = viewModelScope;
            gVar.f53514f.getClass();
            gVar.f53519k = new in.swiggy.android.instamart.crosssell.core.e(gVar.f53510a, gVar.b, gVar.f53511c, gVar.f53512d, gVar.f53513e, str);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartDiscoveryLandingViewModel$2(this, null), 3);
            gVar.c(new InstamartDiscoveryLandingViewModel$3(0, g0Var, g0.class, "isSelectedTabFbtDisabled", "isSelectedTabFbtDisabled()Z", 0));
        }
        this.Z1 = LazyKt.lazy(new in.swiggy.android.instamart.config.s(6));
    }

    public static boolean V3(in.swiggy.android.imCart.e0 e0Var) {
        List list;
        in.swiggy.android.imCart.c0 c0Var = e0Var instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) e0Var : null;
        return (c0Var == null || (list = c0Var.f52017a.b) == null || !(list.isEmpty() ^ true)) ? false : true;
    }

    public static in.swiggy.android.tejas.commons.instamart.grid.models.a X3(ListingCardEntity listingCardEntity) {
        CardGrid data;
        GridEntity gridEntity = listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null;
        GridWidgetItem widgetItem = (gridEntity == null || (data = gridEntity.getData()) == null) ? null : data.getWidgetItem();
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
        if (aVar == null || !(aVar.k() == ItemWidgetType.VIEW_TYPE_OIC_V4 || aVar.k() == ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST)) {
            return null;
        }
        return aVar;
    }

    public static /* synthetic */ void d4(g2 g2Var, j jVar, boolean z, int i2) {
        g2Var.c4(jVar, z, (i2 & 4) == 0, false);
    }

    public static LinkedHashMap h4(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List<in.swiggy.android.widget.compose.kit.i1> list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.widget.compose.kit.i1 i1Var : list) {
                arrayList.add(new FacetSelectionRequest(i1Var.f69908a, i1Var.b));
            }
            linkedHashMap.put(key, arrayList);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap2;
    }

    public static LinkedHashMap j4(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.o0.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List<Facet> list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (Facet facet : list) {
                String value = facet.getValue();
                if (StringsKt.T(value)) {
                    value = null;
                }
                if (value == null) {
                    value = facet.getId();
                }
                arrayList.add(new in.swiggy.android.widget.compose.kit.i1(value, facet.getTitle()));
            }
            linkedHashMap2.put(key, arrayList);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap3;
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void A1(in.swiggy.android.tejas.g gVar, WidgetListLoadSource widgetListLoadSource, boolean z) {
        widgetListLoadSource.getClass();
        if (z || this.F) {
            ((in.swiggy.android.instamart.discovery.landing.c) this.A).a(gVar.a());
            this.F = false;
            this.E = true;
            T3().a(gVar.a(), new in.swiggy.android.logging.error.a(this.f53716d.f33945h, "mReferrer"), gVar.c());
            g4();
            u1 u1Var = new u1(gVar, new in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a("", null, InstamartDiscoveryLandingHeaderMode.Split));
            kotlinx.coroutines.flow.q0 q0Var = this.U;
            q0Var.getClass();
            q0Var.l(null, u1Var);
            W3(LoggingConstants.FAILURE);
        }
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void N1(ListingCardEntity listingCardEntity, in.swiggy.android.widget.list.paging.i iVar, in.swiggy.android.widget.compose.kit.h0 h0Var) {
        h0Var.getClass();
        if (iVar.f74681a != WidgetListLoadSource.LoadMore && iVar.b == 0) {
            this.x1 = h0Var;
        }
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVarX3 = X3(listingCardEntity);
        if (aVarX3 != null) {
            this.o.h(h0Var, aVarX3.getItems());
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        in.swiggy.android.analytics.gtm.b.d(this.f53716d.f33945h);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        boolean z = this.G;
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = this.f53716d;
        if (z) {
            in.swiggy.android.analytics.gtm.b.d(instamartDiscoveryLandingEntity.f33945h);
        }
        this.G = true;
        in.swiggy.android.analytics.gtm.b.d(instamartDiscoveryLandingEntity.f33945h);
        String str = this.L;
        if (StringsKt.T(str) || str.equals("-")) {
            str = null;
        }
        if (str != null) {
            in.swiggy.android.analytics.gtm.b.c(str);
        }
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void R2(List list, WidgetListLoadSource widgetListLoadSource) {
        list.getClass();
        widgetListLoadSource.getClass();
        WidgetListLoadSource widgetListLoadSource2 = WidgetListLoadSource.LoadMore;
        ArrayList arrayList = this.y1;
        if (widgetListLoadSource != widgetListLoadSource2) {
            arrayList.clear();
        }
        kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.s.i(kotlin.sequences.s.m(new kotlin.collections.w(list, 1), new r1(this, 4)), new r1(5)));
        while (fVar.hasNext()) {
            arrayList.add((IMProductWithAnalytics) fVar.next());
        }
    }

    public final void R3(d0 d0Var) {
        if (d0Var.equals(m.f53794c)) {
            return;
        }
        if (d0Var instanceof k) {
            k kVar = (k) d0Var;
            f4(kVar.f53770c, kVar.f53771d);
            return;
        }
        if (!(d0Var instanceof l)) {
            androidx.work.impl.model.p.j();
            return;
        }
        l lVar = (l) d0Var;
        j jVar = lVar.f53784c;
        boolean z = jVar.f53766h;
        boolean z2 = !z;
        c4(jVar, z2, z2, z);
        a aVar = lVar.f53785d;
        kotlinx.coroutines.u1 u1Var = this.X1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.X1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartDiscoveryLandingViewModel$launchCategoryListingFetch$1(this, aVar, null), 3);
    }

    public final void S3(com.payu.otpparser.d dVar) {
        if (dVar.equals(u.f53897d)) {
            return;
        }
        if (dVar instanceof v) {
            kotlinx.coroutines.u1 u1Var = this.X1;
            if (u1Var != null) {
                u1Var.e(null);
            }
            d4(this, ((v) dVar).f53900d, false, 12);
            return;
        }
        if (!(dVar instanceof t)) {
            if (!(dVar instanceof s)) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                s sVar = (s) dVar;
                f4(sVar.f53877d, sVar.f53878e);
                return;
            }
        }
        t tVar = (t) dVar;
        d4(this, tVar.f53886d, true, 8);
        a aVar = tVar.f53887e;
        kotlinx.coroutines.u1 u1Var2 = this.X1;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.X1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartDiscoveryLandingViewModel$launchCategoryListingFetch$1(this, aVar, null), 3);
    }

    public final in.swiggy.android.compose.instamart.error.b T3() {
        return (in.swiggy.android.compose.instamart.error.b) this.p1.getF87262a();
    }

    public final z1 U3() {
        return (z1) this.C1.getF87262a();
    }

    public final void W3(String str) {
        if (this.Q) {
            return;
        }
        this.Q = true;
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        Pair pair = new Pair("status", str);
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = this.f53716d;
        String str2 = instamartDiscoveryLandingEntity.b;
        if (StringsKt.T(str2)) {
            str2 = "-";
        }
        Pair pair2 = new Pair("collid", str2);
        Pair pair3 = new Pair("used_cached_response", Boolean.FALSE);
        Pair pair4 = new Pair("is_external_flow", Boolean.valueOf(!StringsKt.T(instamartDiscoveryLandingEntity.f33939a)));
        Boolean bool = (Boolean) this.R.getF87262a();
        bool.getClass();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(this.P, (Map) kotlin.collections.p0.i(pair, pair2, pair3, pair4, new Pair("im_gd_enabled", bool)), false));
    }

    public final void Y3() {
        e0 e0Var = this.f53724l;
        e0Var.getClass();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = e0Var.f53656a;
        String str = instamartDiscoveryLandingEntity.b;
        e0Var.b.d(e0Var.b.v(9999, instamartDiscoveryLandingEntity.f33945h, "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.g(aVar, e0Var.f53663i, str, str, 8)));
        this.p.f69854a.a(in.swiggy.android.widget.compose.kit.d1.f69865a);
    }

    public final void Z3(in.swiggy.android.widget.compose.kit.j1 j1Var) {
        j1Var.getClass();
        g0 g0Var = this.f53725m;
        if (g0Var.a()) {
            R3(g0Var.f(j1Var, null, false));
            return;
        }
        LinkedHashMap linkedHashMapH4 = h4(j1Var.f69910a);
        this.b2 = linkedHashMapH4;
        this.c2 = linkedHashMapH4.isEmpty() ? h4(j1Var.b) : null;
        this.d2 = j1Var.f69911c;
        e4();
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void a0(WidgetListLoadSource widgetListLoadSource) {
        widgetListLoadSource.getClass();
        if (widgetListLoadSource != WidgetListLoadSource.LoadMore) {
            this.y1.clear();
            f1 f1Var = this.o;
            f1Var.b.clear();
            f1Var.f53688c.clear();
            f1Var.f53689d.clear();
            this.x1 = null;
            z1 z1VarU3 = U3();
            kotlinx.coroutines.u1 u1Var = z1VarU3.f53943l;
            if (u1Var != null) {
                u1Var.e(null);
            }
            z1VarU3.f53943l = null;
            z1VarU3.f53942k.clear();
            z1VarU3.f53944m = null;
            z1VarU3.f53933a.getClass();
            in.swiggy.android.instamart_tooltip_kit.u.d();
            this.C.b();
            kotlinx.coroutines.u1 u1Var2 = this.X1;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            g0 g0Var = this.f53725m;
            g0Var.f53708i++;
            g0Var.f53710k = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    public final void a4(String str) {
        AnalyticsData analyticsData;
        str.getClass();
        boolean z = this.f53725m.f53705f;
        e0 e0Var = this.f53724l;
        if (z) {
            x1 x1Var = (x1) this.U.getValue();
            if (x1Var instanceof v1) {
                in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar = ((v1) x1Var).f53902a;
                if (aVar != null) {
                    analyticsData = aVar.f53855i;
                } else {
                    analyticsData = null;
                }
            } else if (x1Var instanceof w1) {
                in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar2 = ((w1) x1Var).b.f53856a;
                if (aVar2 != null) {
                    analyticsData = aVar2.f53855i;
                } else {
                    analyticsData = null;
                }
            } else {
                if (!(x1Var instanceof u1)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                analyticsData = ((u1) x1Var).b.f53855i;
            }
            if (e0Var.f53662h && analyticsData != null) {
                HashMap map = new HashMap();
                Map<String, String> extraData = analyticsData.getExtraData();
                if (extraData != null) {
                    map.putAll(extraData);
                }
                String strF = e0Var.f53659e.f(StoreType.PRIMARY);
                if (strF == null) {
                    strF = "-";
                }
                map.put("storeId", strF);
                map.put("bl", "IM");
                e0Var.b.d(e0Var.b.v(9999, analyticsData.getScreenName(), analyticsData.getClickObjectName(), "-", map));
            }
        } else {
            e0Var.b.d(e0Var.b.s(e0Var.f53656a.f33945h, "click-search", "-", 9999, "-", e0Var.b(false)));
        }
        if (!kotlin.text.x.x(str, "swiggy://stores", false)) {
            str = "swiggy://stores".concat(str);
        }
        in.swiggy.android.listingkit.interfaces.k.v(this.z, "deeplink", str, null, 4);
    }

    public final void b4(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar) {
        aVar.getClass();
        this.f53724l.g("click-share-button", true);
        h3 h3Var = this.f53723k;
        h3Var.getClass();
        String str = aVar.f53851e;
        HashMap map = new HashMap();
        if (((Boolean) ((Lazy) h3Var.f714g).getF87262a()).booleanValue()) {
            String str2 = aVar.f53852f;
            if (str2 == null) {
                str2 = "";
            }
            map.put("shareImageUrl", str2);
        }
        map.put("shareTitle", str == null ? "" : str);
        if (str == null) {
            str = "";
        }
        String str3 = aVar.f53850d;
        if (str3 == null) {
            str3 = "";
        }
        map.put("shareMessage", str.concat(str3));
        String str4 = (String) h3Var.f713f;
        if (str4 == null) {
            str4 = "";
        }
        map.put("shareCacheImagePath", str4);
        String str5 = ((InstamartDiscoveryLandingEntity) h3Var.f709a).f33944g;
        map.put("sharePageType", str5 != null ? str5 : "");
        in.swiggy.android.listingkit.interfaces.k.v(this.z, "share_cta", null, map, 2);
    }

    public final void c4(j jVar, boolean z, boolean z2, boolean z3) {
        this.W1 = jVar;
        kotlinx.coroutines.flow.q0 q0Var = this.U;
        Object value = q0Var.getValue();
        w1 w1Var = value instanceof w1 ? (w1) value : null;
        if (w1Var == null) {
            return;
        }
        d dVarI4 = i4(jVar, z3);
        boolean z4 = dVarI4.f53651g;
        boolean z5 = dVarI4.f53648d;
        if (z4 && !this.a2) {
            this.a2 = true;
            T3().a(new in.swiggy.android.tejas.commons.error.m(), new in.swiggy.android.logging.error.a(this.f53716d.f33945h, "mReferrer"), -2);
            g4();
        } else if (!z4 && !z5 && this.a2) {
            this.a2 = false;
            if (this.p1.isInitialized()) {
                T3().d();
            }
        } else if (z5) {
            this.a2 = false;
        }
        w1 w1Var2 = new w1(w1Var.f53911a, w1Var.b, w1Var.f53912c, z, z && z2, dVarI4);
        q0Var.getClass();
        q0Var.l(null, w1Var2);
    }

    public final void e4() {
        this.E = false;
        this.F = true;
        kotlinx.coroutines.flow.q0 q0Var = this.U;
        Object value = q0Var.getValue();
        u1 u1Var = value instanceof u1 ? (u1) value : null;
        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar = u1Var != null ? u1Var.b : null;
        kotlinx.coroutines.u1 u1Var2 = this.H;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.H = null;
        if (this.p1.isInitialized()) {
            T3().d();
        }
        v1 v1Var = new v1(aVar);
        q0Var.getClass();
        q0Var.l(null, v1Var);
        this.T1.n();
    }

    public final void f4(int i2, in.swiggy.android.tejas.g gVar) {
        g0 g0Var = this.f53725m;
        f0 f0Var = (f0) CollectionsKt.W(i2, g0Var.f53706g);
        if (f0Var != null) {
            EmptyList emptyList = EmptyList.f87280a;
            emptyList.getClass();
            f0Var.f53679e = emptyList;
            f0Var.f53682h = null;
        }
        g0Var.f53710k = Integer.valueOf(i2);
        j jVarE = g0Var.e(null, true, false);
        T3().a(gVar.a(), new in.swiggy.android.logging.error.a(this.f53716d.f33945h, "mReferrer"), gVar.c());
        g4();
        d4(this, jVarE, false, 12);
    }

    public final void g4() {
        kotlinx.coroutines.flow.q0 q0VarF = this.u.F();
        k4(V3((in.swiggy.android.imCart.e0) q0VarF.getValue()));
        kotlinx.coroutines.u1 u1Var = this.H;
        if (u1Var == null || !u1Var.a()) {
            this.H = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartDiscoveryLandingViewModel$startErrorSpacingObservation$1(q0VarF, this, null), 3);
        }
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void h3() {
        this.f53721i.a();
        this.f53722j.f54063a = null;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0316  */
    /* JADX WARN: Multi-variable type inference failed */
    public final d i4(j jVar, boolean z) {
        HashMap mapE;
        boolean z2;
        List listA;
        in.swiggy.android.widget.compose.kit.h0 h0VarO;
        boolean z3;
        List listK0;
        d dVar;
        List list;
        Object next;
        boolean z4;
        int i2 = jVar.b;
        boolean z5 = jVar.f53764f;
        int i3 = 1;
        if (i2 < 0) {
            mapE = null;
        } else {
            String str = jVar.f53763e;
            e0 e0Var = this.f53724l;
            e0Var.getClass();
            Pair pair = new Pair("l2NodePos", String.valueOf(i2 + 1));
            Pair pair2 = new Pair("l2NodeVal", str);
            String strF = e0Var.f53659e.f(StoreType.PRIMARY);
            if (strF == null) {
                strF = e0Var.f53656a.f33940c;
            }
            if (strF == null) {
                strF = "";
            }
            mapE = kotlin.collections.p0.e(pair, pair2, new Pair("storeId", strF));
        }
        this.V1 = mapE;
        in.swiggy.android.instamart.crosssell.core.g gVar = this.C;
        if (z5) {
            listA = EmptyList.f87280a;
            z2 = z5;
        } else {
            List list2 = jVar.f53761c;
            String str2 = jVar.f53762d;
            int i4 = jVar.b;
            ArrayList arrayList = this.y1;
            arrayList.clear();
            f1 f1Var = this.o;
            f1Var.b.clear();
            f1Var.f53688c.clear();
            f1Var.f53689d.clear();
            List list3 = list2;
            kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.s.i(kotlin.sequences.s.m(CollectionsKt.L(list3), new r1(this, i3)), new r1(2)));
            while (fVar.hasNext()) {
                arrayList.add((IMProductWithAnalytics) fVar.next());
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = arrayList2;
            int i5 = 0;
            for (Object obj : list3) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = this.f53716d;
                ArrayList arrayList4 = arrayList3;
                String str3 = instamartDiscoveryLandingEntity.f33945h;
                int i7 = i3;
                String str4 = instamartDiscoveryLandingEntity.b;
                String strF2 = this.f53721i.f(StoreType.PRIMARY);
                if (strF2 == null) {
                    strF2 = instamartDiscoveryLandingEntity.f33940c;
                }
                MapBuilder mapBuilderK = d0.k(str4, strF2, str2);
                boolean z6 = z5;
                Map mapG = kotlin.collections.p0.g(new Pair(kotlin.jvm.internal.q.a(CrossSellItemsEntity.class), "VARIANT_INSTAMART_COLLECTION"), new Pair(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.commons.instamart.grid.models.a.class), "VARIANT_SPLIT_CARD_ITEM"));
                List list4 = instamartDiscoveryLandingEntity.t;
                list4.getClass();
                ArrayList arrayList5 = arrayList;
                f1 f1Var2 = f1Var;
                in.swiggy.android.widget.compose.kit.h0 h0VarG = this.f53719g.g(listingCardEntity, i5, str3, mapBuilderK, mapG, new o(list4, 3), this.V1, arrayList5, this.o, true);
                if (h0VarG != null) {
                    h0VarO = in.swiggy.android.widget.grid.meals.view.di.a.O(h0VarG, defpackage.w.g(i4, i5, "category_listing_", "_"), h0VarG.f69892e);
                    in.swiggy.android.tejas.commons.instamart.grid.models.a aVarX3 = X3(listingCardEntity);
                    if (aVarX3 != null) {
                        f1Var2.h(h0VarO, aVarX3.getItems());
                        ItemWidgetType itemWidgetTypeK = aVarX3.k();
                        List items = aVarX3.getItems();
                        ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(items, 10));
                        Iterator it = items.iterator();
                        while (it.hasNext()) {
                            arrayList6.add(((IMProductWithAnalytics) it.next()).getItem().getUniqueItemId());
                        }
                        gVar.getClass();
                        itemWidgetTypeK.getClass();
                        if (itemWidgetTypeK == ItemWidgetType.VIEW_TYPE_OIC_V4 || itemWidgetTypeK == ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST) {
                            in.swiggy.android.widget.im.cross.sell.compose.factory.b bVar = gVar.f53513e;
                            bVar.getClass();
                            String str5 = h0VarO.f69891d;
                            if (str5 != null) {
                                bVar.f73464c.put(str5, arrayList6);
                                bVar.a();
                            }
                        }
                    }
                } else {
                    h0VarO = null;
                }
                if (h0VarO != null) {
                    arrayList4.add(h0VarO);
                }
                arrayList3 = arrayList4;
                f1Var = f1Var2;
                arrayList = arrayList5;
                i5 = i6;
                i3 = i7;
                z5 = z6;
            }
            z2 = z5;
            listA = arrayList3;
        }
        int i8 = i3;
        int iNextIndex = -1;
        if (z2) {
            listK0 = EmptyList.f87280a;
            z3 = false;
        } else {
            if (z) {
                Object value = this.U.getValue();
                w1 w1Var = value instanceof w1 ? (w1) value : null;
                if (w1Var != null && (dVar = w1Var.f53915f) != null && (list = dVar.f53647c) != null) {
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!(((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.discovery.facets.compose.kit.l));
                    in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) next;
                    if (h0Var != null) {
                        Iterator it3 = listA.iterator();
                        int i9 = 0;
                        while (true) {
                            if (!it3.hasNext()) {
                                i9 = -1;
                                break;
                            }
                            if (((in.swiggy.android.widget.compose.kit.h0) it3.next()).f69889a.getValue() instanceof in.swiggy.android.widget.discovery.facets.compose.kit.l) {
                                break;
                            }
                            i9++;
                        }
                        if (i9 >= 0) {
                            ArrayList arrayList7 = new ArrayList(listA);
                            arrayList7.set(i9, h0Var);
                            listA = arrayList7;
                        }
                    }
                }
            }
            gVar.getClass();
            listA.getClass();
            in.swiggy.android.widget.im.cross.sell.compose.factory.g gVar2 = gVar.f53514f;
            gVar2.getClass();
            gVar2.b = listA;
            in.swiggy.android.widget.im.cross.sell.compose.factory.f fVar2 = gVar2.f73487a;
            if (fVar2 == null) {
                z3 = false;
            } else {
                in.swiggy.android.widget.compose.kit.h0 h0Var2 = fVar2.b;
                Iterator it4 = listA.iterator();
                int i10 = 0;
                while (true) {
                    if (!it4.hasNext()) {
                        i10 = -1;
                        break;
                    }
                    if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it4.next()).f69891d, fVar2.f73486a)) {
                        break;
                    }
                    i10++;
                }
                if (i10 < 0) {
                    h0Var2.v.invoke();
                    gVar2.f73487a = null;
                    z3 = false;
                } else {
                    ListBuilder listBuilderB = kotlin.collections.z.b();
                    int i11 = i10 + 1;
                    z3 = false;
                    listBuilderB.addAll(listA.subList(0, i11));
                    listBuilderB.add(h0Var2);
                    listBuilderB.addAll(listA.subList(i11, listA.size()));
                    listA = kotlin.collections.z.a(listBuilderB);
                }
            }
            listK0 = (!jVar.f53767i || jVar.f53766h) ? listA : CollectionsKt.k0((in.swiggy.android.widget.compose.kit.h0) this.Z1.getF87262a(), listA);
        }
        ArrayList arrayList8 = jVar.f53760a;
        int i12 = jVar.b;
        boolean z7 = jVar.f53764f;
        int i13 = jVar.f53765g;
        boolean z8 = jVar.f53766h;
        if (z7 || z8) {
            z4 = z3;
        } else {
            ListIterator listIterator = listK0.listIterator(listK0.size());
            while (listIterator.hasPrevious()) {
                if (((in.swiggy.android.widget.compose.kit.h0) listIterator.previous()).f69889a.getValue() instanceof in.swiggy.android.widget.discovery.facets.compose.kit.l) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex < 0) {
                z4 = z3;
            } else {
                List listP = CollectionsKt.P(listK0, iNextIndex + 1);
                if (!(listP instanceof Collection) || !listP.isEmpty()) {
                    Iterator it5 = listP.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (!(((in.swiggy.android.widget.compose.kit.h0) it5.next()).f69889a.getValue() instanceof in.swiggy.android.widget.pagination.compose.h)) {
                                z4 = z3;
                            }
                        }
                    }
                }
                z4 = i8;
            }
        }
        return new d(arrayList8, i12, listK0, z7, i13, z8, z4);
    }

    public final void k4(boolean z) {
        Integer numValueOf = Integer.valueOf(this.w.e() + ((Number) this.c1.getF87262a()).intValue() + (z ? ((Number) this.e1.getF87262a()).intValue() : 0));
        kotlinx.coroutines.flow.q0 q0Var = this.X;
        q0Var.getClass();
        q0Var.l(null, numValueOf);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.E = false;
        this.F = false;
        this.J = null;
        LambdaSubscriber lambdaSubscriber = this.I;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        this.I = null;
        kotlinx.coroutines.u1 u1Var = this.H;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.H = null;
        if (this.p1.isInitialized()) {
            in.swiggy.android.compose.instamart.error.b bVarT3 = T3();
            bVarT3.d();
            bVarT3.f33143a.a();
        }
        if (this.f53725m.f53705f) {
            in.swiggy.android.instamart.crosssell.core.g gVar = this.C;
            gVar.b();
            kotlinx.coroutines.u1 u1Var2 = gVar.f53520l;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            kotlinx.coroutines.u1 u1Var3 = gVar.f53521m;
            if (u1Var3 != null) {
                u1Var3.e(null);
            }
            kotlinx.coroutines.u1 u1Var4 = gVar.n;
            if (u1Var4 != null) {
                u1Var4.e(null);
            }
            in.swiggy.android.widget.im.cross.sell.compose.factory.b bVar = gVar.f53513e;
            if (in.swiggy.android.instamart_widgets.di.b.f54525d == bVar.f73466e) {
                in.swiggy.android.instamart_widgets.di.b.f54525d = null;
            }
            bVar.f73463a.clear();
            bVar.b.clear();
            bVar.f73464c.clear();
        }
        this.Z.y3(this.c0);
        in.swiggy.android.widget.list.paging.c0 c0Var = this.T1;
        kotlinx.coroutines.flow.q0 q0Var = c0Var.z;
        kotlinx.coroutines.u1 u1Var5 = c0Var.f74656m;
        if (u1Var5 != null) {
            u1Var5.e(null);
        }
        c0Var.f74656m = null;
        Iterator it = ((Iterable) q0Var.getValue()).iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.widget.compose.kit.h0) it.next()).w.invoke();
        }
        q0Var.k(kotlinx.collections.immutable.implementations.immutableList.g.b);
        f1 f1Var = this.o;
        in.swiggy.android.widget.instamart.item.kit.pdp.a aVar = f1Var.f53687a;
        if (f1Var == aVar.f74444a) {
            aVar.f74444a = null;
        }
        f1Var.f53690e = EmptyList.f87280a;
        f1Var.f53693h = null;
        f1Var.b.clear();
        f1Var.f53688c.clear();
        f1Var.f53689d.clear();
        z1 z1VarU3 = U3();
        kotlinx.coroutines.u1 u1Var6 = z1VarU3.f53943l;
        if (u1Var6 != null) {
            u1Var6.e(null);
        }
        z1VarU3.f53943l = null;
        z1VarU3.f53942k.clear();
        z1VarU3.f53944m = null;
        z1VarU3.f53933a.getClass();
        in.swiggy.android.instamart_tooltip_kit.u.d();
        in.swiggy.android.instamart.discovery.landing.c cVar = (in.swiggy.android.instamart.discovery.landing.c) this.A;
        cVar.f53535c = false;
        cVar.f53536d = false;
        cVar.f53534a.f62804e = false;
        cVar.b.e();
        super.onCleared();
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void y2(in.swiggy.android.tejas.feature.listing.l lVar, WidgetListLoadSource widgetListLoadSource) {
        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar;
        String strA;
        in.swiggy.android.tejas.im.configs.i iVar;
        String strA2;
        j jVarE;
        in.swiggy.android.instamart_base.store.i iVar2;
        ServiceabilityType serviceabilityType;
        ServiceabilityStatus serviceabilityStatus;
        List listJ;
        List list;
        int i2;
        int iIntValue;
        in.swiggy.android.tejas.im.configs.p pVarL;
        in.swiggy.android.tejas.im.configs.p pVarL2;
        InstamartDiscoveryLandingHeaderMode instamartDiscoveryLandingHeaderMode;
        widgetListLoadSource.getClass();
        if (widgetListLoadSource == WidgetListLoadSource.LoadMore) {
            return;
        }
        if (lVar.i().isEmpty() && !this.T1.f74653j.d()) {
            A1(new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL), null, 22), widgetListLoadSource, true);
            return;
        }
        this.E = false;
        this.F = false;
        kotlinx.coroutines.u1 u1Var = this.H;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.H = null;
        if (this.p1.isInitialized()) {
            T3().d();
        }
        List listF = lVar.f();
        if (listF == null) {
            listF = EmptyList.f87280a;
        }
        ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
        com.google.android.gms.dynamic.d dVar = this.f53718f;
        dVar.getClass();
        listF.getClass();
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = this.f53716d;
        instamartDiscoveryLandingEntity.getClass();
        List list2 = listF;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.splitcard.model.a) CollectionsKt.firstOrNull(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (obj2 instanceof in.swiggy.android.tejas.im.configs.i) {
                arrayList2.add(obj2);
            }
        }
        in.swiggy.android.tejas.im.configs.i iVar3 = (in.swiggy.android.tejas.im.configs.i) CollectionsKt.firstOrNull(arrayList2);
        if (aVar2 != null) {
            String title = aVar2.getTitle();
            String strE = aVar2.e();
            GridEntity gridEntity = listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null;
            if (gridEntity == null) {
                instamartDiscoveryLandingHeaderMode = InstamartDiscoveryLandingHeaderMode.Split;
            } else {
                GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                instamartDiscoveryLandingHeaderMode = ((widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) || (widgetItem instanceof GridImageSection) || (widgetItem instanceof GridMediaSection)) ? InstamartDiscoveryLandingHeaderMode.Masthead : InstamartDiscoveryLandingHeaderMode.Split;
            }
            InstamartDiscoveryLandingHeaderMode instamartDiscoveryLandingHeaderMode2 = instamartDiscoveryLandingHeaderMode;
            CTA cta = aVar2.getCta();
            String link = cta != null ? cta.getLink() : null;
            ShareCTA shareCTAD = aVar2.d();
            String link2 = shareCTAD != null ? shareCTAD.getLink() : null;
            ShareCTA shareCTAD2 = aVar2.d();
            String text = shareCTAD2 != null ? shareCTAD2.getText() : null;
            ShareCTA shareCTAD3 = aVar2.d();
            String creativeId = shareCTAD3 != null ? shareCTAD3.getCreativeId() : null;
            AnalyticsData analyticsDataB = aVar2.b();
            CTA cta2 = aVar2.getCta();
            aVar = new in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a(title, strE, link, link2, text, creativeId, analyticsDataB, instamartDiscoveryLandingHeaderMode2, cta2 != null ? cta2.getAnalytics() : null);
        } else {
            aVar = null;
        }
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar3 = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) dVar.b;
        String str = instamartDiscoveryLandingEntity.f33945h;
        in.swiggy.android.imCart.utils.b bVar = (in.swiggy.android.imCart.utils.b) aVar3.f73254a;
        str.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (obj3 instanceof in.swiggy.android.tejas.im.configs.i) {
                arrayList3.add(obj3);
            }
        }
        in.swiggy.android.tejas.im.configs.i iVar4 = (in.swiggy.android.tejas.im.configs.i) CollectionsKt.firstOrNull(arrayList3);
        if (iVar4 == null || (pVarL2 = iVar4.l()) == null || (strA = pVarL2.a()) == null || StringsKt.T(strA)) {
            strA = null;
        }
        in.swiggy.android.discovery.services.b0.f42385e = strA;
        if (iVar3 == null) {
            iVar = null;
        } else {
            bVar.b(iVar3, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar3.b)).f85010f.getValue(), str);
            bVar.c(iVar3.j());
            iVar = iVar3;
        }
        if (iVar3 == null || (pVarL = iVar3.l()) == null || (strA2 = pVarL.a()) == null || StringsKt.T(strA2)) {
            strA2 = null;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list2) {
            HomeConfig homeConfig = (HomeConfig) obj4;
            if (!(homeConfig instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a) && !(homeConfig instanceof in.swiggy.android.tejas.im.configs.i)) {
                arrayList4.add(obj4);
            }
        }
        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.b bVar2 = new in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.b(aVar, iVar, strA2, arrayList4);
        in.swiggy.android.widget.compose.kit.h0 h0Var = (aVar != null ? aVar.f53854h : null) == InstamartDiscoveryLandingHeaderMode.Masthead ? this.x1 : null;
        List listI = lVar.i();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : listI) {
            if (obj5 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                arrayList5.add(obj5);
            }
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.b) CollectionsKt.firstOrNull(arrayList5);
        if (bVar3 != null) {
            this.e2 = bVar3;
        }
        kotlinx.coroutines.u1 u1Var2 = this.X1;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        g0 g0Var = this.f53725m;
        e0 e0Var = g0Var.b;
        boolean z = e0Var.f53662h;
        g0Var.f53710k = null;
        Object objP0 = CollectionsKt.p0(lVar.i());
        in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar4 = objP0 instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.b ? (in.swiggy.android.tejas.feature.listing.splitcard.model.b) objP0 : null;
        if (!g0Var.f53705f || bVar4 == null || bVar4.f() == ViewType.VIEW_HORIZONTAL) {
            g0Var.f53706g = EmptyList.f87280a;
            g0Var.f53707h = -1;
            g0Var.f53711l = null;
            jVarE = null;
        } else {
            g0Var.f53711l = bVar4.getAnalyticsData();
            List<in.swiggy.android.tejas.feature.listing.splitcard.model.f> listA = bVar4.a().a();
            ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(listA, 10));
            for (in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar : listA) {
                String name = fVar.b().getName();
                String strA3 = ((in.swiggy.android.commons.utils.contextservice.b) g0Var.f53702c).A(BusinessLine.Instamart, fVar.b().getImageId());
                String apiEndPoint = fVar.b().getApiEndPoint();
                String filterEndPoint = fVar.b().getFilterEndPoint();
                if (filterEndPoint == null) {
                    filterEndPoint = fVar.b().getApiEndPoint();
                }
                String str2 = filterEndPoint;
                List listE0 = CollectionsKt.E0(fVar.a());
                boolean isFbtDisabled = fVar.b().getIsFbtDisabled();
                String strH = lVar.h();
                String apiEndPoint2 = fVar.b().getApiEndPoint();
                arrayList6.add(new f0(name, strA3, apiEndPoint, str2, listE0, isFbtDisabled, strH, (apiEndPoint2 == null || fVar.a().isEmpty() || StringsKt.T(apiEndPoint2)) ? null : apiEndPoint2));
            }
            g0Var.f53706g = arrayList6;
            Iterator it = bVar4.a().a().iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (((in.swiggy.android.tejas.feature.listing.splitcard.model.f) it.next()).b().getSelected()) {
                    break;
                } else {
                    i3++;
                }
            }
            Integer numValueOf = Integer.valueOf(i3);
            if (i3 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Iterator it2 = bVar4.a().a().iterator();
                int i4 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                        break;
                    } else {
                        if (!((in.swiggy.android.tejas.feature.listing.splitcard.model.f) it2.next()).a().isEmpty()) {
                            i2 = i4;
                            break;
                        }
                        i4++;
                    }
                }
                iIntValue = i2;
            }
            g0Var.f53707h = iIntValue;
            AnalyticsData analyticsData = g0Var.f53711l;
            List list3 = g0Var.f53706g;
            ArrayList arrayList7 = new ArrayList(kotlin.collections.b0.q(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList7.add(((f0) it3.next()).f53676a);
            }
            in.swiggy.android.instamart_base.store.m mVarG = g0Var.f53703d.G();
            String strC = mVarG != null ? mVarG.c(StoreType.PRIMARY) : null;
            String str3 = strC == null ? "" : strC;
            if (z && !arrayList7.isEmpty()) {
                int i5 = 0;
                for (Object obj6 : arrayList7) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    e0Var.f(analyticsData, "impression-l2-node", (String) obj6, i6, str3, false);
                    i5 = i6;
                }
                e0Var.e((String) CollectionsKt.U(arrayList7), analyticsData);
            }
            f0 f0Var = (f0) CollectionsKt.W(g0Var.f53707h, g0Var.f53706g);
            if (f0Var != null) {
                AnalyticsData analyticsData2 = g0Var.f53711l;
                String str4 = f0Var.f53676a;
                str4.getClass();
                if (z) {
                    e0Var.e(str4, analyticsData2);
                }
                e0Var.d(g0Var.f53711l, f0Var.f53679e);
            }
            jVarE = g0Var.e(null, g0Var.f53707h < 0, false);
        }
        this.W1 = jVarE;
        if (jVarE != null) {
            ((in.swiggy.android.discovery.splitpage.b) this.C0.getF87262a()).c(false);
        }
        w1 w1Var = new w1(lVar, bVar2, h0Var, false, false, jVarE != null ? i4(jVarE, false) : null);
        kotlinx.coroutines.flow.q0 q0Var = this.U;
        q0Var.getClass();
        q0Var.l(null, w1Var);
        ((in.swiggy.android.instamart.discovery.landing.c) this.A).b(lVar);
        int i7 = g0Var.f53707h;
        Integer numValueOf2 = Integer.valueOf(i7);
        f0 f0Var2 = (f0) CollectionsKt.W(i7, g0Var.f53706g);
        if (f0Var2 == null || (list = f0Var2.f53679e) == null || !list.isEmpty()) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            S3(g0Var.g(numValueOf2.intValue(), false));
        }
        W3("success");
        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar4 = bVar2.f53856a;
        boolean z2 = (aVar4 != null ? aVar4.f53850d : null) != null;
        String str5 = aVar4 != null ? aVar4.f53848a : null;
        if (str5 == null) {
            str5 = "";
        }
        e0 e0Var2 = this.f53724l;
        boolean z3 = e0Var2.f53662h;
        e0Var2.f53663i = lVar.h();
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity2 = e0Var2.f53656a;
        if (!e0Var2.f53664j) {
            e0Var2.f53664j = true;
            Pair pair = new Pair("bl", "IM");
            String strF = e0Var2.f53659e.f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "-";
            }
            LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(pair, new Pair("storeId", strF));
            if (z3) {
                linkedHashMapI.put("pageType", "IM_reorder");
            } else if (!StringsKt.T(instamartDiscoveryLandingEntity2.b)) {
                linkedHashMapI.put("collectionId", instamartDiscoveryLandingEntity2.b);
            }
            e0Var2.b.p(e0Var2.b.v(9999, instamartDiscoveryLandingEntity2.f33945h, "screen-view", "-", linkedHashMapI));
        }
        if (!e0Var2.f53666l && !StringsKt.T(instamartDiscoveryLandingEntity2.f33939a)) {
            e0Var2.f53666l = true;
            in.swiggy.android.tejas.im.configs.i iVar5 = bVar2.b;
            in.swiggy.android.instamart_base.store.l lVar2 = (iVar5 == null || (listJ = iVar5.j()) == null) ? null : (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(listJ);
            e0Var2.f53660f.b(instamartDiscoveryLandingEntity2.f33939a, instamartDiscoveryLandingEntity2.f33945h, (lVar2 == null || (serviceabilityStatus = lVar2.f54248f) == null) ? null : serviceabilityStatus.name(), (lVar2 == null || (serviceabilityType = lVar2.f54249g) == null) ? null : serviceabilityType.name(), (lVar2 == null || (iVar2 = lVar2.f54251i) == null) ? null : iVar2.f54238a);
        }
        if (!z3) {
            in.swiggy.android.analytics.impl.a aVar5 = e0Var2.f53657c;
            in.swiggy.android.repositories.interfaces.a aVar6 = e0Var2.f53658d;
            if (!e0Var2.f53665k) {
                e0Var2.f53665k = true;
                String str6 = instamartDiscoveryLandingEntity2.b;
                in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) aVar6;
                aVar5.j("instamart_collection", kotlin.collections.p0.e(new Pair("collection_id", str6), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME, str5), new Pair("sid", fVar2.G()), new Pair("tid", fVar2.K()), new Pair("swuid", fVar2.J())));
                aVar5.k("IM Collection Viewed", kotlin.collections.p0.e(new Pair("Name", str5), new Pair("Collection ID", str6), new Pair("swuid", fVar2.J())));
            }
        }
        if (z2) {
            e0Var2.g("impression-share-button", false);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new InstamartDiscoveryLandingViewModel$onLoadSucceeded$3(this, bVar2, null), 3);
    }
}
