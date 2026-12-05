package in.swiggy.android.dinersone.viewmodel.scenes;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1", f = "DineoutScenesViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f41607a;
    public final /* synthetic */ in.swiggy.android.tejas.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f41608c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, in.swiggy.android.tejas.f fVar, i iVar) {
        super(2, dVar);
        this.b = fVar;
        this.f41608c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1 dineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1 = new DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f41608c);
        dineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1.f41607a = obj;
        return dineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i iVar = this.f41608c;
        a aVar = iVar.f41620e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.tejas.f fVar = this.b;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            if (((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty() || Intrinsics.e(((in.swiggy.android.tejas.feature.listing.l) hVar.c()).k(), Boolean.TRUE)) {
                com.facebook.appevents.internal.e.P(iVar.n4(), "LAST_SAVED_ONBOARDING_TIMESTAMP", new Long(System.currentTimeMillis()));
            }
            iVar.V2 = Boolean.valueOf(((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty() || Intrinsics.e(((in.swiggy.android.tejas.feature.listing.l) hVar.c()).k(), Boolean.TRUE));
            aVar.getClass();
            coil3.network.g.f13721a = fVar;
        } else {
            aVar.getClass();
            coil3.network.g.f13721a = null;
            iVar.V2 = null;
        }
        return Unit.f87273a;
    }
}
