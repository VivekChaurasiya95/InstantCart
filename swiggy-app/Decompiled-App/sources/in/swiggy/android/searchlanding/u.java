package in.swiggy.android.searchlanding;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.search.a0;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
public final class u {
    public in.swiggy.android.tejas.feature.listing.searchbarhint.model.b A;
    public in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b B;
    public final Lazy C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchlanding.recents.e f63756a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f63757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f63758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f63759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function2 f63760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f63761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f63762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f63763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f63764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f63765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f63766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.searchlandingkit.repository.a f63767m;
    public in.swiggy.android.searchlanding.repository.a n;
    public in.swiggy.koordinates.compass.core.b o;
    public in.swiggy.android.viewmodelfactoryutils.l p;
    public q q;
    public SharedPreferences r;
    public in.swiggy.android.instamart.repository.k s;
    public in.swiggy.android.instamart.store.j t;
    public dagger.a u;
    public dagger.a v;
    public in.swiggy.android.imCart.y w;
    public IFeatureFlags x;
    public dagger.a y;
    public final ArrayList z;

    public u(in.swiggy.android.searchlanding.recents.e eVar, Function2 function2, Function1 function1, Function1 function3, Function1 function4, Function2 function5, Function1 function6, ArrayList arrayList, Function1 function7, g gVar, Function1 function8, a0 a0Var) {
        function3.getClass();
        function5.getClass();
        function6.getClass();
        gVar.getClass();
        a0Var.getClass();
        this.f63756a = eVar;
        this.b = function2;
        this.f63757c = function1;
        this.f63758d = function3;
        this.f63759e = function4;
        this.f63760f = function5;
        this.f63761g = function6;
        this.f63762h = arrayList;
        this.f63763i = function7;
        this.f63764j = gVar;
        this.f63765k = function8;
        this.f63766l = a0Var;
        this.z = new ArrayList();
        this.C = LazyKt.lazy(new r(this, 1));
    }

