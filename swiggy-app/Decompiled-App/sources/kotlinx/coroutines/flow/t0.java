package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f88075a;
    public final Function2 b;

    public t0(g0 g0Var, Function2 function2) {
        this.f88075a = g0Var;
        this.b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) {
        SubscribedSharedFlow$collect$1 subscribedSharedFlow$collect$1;
        if (dVar instanceof SubscribedSharedFlow$collect$1) {
            subscribedSharedFlow$collect$1 = (SubscribedSharedFlow$collect$1) dVar;
            int i2 = subscribedSharedFlow$collect$1.f87948c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                subscribedSharedFlow$collect$1.f87948c = i2 - Integer.MIN_VALUE;
            } else {
                subscribedSharedFlow$collect$1 = new SubscribedSharedFlow$collect$1(this, dVar);
            }
        } else {
            subscribedSharedFlow$collect$1 = new SubscribedSharedFlow$collect$1(this, dVar);
        }
        Object obj = subscribedSharedFlow$collect$1.f87947a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = subscribedSharedFlow$collect$1.f87948c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            s0 s0Var = new s0(hVar, this.b);
            subscribedSharedFlow$collect$1.f87948c = 1;
            if (this.f88075a.collect(s0Var, subscribedSharedFlow$collect$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
