package in.swiggy.android.feature.dbbpopup.view.utils.timer;

import androidx.compose.material.k0;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.dbbpopup.view.utils.timer.Timer$startTicker$1", f = "Timer.kt", l = {Argon2Parameters.ARGON2_VERSION_13}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class Timer$startTicker$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48423a;
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Timer$startTicker$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new Timer$startTicker$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Timer$startTicker$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48423a;
        if (i2 == 0) {
            l.b(obj);
            a aVar = this.b;
            f0 f0Var = aVar.f48428c;
            k0 k0Var = new k0(aVar, 25);
            this.f48423a = 1;
            if (f0Var.collect(k0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
