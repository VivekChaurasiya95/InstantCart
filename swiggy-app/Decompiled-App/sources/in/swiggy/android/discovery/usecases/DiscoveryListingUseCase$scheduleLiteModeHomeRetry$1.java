package in.swiggy.android.discovery.usecases;

import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$scheduleLiteModeHomeRetry$1", f = "DiscoveryListingUseCase.kt", l = {3830}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryListingUseCase$scheduleLiteModeHomeRetry$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42698a;
    public final /* synthetic */ o0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$scheduleLiteModeHomeRetry$1(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryListingUseCase$scheduleLiteModeHomeRetry$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$scheduleLiteModeHomeRetry$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42698a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f42698a = 1;
            if (kotlinx.coroutines.n.l(1500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (!in.swiggy.android.dish.dishviewmodels.s.H(this.b.f42908d)) {
            return Unit.f87273a;
        }
        if (!in.swiggy.android.mndutils.litemode.a.b || in.swiggy.android.mndutils.litemode.a.f57157d) {
            return Unit.f87273a;
        }
        o0 o0Var = this.b;
        if (o0Var.x2) {
            return Unit.f87273a;
        }
        o0Var.m5(ApiSource.Others);
        return Unit.f87273a;
    }
}
