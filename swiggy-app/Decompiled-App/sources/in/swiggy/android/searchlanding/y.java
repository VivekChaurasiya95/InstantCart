package in.swiggy.android.searchlanding;

import androidx.camera.camera2.internal.u1;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.search.a0;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends in.swiggy.android.searchcommons.s implements in.swiggy.android.imCart.listeners.b {
    public final AppType A;
    public final u1 A0;
    public final boolean A1;
    public final a0 B;
    public final in.swiggy.android.feature.search.y C;
    public kotlinx.coroutines.u1 C0;
    public final boolean C1;
    public in.swiggy.android.commons.utils.contextservice.c D;
    public dagger.b E;
    public dagger.b F;
    public dagger.b G;
    public dagger.b H;
    public in.swiggy.android.lottieloader.k I;
    public in.swiggy.android.analytics.interfaces.a J;
    public dagger.a K;
    public dagger.a L;
    public dagger.a M;
    public IFeatureFlags N;
    public final Lazy O;
    public boolean P;
    public boolean Q;
    public u R;
    public in.swiggy.android.searchlanding.recents.e S;
    public final in.swiggy.android.pagination.d T;
    public final boolean T1;
    public boolean U;
    public kotlinx.coroutines.u1 U1;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public boolean c0;
    public boolean c1;
    public final Lazy e1;
    public in.swiggy.android.payment.utility.placeorder.e g1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f63782l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f63783m;
    public final Function1 n;
    public final Function0 o;
    public final Function0 p;
    public boolean p0;
    public final boolean p1;
    public final r1 q;
    public final Function1 r;
    public final Function1 s;
    public final Function2 t;
    public final Function1 u;
    public final SearchEntryPoint v;
    public final ArrayList w;
    public final Function1 x;
    public final boolean x1;
    public final g y;
    public final boolean y1;
    public final Function1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(boolean z, boolean z2, Function1 function1, Function1 function2, Function0 function0, Function0 function3, r1 r1Var, Function1 function4, Function1 function5, Function2 function6, Function1 function7, SearchEntryPoint searchEntryPoint, ArrayList arrayList, Function1 function8, g gVar, Function1 function9, ThemeType themeType, AppType appType, a0 a0Var, in.swiggy.android.feature.search.y yVar) {
        super(function1, ThemeType.LIGHT);
        gVar.getClass();
        themeType.getClass();
        appType.getClass();
        this.f63782l = z;
        this.f63783m = z2;
        this.n = function2;
        this.o = function0;
        this.p = function3;
        this.q = r1Var;
        this.r = function4;
        this.s = function5;
        this.t = function6;
        this.u = function7;
        this.v = searchEntryPoint;
        this.w = arrayList;
        this.x = function8;
        this.y = gVar;
        this.z = function9;
        this.A = appType;
        this.B = a0Var;
        this.C = yVar;
        this.O = LazyKt.lazy(new x(this, 1));
        ArrayList arrayList2 = this.f63529j;
        String entryPointName = searchEntryPoint.getEntryPointName();
        entryPointName.getClass();
        this.T = new in.swiggy.android.pagination.d(arrayList2, entryPointName.equals(OrderInfo.JOB_TYPE_INSTAMART) ? BusinessLine.Instamart : BusinessLine.Food, new SearchLandingViewModel$paginationDelegate$1(0, this, y.class, "loadMore", "loadMore()V", 0), new SearchLandingViewModel$paginationDelegate$2(0, this, y.class, "makeAPICall", "makeAPICall()V", 0), null);
        this.V = true;
        this.p0 = true;
        this.A0 = new u1(8);
        this.e1 = LazyKt.lazy(new in.swiggy.android.pnrscan_kit.l(22));
        this.p1 = searchEntryPoint == SearchEntryPoint.INSTAMART;
        this.x1 = searchEntryPoint == SearchEntryPoint.DINEOUT;
        this.y1 = searchEntryPoint == SearchEntryPoint.EVENTS;
        this.A1 = searchEntryPoint == SearchEntryPoint.FOOD;
        this.C1 = searchEntryPoint == SearchEntryPoint.IRCTC_FOOD_SCREEN;
        this.T1 = searchEntryPoint == SearchEntryPoint.GIFTING;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void R3() {
        this.P = true;
        kotlinx.coroutines.u1 u1Var = this.C0;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    @Override // in.swiggy.android.searchcommons.s
    public final List X3(HashMap map) {
        ScreenName screenName;
        IFeatureFlags iFeatureFlags = this.N;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(iFeatureFlags);
        if (this.p1) {
            return zA ? z.c(new in.swiggy.android.searchcommons.t()) : z.c(new l());
        }
        if (zA) {
            return z.c(new in.swiggy.android.searchcommons.t());
        }
        if (com.bumptech.glide.d.h0(this.A)) {
            screenName = ScreenName.SEARCH_LANDING_TOING;
        } else if (this.x1) {
            screenName = ScreenName.SEARCH_LANDING_DINEOUT;
        } else if (this.y1) {
            screenName = ScreenName.DO_EVENTS;
        } else if (this.A1) {
            screenName = ScreenName.SEARCH_LANDING_FOOD;
        } else {
            screenName = this.T1 ? ScreenName.GIFTING : ScreenName.SEARCH_LANDING;
        }
        in.swiggy.android.lottieloader.k kVar = this.I;
        if (kVar != null) {
            return z.c(kVar.a(screenName, -1, new in.swiggy.android.pnrscan_kit.l(21)));
        }
        Intrinsics.l("lottieLoaderFactory");
        throw null;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final List Y3(boolean z) {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void b4(int i2) {
        this.X = i2;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void c4(in.swiggy.koordinates.core.e eVar) {
        eVar.getClass();
        r4();
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void d4(int i2) {
        this.W = i2;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void e4() {
        if (this.P && !(this.q.p() instanceof y)) {
            this.P = false;
            return;
        }
        super.e4();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.D;
        if (cVar == null) {
            Intrinsics.l("contextServices");
            throw null;
        }
        ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(y.class, V3().getString(p.announce_search_page_content_description));
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void f4(int i2) {
        this.Y = i2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.p1) {
            in.swiggy.android.analytics.interfaces.a aVar = this.J;
            if (aVar == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            if (aVar == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            dagger.a aVar2 = this.K;
            if (aVar2 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            Object obj = aVar2.get();
            obj.getClass();
            String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "";
            }
            Pair pair = new Pair("storeId", strF);
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            aVar.p(aVar.v(9999, "store-menu-pre-search-instamart", "screen-view", "-", p0.g(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(this.w)), new Pair("bl", "IM"))));
        }
        dagger.b bVar = this.G;
        if (bVar == null) {
            Intrinsics.l("paginationDelegateMembersInjector");
            throw null;
        }
        bVar.injectMembers(this.T);
        this.q.s(this);
        Function1 function1 = this.n;
        SearchEntryPoint searchEntryPoint = this.v;
        this.S = new in.swiggy.android.searchlanding.recents.e(function1, searchEntryPoint);
        dagger.b bVar2 = this.F;
        if (bVar2 == null) {
            Intrinsics.l("searchRecentViewModelMembersInjector");
            throw null;
        }
        bVar2.injectMembers(o4());
        o4().init();
        dagger.b bVar3 = this.H;
        if (bVar3 == null) {
            Intrinsics.l("preSearchPMMViewModelMembersInjector");
            throw null;
        }
        bVar3.injectMembers((in.swiggy.android.searchlanding.pmm.b) this.e1.getF87262a());
        in.swiggy.android.searchlanding.recents.e eVarO4 = o4();
        SearchLandingViewModel$init$1 searchLandingViewModel$init$1 = new SearchLandingViewModel$init$1(2, this, y.class, "clearOrAppendItems", "clearOrAppendItems(Ljava/util/List;Z)V", 0);
        SearchLandingViewModel$init$2 searchLandingViewModel$init$2 = new SearchLandingViewModel$init$2(1, this, y.class, "handlePagination", "handlePagination(Lin/swiggy/android/tejas/feature/listing/ListingResponse;)V", 0);
        SearchLandingViewModel$init$3 searchLandingViewModel$init$3 = new SearchLandingViewModel$init$3(1, this, y.class, "initiatePmm", "initiatePmm(Lin/swiggy/android/tejas/feature/listing/mastheadsearch/model/MastHeadSearchEntity;)V", 0);
        Function1 function2 = this.r;
        Function2 function3 = this.t;
        Function1 function4 = this.u;
        ArrayList arrayList = this.w;
        Function1 function5 = this.x;
        this.R = new u(eVarO4, searchLandingViewModel$init$1, searchLandingViewModel$init$2, function2, searchLandingViewModel$init$3, function3, function4, arrayList, function5, this.y, function5, this.B);
        dagger.b bVar4 = this.E;
        if (bVar4 == null) {
            Intrinsics.l("searchLandingDataProviderMembersInjector");
            throw null;
        }
        bVar4.injectMembers(p4());
        if (searchEntryPoint.getIsPreSearchRemoval() && searchEntryPoint != SearchEntryPoint.INSTAMART) {
            t4(false);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLandingViewModel$init$4(this, null), 3);
        } else {
            s4();
            t4(false);
            p4().b(searchEntryPoint, null);
        }
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void j4() {
        this.P = false;
        super.j4();
        if (this.R != null) {
            W3().t(Integer.valueOf(U3()));
            this.V = true;
            SearchEntryPoint searchEntryPoint = this.v;
            boolean isPreSearchRemoval = searchEntryPoint.getIsPreSearchRemoval();
            boolean z = this.p1;
            if (isPreSearchRemoval || (z && (!this.f63529j.isEmpty() || this.U))) {
                t4(false);
                if (z || searchEntryPoint.getIsPreSearchRemoval()) {
                    this.U1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLandingViewModel$updateRecentSearchesList$1(this, null), 3);
                }
            } else {
                this.U = true;
                this.c1 = false;
                s4();
                t4(false);
                p4().b(searchEntryPoint, null);
            }
            if (this.Q) {
                r4();
                this.Q = false;
            }
        }
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void k4() {
        this.P = true;
        kotlinx.coroutines.u1 u1Var = this.C0;
        if (u1Var != null) {
            u1Var.e(null);
        }
        super.k4();
    }

    public final void l4(List list, boolean z) {
        Object obj;
        list.getClass();
        this.Z = this.f63529j.size();
        this.U = false;
        in.swiggy.android.pagination.d dVar = this.T;
        boolean z2 = this.p1;
        if (z && !this.V) {
            dVar.c();
            if (z2) {
                this.c0 = true;
            }
            in.swiggy.android.searchcommons.s.Z3(this, this.f63529j, this.Y, this.W, Integer.valueOf(this.X), 32);
            return;
        }
        if (this.V) {
            if (!q4() || z) {
                obj = list;
            } else {
                u1 u1Var = this.A0;
                u1Var.getClass();
                ArrayList arrayList = new ArrayList(list);
                f0.A(arrayList, new in.swiggy.android.feature.explicitSignals.helpers.c((in.swiggy.android.mvvm.base.a) u1Var.f1239d, 1));
                f fVar = (f) u1Var.f1238c;
                in.swiggy.android.mvvm.base.a aVar = null;
                if (fVar.equals(d.f63667a)) {
                    u1Var.f1239d = null;
                } else if (fVar.equals(e.f63668a)) {
                    b bVar = new b();
                    u1Var.f1239d = null;
                    aVar = bVar;
                } else if (!(fVar instanceof c)) {
                    androidx.work.impl.model.p.j();
                    return;
                } else {
                    aVar = ((c) fVar).f63666a;
                    u1Var.f1239d = aVar;
                }
                if (aVar != null) {
                    int size = arrayList.size();
                    if (1 <= size) {
                        size = 1;
                    }
                    arrayList.add(size, aVar);
                }
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.P(arrayList, aVar != null);
                obj = arrayList;
            }
            if (!z2 || ((Boolean) this.p.invoke()).booleanValue()) {
                this.f63529j.clear();
                this.f63529j.addAll((Collection) obj);
                e4();
                in.swiggy.android.pagination.d.e(this.T, false, null, 0, null, null, false, 0, 0, 0, 510);
            } else {
                this.g1 = new in.swiggy.android.payment.utility.placeorder.e(8, this, obj);
            }
            this.c1 = !z;
        } else {
            ArrayList arrayList2 = this.f63529j;
            if (z2) {
                arrayList2.addAll(list);
                if (this.c0) {
                    this.c0 = false;
                    in.swiggy.android.searchcommons.s.Z3(this, this.f63529j, this.Y, this.W, Integer.valueOf(this.X), 32);
                    in.swiggy.android.pagination.d.e(this.T, false, null, 0, null, null, false, 0, 0, 0, 510);
                } else {
                    in.swiggy.android.pagination.d.e(this.T, false, null, 0, null, null, false, 0, 0, 0, 510);
                    in.swiggy.android.searchcommons.s.Z3(this, list, 0, 0, null, 30);
                }
            } else {
                arrayList2.addAll(list);
                in.swiggy.android.pagination.d.e(this.T, false, null, 0, null, null, false, 0, 0, 0, 510);
                in.swiggy.android.searchcommons.s.Z3(this, this.f63529j, this.Y, this.W, Integer.valueOf(this.X), 32);
            }
        }
        if ((this.q.p() instanceof y) && this.v.getIsPreSearchRemoval()) {
            W3().t(Integer.valueOf(V3().a(in.swiggy.android.commonsui.ui.f.transparent)));
        } else {
            W3().t(Integer.valueOf(U3()));
        }
        int size2 = this.f63529j.size();
        if (z2 && dVar.f61614k) {
            if (this.Z == size2 || in.swiggy.android.pagination.d.a(this.f63529j) < 2) {
                int size3 = this.f63529j.size();
                if (size3 < 1) {
                    size3 = 1;
                }
                dVar.f(size3, true);
            }
        }
    }

    public final void m4(String str) {
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            return;
        }
        kotlinx.coroutines.u1 u1Var = this.U1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLandingViewModel$clearRecentSearchesFromDB$1(this, str, null), 3);
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        if (this.p1) {
            for (in.swiggy.android.mvvm.base.a aVar : CollectionsKt.E0(this.f63529j)) {
                if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                    ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
                }
            }
        }
    }

    public final void n4(BusinessLine businessLine) {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchLandingViewModel$fetchRecentSearches$1(businessLine, this, null), 3);
    }

    public final in.swiggy.android.searchlanding.recents.e o4() {
        in.swiggy.android.searchlanding.recents.e eVar = this.S;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("recentViewModel");
        throw null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.f63530k.dispose();
        super.onCleared();
    }

    public final u p4() {
        u uVar = this.R;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.l("searchLandingDataProvider");
        throw null;
    }

    public final boolean q4() {
        if (this.A1 || this.C1) {
            IFeatureFlags iFeatureFlags = this.N;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_food_ai_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                return true;
            }
        }
        return false;
    }

    public final void r4() {
        this.V = true;
        this.c0 = false;
        this.c1 = false;
        this.T.g();
        s4();
        this.U = true;
        t4(true);
        p4().b(this.v, null);
    }

    public final void s4() {
        W3().t(Integer.valueOf(U3()));
        h4(false);
    }

    public final void t4(boolean z) {
        if (q4()) {
            kotlinx.coroutines.u1 u1Var = this.C0;
            if (u1Var == null || !u1Var.a()) {
                u1 u1Var2 = this.A0;
                if (z) {
                    u1Var2.getClass();
                } else if (u1Var2.b) {
                    return;
                }
                String str = (String) this.C.invoke();
                u1Var2.b = false;
                u1Var2.f1238c = e.f63668a;
                if (this.c1 && !this.P && u1Var2.e(this.f63529j)) {
                    e4();
                }
                this.C0 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new SearchLandingViewModel$startIdeasForYouRequest$1(this, str, null), 2);
            }
        }
    }
}
