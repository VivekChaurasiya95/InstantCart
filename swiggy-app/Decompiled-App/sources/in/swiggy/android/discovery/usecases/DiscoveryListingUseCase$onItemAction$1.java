package in.swiggy.android.discovery.usecases;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$onItemAction$1", f = "DiscoveryListingUseCase.kt", l = {4428}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryListingUseCase$onItemAction$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42685a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.listingkit.actions.c f42686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.base.a f42687d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$onItemAction$1(o0 o0Var, in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = o0Var;
        this.f42686c = cVar;
        this.f42687d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryListingUseCase$onItemAction$1(this.b, this.f42686c, this.f42687d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$onItemAction$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42685a;
        in.swiggy.android.listingkit.actions.c cVar = this.f42686c;
        o0 o0Var = this.b;
        in.swiggy.android.mvvm.base.a aVar = this.f42687d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar2 = o0Var.d2;
            if (aVar2 == null) {
                Intrinsics.l("stackedContainerOnDemandUseCase");
                throw null;
            }
            in.swiggy.android.mxn.feature.stackedwidget.lazyload.c cVar2 = (in.swiggy.android.mxn.feature.stackedwidget.lazyload.c) aVar2.get();
            this.f42685a = 1;
            if (cVar2.b(cVar, aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (aVar instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
            AtomicBoolean atomicBoolean = o0.T4;
            ((u1) o0Var.E.getF87262a()).c(cVar, (in.swiggy.android.widget.primaryfilters.internal.e) aVar, null);
        }
        return Unit.f87273a;
    }
}
