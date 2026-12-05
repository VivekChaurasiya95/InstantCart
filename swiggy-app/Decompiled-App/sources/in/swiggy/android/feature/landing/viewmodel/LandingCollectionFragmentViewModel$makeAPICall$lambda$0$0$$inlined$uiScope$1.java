package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.discovery.models.ApiSource;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.landing.viewmodel.LandingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1", f = "LandingCollectionFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class LandingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49340a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f49341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f49342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ApiSource f49343e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, u uVar, in.swiggy.android.tejas.f fVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) {
        super(2, dVar);
        this.b = uVar;
        this.f49341c = fVar;
        this.f49342d = eVar;
        this.f49343e = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LandingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1 landingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1 = new LandingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1(dVar, this.b, this.f49341c, this.f49342d, this.f49343e);
        landingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1.f49340a = obj;
        return landingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        u uVar = this.b;
        uVar.i4(uVar.m5(), new HashMap());
        in.swiggy.android.tejas.f fVar = this.f49341c;
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        ApiSource apiSource = this.f49343e;
        if (z) {
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
            dagger.a aVar = uVar.H2;
            if (aVar == null) {
                Intrinsics.l("responseMutator");
                throw null;
            }
            in.swiggy.android.tejas.feature.listing.l lVarA = ((in.swiggy.android.feature.listing.mutator.c) aVar.get()).a(lVar);
            uVar.P5(lVarA.i());
            uVar.t5(lVarA, this.f49342d, apiSource);
        } else if (fVar instanceof in.swiggy.android.tejas.g) {
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
            if (!(sVarA instanceof in.swiggy.android.tejas.commons.error.r) || !(((in.swiggy.android.tejas.commons.error.r) sVarA).a() instanceof CancellationException) || !uVar.p4().f(ApiSource.PullToRefresh)) {
                uVar.x4(gVar.a(), apiSource);
            }
        }
        uVar.N2.f(uVar.k2);
        return Unit.f87273a;
    }
}
