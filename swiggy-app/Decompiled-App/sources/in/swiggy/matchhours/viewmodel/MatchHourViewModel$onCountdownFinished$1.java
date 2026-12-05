package in.swiggy.matchhours.viewmodel;

import in.swiggy.matchhours_kit.state.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.matchhours.viewmodel.MatchHourViewModel$onCountdownFinished$1", f = "MatchHourViewModel.kt", l = {318}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MatchHourViewModel$onCountdownFinished$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85327a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourViewModel$onCountdownFinished$1(b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new MatchHourViewModel$onCountdownFinished$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MatchHourViewModel$onCountdownFinished$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objEmit;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85327a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.matchhours.state.a aVar = this.b.s;
            if (aVar != null) {
                this.f85327a = 1;
                in.swiggy.matchhours.state.b bVar = (in.swiggy.matchhours.state.b) aVar;
                if (bVar.f85141a instanceof e) {
                    objEmit = Unit.f87273a;
                } else {
                    bVar.b = false;
                    e eVar = new e(bVar.f85142c);
                    bVar.f85141a = eVar;
                    objEmit = bVar.f85144e.emit(eVar, this);
                    if (objEmit != coroutineSingletons) {
                        objEmit = Unit.f87273a;
                    }
                }
                if (objEmit == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
