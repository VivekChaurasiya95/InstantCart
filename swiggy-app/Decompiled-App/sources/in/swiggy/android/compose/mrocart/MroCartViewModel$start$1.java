package in.swiggy.android.compose.mrocart;

import androidx.compose.material.k0;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.mrocart.MroCartViewModel$start$1", f = "MroCartViewModel.kt", l = {172}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MroCartViewModel$start$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33772a;
    public final /* synthetic */ x b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroCartViewModel$start$1(x xVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MroCartViewModel$start$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MroCartViewModel$start$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x xVar = this.b;
        ICartServiceProvider iCartServiceProvider = xVar.f33817a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33772a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            io.reactivex.d<List<MroCartEntry>> dVarSubscribeActiveCartEntries = iCartServiceProvider.subscribeActiveCartEntries();
            io.reactivex.internal.operators.flowable.x xVarH = io.reactivex.d.h(iCartServiceProvider.getActiveCartEntries());
            dVarSubscribeActiveCartEntries.getClass();
            kotlinx.coroutines.reactive.f fVarA = kotlinx.coroutines.reactive.g.a(io.reactivex.d.d(xVarH, dVarSubscribeActiveCartEntries));
            k0 k0Var = new k0(xVar, 15);
            this.f33772a = 1;
            if (fVarA.collect(k0Var, this) == coroutineSingletons) {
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