    public static Object d(u uVar, SearchEntryPoint searchEntryPoint, BusinessLine businessLine, AppType appType, SuspendLambda suspendLambda, int i2) throws Throwable {
        if ((i2 & 2) != 0) {
            businessLine = null;
        }
        BusinessLine businessLine2 = businessLine;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Object objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new SearchLandingDataProvider$fetchRecentSearches$2(uVar, businessLine2, appType, searchEntryPoint, null), suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static HashMap h() {
        HashMap map = new HashMap();
        map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class), WidgetVariant.VARIANT_V2);
        map.put(kotlin.jvm.internal.q.a(InlineBannerEntity.class), WidgetVariant.VARIANT_INSTAMART_SEARCH);
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        SearchLandingDataProvider$fetchIdeasForYou$1 searchLandingDataProvider$fetchIdeasForYou$1;
        Object next;
        if (continuationImpl instanceof SearchLandingDataProvider$fetchIdeasForYou$1) {
            searchLandingDataProvider$fetchIdeasForYou$1 = (SearchLandingDataProvider$fetchIdeasForYou$1) continuationImpl;
            int i2 = searchLandingDataProvider$fetchIdeasForYou$1.f63618c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchLandingDataProvider$fetchIdeasForYou$1.f63618c = i2 - Integer.MIN_VALUE;
            } else {
                searchLandingDataProvider$fetchIdeasForYou$1 = new SearchLandingDataProvider$fetchIdeasForYou$1(this, continuationImpl);
            }
        } else {
            searchLandingDataProvider$fetchIdeasForYou$1 = new SearchLandingDataProvider$fetchIdeasForYou$1(this, continuationImpl);
        }
        SearchLandingDataProvider$fetchIdeasForYou$1 searchLandingDataProvider$fetchIdeasForYou$2 = searchLandingDataProvider$fetchIdeasForYou$1;
        Object objL = searchLandingDataProvider$fetchIdeasForYou$2.f63617a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchLandingDataProvider$fetchIdeasForYou$2.f63618c;
        if (i3 == 0) {
            kotlin.l.b(objL);
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) g()).f85010f.getValue()).f84864a;
            in.swiggy.android.searchlanding.repository.a aVar = this.n;
            if (aVar == null) {
                Intrinsics.l("preSearchRepository");
                throw null;
            }
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            searchLandingDataProvider$fetchIdeasForYou$2.f63618c = 1;
            MarketPlace marketplace = MarketPlaces.FOOD.getMarketplace();
            objL = aVar.f63753a.l(d2, d3, new in.swiggy.android.tejas.feature.search.request.a(z.c(marketplace), str, marketplace.getBusinessLineId()), searchLandingDataProvider$fetchIdeasForYou$2);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objL);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objL;
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            q qVar = this.q;
            if (qVar == null) {
                Intrinsics.l("eventLogger");
                throw null;
            }
            in.swiggy.android.tejas.commons.error.s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
            sVarA.getClass();
            qVar.b(false, sVarA, p0.c());
            return null;
        }
        List listI = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()).i();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) next;
            if (bVar.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES && !bVar.a().e().isEmpty()) {
                break;
            }
        }
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2 = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) next;
        if (bVar2 == null) {
            return null;
        }
        in.swiggy.android.viewmodelfactoryutils.l lVar = this.p;
        if (lVar != null) {
            return in.swiggy.android.viewmodelfactoryutils.e.b(lVar, 2, bVar2, EmptyList.f87280a, h(), BusinessLine.Food, new r(this, 0), null, 64);
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    public final void b(SearchEntryPoint searchEntryPoint, String str) {
        searchEntryPoint.getClass();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.internal.m.f88127a), null, null, new SearchLandingDataProvider$fetchLandingItemViewModel$1(this, null), 3);
        kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new SearchLandingDataProvider$fetchLandingItemViewModel$2(this, searchEntryPoint, str, null), 3);
    }

    public final Object c(SearchEntryPoint searchEntryPoint, SuspendLambda suspendLambda) {
        if (searchEntryPoint != SearchEntryPoint.GIFTING) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            return kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new SearchLandingDataProvider$getRecentDataFromLocalStorage$2(searchEntryPoint, this, null), suspendLambda);
        }
        Function1 function1 = this.f63765k;
        if (function1 != null) {
            function1.invoke(new Integer(8));
        }
        g gVar = this.f63764j;
        if (!gVar.o) {
            return EmptyList.f87280a;
        }
        in.swiggy.android.overlays.preSearchOverlay.d dVar = gVar.n;
        if (dVar == null) {
            Intrinsics.l("preSearchSuggestions");
            throw null;
        }
        ArrayList<in.swiggy.android.overlays.preSearchOverlay.c> arrayList = dVar.b;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (in.swiggy.android.overlays.preSearchOverlay.c cVar : arrayList) {
            String str = cVar.b;
            String str2 = cVar.f61441a;
            in.swiggy.android.overlays.preSearchOverlay.d dVar2 = gVar.n;
            if (dVar2 == null) {
                Intrinsics.l("preSearchSuggestions");
                throw null;
            }
            String str3 = dVar2.f61443c;
            if (dVar2 == null) {
                Intrinsics.l("preSearchSuggestions");
                throw null;
            }
            int i2 = dVar2.f61444d;
            str.getClass();
            str2.getClass();
            str3.getClass();
            arrayList2.add(new in.swiggy.android.searchlandingkit.model.a(null, str, "", str3, null, new Date(), str2, Integer.valueOf(i2), null, 257));
        }
        return arrayList2;
    }

    public final String e(StoreType storeType) {
        in.swiggy.android.imCart.y yVar = this.w;
        if (yVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        e0 cart = yVar.getCart();
        if (cart instanceof c0) {
            return in.swiggy.android.discovery.viewmodels.l.L(((c0) cart).f52017a.f52260a).c(storeType);
        }
        return null;
    }

    public final IFeatureFlags f() {
        IFeatureFlags iFeatureFlags = this.x;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.koordinates.compass.core.b g() {
        in.swiggy.koordinates.compass.core.b bVar = this.o;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object i(in.swiggy.android.tejas.feature.listing.l lVar, SearchEntryPoint searchEntryPoint, boolean z, boolean z2, ContinuationImpl continuationImpl) throws Throwable {
        SearchLandingDataProvider$handleLandingResponse$1 searchLandingDataProvider$handleLandingResponse$1;
        boolean z3;
        ArrayList arrayList;
        boolean z4;
        SearchEntryPoint searchEntryPoint2;
        List listF;
        Object next;
        if (continuationImpl instanceof SearchLandingDataProvider$handleLandingResponse$1) {
            searchLandingDataProvider$handleLandingResponse$1 = (SearchLandingDataProvider$handleLandingResponse$1) continuationImpl;
            int i2 = searchLandingDataProvider$handleLandingResponse$1.f63645g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchLandingDataProvider$handleLandingResponse$1.f63645g = i2 - Integer.MIN_VALUE;
            } else {
                searchLandingDataProvider$handleLandingResponse$1 = new SearchLandingDataProvider$handleLandingResponse$1(this, continuationImpl);
            }
        } else {
            searchLandingDataProvider$handleLandingResponse$1 = new SearchLandingDataProvider$handleLandingResponse$1(this, continuationImpl);
        }
        SearchLandingDataProvider$handleLandingResponse$1 searchLandingDataProvider$handleLandingResponse$2 = searchLandingDataProvider$handleLandingResponse$1;
        Object obj = searchLandingDataProvider$handleLandingResponse$2.f63643e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchLandingDataProvider$handleLandingResponse$2.f63645g;
        if (i3 == 0) {
            kotlin.l.b(obj);
            ArrayList arrayList2 = new ArrayList();
            List listI = lVar.i();
            ((SearchLandingViewModel$init$2) this.f63757c).invoke(lVar);
            if ((searchEntryPoint == SearchEntryPoint.INSTAMART) && ((Boolean) this.C.getF87262a()).booleanValue() && (listF = lVar.f()) != null && !listF.isEmpty()) {
                Iterator it = listF.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.im.configs.i));
                in.swiggy.android.tejas.im.configs.i iVar = next instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next : null;
                if (iVar != null && !iVar.j().isEmpty()) {
                    dagger.a aVar = this.y;
                    if (aVar == null) {
                        Intrinsics.l("instamartPageUseCase");
                        throw null;
                    }
                    ((in.swiggy.android.imCart.utils.b) aVar.get()).b(iVar, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) g()).f85010f.getValue(), "store-menu-pre-search-instamart");
                    dagger.a aVar2 = this.y;
                    if (aVar2 == null) {
                        Intrinsics.l("instamartPageUseCase");
                        throw null;
                    }
                    ((in.swiggy.android.imCart.utils.b) aVar2.get()).c(iVar.j());
                }
            }
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            j0 j0VarE = kotlinx.coroutines.n.e(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new SearchLandingDataProvider$handleLandingResponse$2(this, listI, arrayList2, searchEntryPoint, null), 3);
            searchLandingDataProvider$handleLandingResponse$2.f63640a = searchEntryPoint;
            searchLandingDataProvider$handleLandingResponse$2.b = arrayList2;
            searchLandingDataProvider$handleLandingResponse$2.f63641c = z;
            z3 = z2;
            searchLandingDataProvider$handleLandingResponse$2.f63642d = z3;
            searchLandingDataProvider$handleLandingResponse$2.f63645g = 1;
            Object objW = j0VarE.w(searchLandingDataProvider$handleLandingResponse$2);
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objW != coroutineSingletons) {
                arrayList = arrayList2;
                z4 = z;
                searchEntryPoint2 = searchEntryPoint;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z3 = searchLandingDataProvider$handleLandingResponse$2.f63642d;
        z4 = searchLandingDataProvider$handleLandingResponse$2.f63641c;
        ArrayList arrayList3 = searchLandingDataProvider$handleLandingResponse$2.b;
        SearchEntryPoint searchEntryPoint3 = searchLandingDataProvider$handleLandingResponse$2.f63640a;
        kotlin.l.b(obj);
        searchEntryPoint2 = searchEntryPoint3;
        arrayList = arrayList3;
        boolean z5 = z3;
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        SearchLandingDataProvider$handleLandingResponse$3 searchLandingDataProvider$handleLandingResponse$3 = new SearchLandingDataProvider$handleLandingResponse$3(searchEntryPoint2, this, z4, z5, arrayList, null);
        searchLandingDataProvider$handleLandingResponse$2.f63640a = null;
        searchLandingDataProvider$handleLandingResponse$2.b = null;
        searchLandingDataProvider$handleLandingResponse$2.f63641c = z4;
        searchLandingDataProvider$handleLandingResponse$2.f63642d = z5;
        searchLandingDataProvider$handleLandingResponse$2.f63645g = 2;
        Object objD = kotlinx.coroutines.n.D(dVar, searchLandingDataProvider$handleLandingResponse$3, searchLandingDataProvider$handleLandingResponse$2);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }

    public final Object j(SuspendLambda suspendLambda) {
        String value = f().getValue("pre_search_new_ui_enabled");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (!value.equals("true")) {
            this.f63756a.d();
            return kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new SearchLandingDataProvider$onApiResponseFailure$3(this, null), suspendLambda);
        }
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) this.f63761g.invoke(this.z);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new SearchLandingDataProvider$onApiResponseFailure$2(this, aVar, null), suspendLambda);
    }
}
