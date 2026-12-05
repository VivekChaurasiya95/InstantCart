package in.swiggy.android.searchlanding;

import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$getRecentDataFromLocalStorage$2", f = "SearchLandingDataProvider.kt", l = {325}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/searchlandingkit/model/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$getRecentDataFromLocalStorage$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.searchlandingkit.model.a>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63635a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SearchEntryPoint f63636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f63637d;

    /* JADX INFO: renamed from: in.swiggy.android.searchlanding.SearchLandingDataProvider$getRecentDataFromLocalStorage$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$getRecentDataFromLocalStorage$2$1", f = "SearchLandingDataProvider.kt", l = {324}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/searchlandingkit/model/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.searchlandingkit.model.a>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63638a;
        public final /* synthetic */ SearchEntryPoint b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ u f63639c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SearchEntryPoint searchEntryPoint, u uVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = searchEntryPoint;
            this.f63639c = uVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f63639c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String businessLineId;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f63638a;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                    return obj;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            int i3 = t.f63755a[this.b.ordinal()];
            if (i3 == 1) {
                businessLineId = MarketPlaces.DINEOUT.getMarketplace().getBusinessLineId();
            } else if (i3 != 2) {
                businessLineId = i3 != 3 ? MarketPlaces.FOOD.getMarketplace().getBusinessLineId() : MarketPlaces.INSTAMART.getMarketplace().getBusinessLineId();
            } else {
                businessLineId = MarketPlaces.EVENTS.getMarketplace().getBusinessLineId();
            }
            in.swiggy.android.searchlandingkit.repository.a aVar = this.f63639c.f63767m;
            if (aVar == null) {
                Intrinsics.l("repository");
                throw null;
            }
            this.f63638a = 1;
            Object objB = aVar.b(businessLineId, this);
            return objB == coroutineSingletons ? coroutineSingletons : objB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$getRecentDataFromLocalStorage$2(SearchEntryPoint searchEntryPoint, u uVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63636c = searchEntryPoint;
        this.f63637d = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchLandingDataProvider$getRecentDataFromLocalStorage$2 searchLandingDataProvider$getRecentDataFromLocalStorage$2 = new SearchLandingDataProvider$getRecentDataFromLocalStorage$2(this.f63636c, this.f63637d, dVar);
        searchLandingDataProvider$getRecentDataFromLocalStorage$2.b = obj;
        return searchLandingDataProvider$getRecentDataFromLocalStorage$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$getRecentDataFromLocalStorage$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63635a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        j0 j0VarE = kotlinx.coroutines.n.e(d0Var, null, null, new AnonymousClass1(this.f63636c, this.f63637d, null), 3);
        this.b = null;
        this.f63635a = 1;
        Object objW = j0VarE.w(this);
        return objW == coroutineSingletons ? coroutineSingletons : objW;
    }
}
