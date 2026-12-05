package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.repositories.cart.services.MroCartEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.landing.viewmodel.LandingViewCartViewModel$initMroCartCrouton$1", f = "LandingViewCartViewModel.kt", l = {485}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingViewCartViewModel$initMroCartCrouton$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49349a;
    public final /* synthetic */ k0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingViewCartViewModel$initMroCartCrouton$1(k0 k0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = k0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingViewCartViewModel$initMroCartCrouton$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingViewCartViewModel$initMroCartCrouton$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49349a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k0 k0Var = this.b;
            io.reactivex.d<List<MroCartEntry>> dVarSubscribeActiveCartEntries = k0Var.r().subscribeActiveCartEntries();
            io.reactivex.internal.operators.flowable.x xVarH = io.reactivex.d.h(k0Var.r().getActiveCartEntries());
            dVarSubscribeActiveCartEntries.getClass();
            kotlinx.coroutines.reactive.f fVarA = kotlinx.coroutines.reactive.g.a(io.reactivex.d.d(xVarH, dVarSubscribeActiveCartEntries));
            androidx.compose.foundation.text.input.internal.a aVar = new androidx.compose.foundation.text.input.internal.a(k0Var, 5);
            this.f49349a = 1;
            if (fVarA.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
