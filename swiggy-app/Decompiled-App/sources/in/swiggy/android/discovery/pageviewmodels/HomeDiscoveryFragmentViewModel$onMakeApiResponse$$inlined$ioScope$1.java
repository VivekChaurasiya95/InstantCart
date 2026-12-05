package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42169a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.a f42170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.l f42171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f42172e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1(kotlin.coroutines.d dVar, c0 c0Var, in.swiggy.android.tejas.feature.home.model.configs.a aVar, in.swiggy.android.tejas.feature.listing.l lVar, in.swiggy.koordinates.core.e eVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f42170c = aVar;
        this.f42171d = lVar;
        this.f42172e = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1 homeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1 = new HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1(dVar, this.b, this.f42170c, this.f42171d, this.f42172e);
        homeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1.f42169a = obj;
        return homeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.mndutils.g gVarK4 = this.b.k4();
        this.f42170c.getClass();
        in.swiggy.android.tejas.feature.listing.l lVar = this.f42171d;
        lVar.getClass();
        in.swiggy.koordinates.core.e eVar = this.f42172e;
        eVar.getClass();
        if (lVar.e()) {
            List listI = lVar.i();
            ArrayList arrayList = new ArrayList();
            Iterator it = listI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair pairA = in.swiggy.android.mndutils.g.a((ListingCardEntity) it.next());
                String str = pairA != null ? (String) pairA.f87263a : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            List listI2 = lVar.i();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listI2.iterator();
            while (it2.hasNext()) {
                Pair pairA2 = in.swiggy.android.mndutils.g.a((ListingCardEntity) it2.next());
                String str2 = pairA2 != null ? (String) pairA2.b : null;
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            String strH = lVar.h();
            if (strH == null) {
                strH = "";
            }
            HashMap map = new HashMap();
            map.put("widget_ids", CollectionsKt.b0(arrayList, null, null, null, null, 63));
            map.put("widget_types", CollectionsKt.b0(arrayList2, null, null, null, null, 63));
            map.put(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, Double.valueOf(eVar.f85061a));
            map.put(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, Double.valueOf(eVar.b));
            map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, strH);
            map.put("nav_widgets_cache_cleared", Boolean.FALSE);
            gVarK4.f57127a.a("first_page_widgets_home_v2", map);
        }
        return Unit.f87273a;
    }
}
