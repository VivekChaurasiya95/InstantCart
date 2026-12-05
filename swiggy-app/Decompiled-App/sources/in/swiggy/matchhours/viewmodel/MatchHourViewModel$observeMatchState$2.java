package in.swiggy.matchhours.viewmodel;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.l0;
import kotlinx.coroutines.flow.m;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.matchhours.viewmodel.MatchHourViewModel$observeMatchState$2", f = "MatchHourViewModel.kt", l = {294}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MatchHourViewModel$observeMatchState$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85321a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f85322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f85323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f85324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourViewModel$observeMatchState$2(b bVar, Function1 function1, Function1 function2, Function1 function3, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f85322c = function1;
        this.f85323d = function2;
        this.f85324e = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new MatchHourViewModel$observeMatchState$2(this.b, this.f85322c, this.f85323d, this.f85324e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MatchHourViewModel$observeMatchState$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        g gVarI;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85321a;
        if (i2 == 0) {
            l.b(obj);
            b bVar = this.b;
            in.swiggy.matchhours.state.a aVar = bVar.s;
            if (aVar != null) {
                d0 d0Var = bVar.b;
                d0Var.getClass();
                g gVarD = m.d(i.u(((in.swiggy.matchhours.state.b) aVar).f85145f, d0Var, l0.b, in.swiggy.matchhours_kit.state.b.f85357c), 100L);
                if (gVarD != null) {
                    gVarI = i.i(gVarD);
                } else {
                    gVarI = f.f87961a;
                }
            } else {
                gVarI = f.f87961a;
            }
            androidx.compose.foundation.l0 l0Var = new androidx.compose.foundation.l0(bVar, this.f85322c, this.f85323d, this.f85324e, 6);
            this.f85321a = 1;
            if (gVarI.collect(l0Var, this) == coroutineSingletons) {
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
